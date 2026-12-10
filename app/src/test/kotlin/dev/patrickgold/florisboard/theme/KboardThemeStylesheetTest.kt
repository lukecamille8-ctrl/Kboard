/*
 * Copyright (C) 2026 The FlorisBoard Contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.patrickgold.florisboard.theme

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.florisboard.lib.snygg.SnyggStylesheet
import java.io.File

class KboardThemeStylesheetTest : FunSpec({
    val themeDir = File("src/main/assets/extensions/io.github.lukecamille8ctrl.kboard.themes")

    test("kboard light stylesheet compiles") {
        val file = File(themeDir, "stylesheets/kboard_light.json")
        val stylesheet = SnyggStylesheet.fromJson(file.readText()).getOrThrow()
        stylesheet.rules.isNotEmpty() shouldBe true
    }

    test("kboard midnight stylesheet compiles") {
        val file = File(themeDir, "stylesheets/kboard_midnight.json")
        val stylesheet = SnyggStylesheet.fromJson(file.readText()).getOrThrow()
        stylesheet.rules.isNotEmpty() shouldBe true
    }

    test("kboard theme background images exist") {
        File(themeDir, "bg/kbd_light.png").isFile shouldBe true
        File(themeDir, "bg/kbd_dark.png").isFile shouldBe true
    }
})
