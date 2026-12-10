#!/usr/bin/env python3
"""Merge official Unicode emoji additions into Kboard's bundled catalogs."""

import argparse
import json
from pathlib import Path


GROUP_TO_CATEGORY = {
    "Smileys & Emotion": "smileys_emotion",
    "People & Body": "people_body",
    "Component": "people_body",
    "Animals & Nature": "animals_nature",
    "Food & Drink": "food_drink",
    "Travel & Places": "travel_places",
    "Activities": "activities",
    "Objects": "objects",
    "Symbols": "symbols",
    "Flags": "flags",
}
CATEGORY_ORDER = [
    "smileys_emotion",
    "people_body",
    "animals_nature",
    "food_drink",
    "travel_places",
    "activities",
    "objects",
    "symbols",
    "flags",
]
SKIN_TONES = set(range(0x1F3FB, 0x1F400))


def header_for(locale):
    if locale == "root":
        return [
            "# Unicode Emoji 18.0 catalog from the official emoji-test data.",
            "# Data license and attribution: https://www.unicode.org/license.html",
            "# DO NOT EDIT MANUALLY!",
            "",
        ]
    return [
        "# Updated from Unicode Emoji 18.0; new annotations use CLDR v49.",
        "# Existing localized annotations are retained from CLDR v48.",
        "# CLDR data license and attribution: https://www.unicode.org/copyright.html",
        "# DO NOT EDIT MANUALLY!",
        "",
    ]


def parse_emoji_test(path):
    categories = {category: [] for category in CATEGORY_ORDER}
    seen = set()
    group = None

    for line_number, raw_line in enumerate(
        path.read_text(encoding="utf-8").splitlines(), start=1
    ):
        if raw_line.startswith("# group: "):
            group = raw_line.removeprefix("# group: ").strip()
            if group not in GROUP_TO_CATEGORY:
                raise ValueError(f"Unknown emoji group on line {line_number}: {group}")
            continue
        if (
            not raw_line
            or raw_line.lstrip().startswith("# ")
            or raw_line.lstrip() == "#"
            or ";" not in raw_line
        ):
            continue

        codepoints, remainder = raw_line.split(";", 1)
        status = remainder.split("#", 1)[0].strip()
        if status not in {"fully-qualified", "component"}:
            continue
        if group is None:
            raise ValueError(f"Emoji record before group on line {line_number}")

        value = "".join(chr(int(codepoint, 16)) for codepoint in codepoints.split())
        if value in seen:
            raise ValueError(f"Duplicate emoji record on line {line_number}: {value}")
        seen.add(value)
        categories[GROUP_TO_CATEGORY[group]].append(value)

    return categories


def read_existing_asset(path):
    preamble = []
    records = {category: [] for category in CATEGORY_ORDER}
    category = None
    seen = set()

    for raw_line in path.read_text(encoding="utf-8").splitlines():
        if raw_line.startswith("[") and raw_line.endswith("]"):
            category = raw_line[1:-1]
            if category not in records:
                raise ValueError(f"Unknown category in {path}: {category}")
            continue
        if category is None:
            preamble.append(raw_line)
            continue
        if not raw_line or raw_line.startswith("# ") or raw_line == "#":
            continue

        value = raw_line.lstrip().split(";", 1)[0]
        if value in seen:
            raise ValueError(f"Duplicate emoji in {path}: {value}")
        seen.add(value)
        records[category].append((value, raw_line))

    return preamble, records


def read_annotations(locale, cldr_full, cldr_derived):
    full_path = cldr_full / "annotations" / locale / "annotations.json"
    derived_path = cldr_derived / "annotationsDerived" / locale / "annotations.json"
    full_data = json.loads(full_path.read_text(encoding="utf-8"))["annotations"]["annotations"]
    derived_data = json.loads(derived_path.read_text(encoding="utf-8"))[
        "annotationsDerived"
    ]["annotations"]
    return {**derived_data, **full_data}


def format_new_entry(value, locale, annotations):
    if locale == "root":
        return f"{value};;"

    annotation = annotations.get(value)
    if annotation is None and value == "#\ufe0f\u20e3":
        base_annotation = annotations.get("#")
        if base_annotation is not None:
            annotation = {
                "default": [*base_annotation.get("default", []), "keycap"],
                "tts": base_annotation.get("tts", []),
            }
    if annotation is None or not annotation.get("tts"):
        raise ValueError(f"Missing CLDR annotation for {locale} emoji {value!r}")

    name = annotation["tts"][0]
    keywords = sorted(set(annotation.get("default", [])), key=str.casefold)
    return f"{value};{name};{'|'.join(keywords)}"


def is_skin_tone_variation(value):
    codepoints = [ord(character) for character in value]
    return bool(codepoints) and codepoints[0] not in SKIN_TONES and any(
        codepoint in SKIN_TONES for codepoint in codepoints
    )


def merge_asset(path, categories, locale, cldr_full, cldr_derived):
    _, existing_records = read_existing_asset(path)
    annotations = (
        read_annotations(locale, cldr_full, cldr_derived) if locale != "root" else {}
    )
    existing = {
        category: {value: raw_line for value, raw_line in entries}
        for category, entries in existing_records.items()
    }

    output = header_for(locale)
    added = 0
    all_values = set()
    for category in CATEGORY_ORDER:
        output.append(f"[{category}]")
        category_values = categories[category]
        for value in category_values:
            if value in all_values:
                raise ValueError(f"Emoji appears in multiple categories: {value!r}")
            all_values.add(value)

            old_line = existing[category].pop(value, None)
            if old_line is not None:
                normalized_line = old_line.lstrip()
                if is_skin_tone_variation(value):
                    normalized_line = "\t" + normalized_line
                output.append(normalized_line)
                continue

            line = format_new_entry(value, locale, annotations)
            if is_skin_tone_variation(value):
                line = "\t" + line
            output.append(line)
            added += 1

        for value, old_line in existing_records[category]:
            if value in existing[category]:
                output.append(old_line)
                existing[category].pop(value)
        output.append("")

    remaining = [
        value
        for category in CATEGORY_ORDER
        for value in existing[category]
    ]
    if remaining:
        raise ValueError(f"Could not preserve existing emoji in {path}: {remaining[:5]}")

    path.write_text("\n".join(output), encoding="utf-8", newline="\n")
    return added, len(all_values)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--emoji-test", required=True, type=Path)
    parser.add_argument("--cldr-full", required=True, type=Path)
    parser.add_argument("--cldr-derived", required=True, type=Path)
    parser.add_argument(
        "--assets-dir",
        type=Path,
        default=Path(r"app\src\main\assets\ime\media\emoji"),
    )
    args = parser.parse_args()

    categories = parse_emoji_test(args.emoji_test)
    for asset_path in sorted(args.assets_dir.glob("*.txt")):
        locale = asset_path.stem
        added, total = merge_asset(
            asset_path,
            categories,
            locale,
            args.cldr_full,
            args.cldr_derived,
        )
        print(f"{asset_path.name}: added {added}; total {total}")


if __name__ == "__main__":
    main()
