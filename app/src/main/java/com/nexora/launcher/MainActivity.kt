
                info("Version 1.0 Prototype")

                spinner(listOf("English", "Hindi"))

                check("Notifications")
                check("Check updates automatically")

                actionButton("About NEXORA") {
                    message("NEXORA Launcher - Minecraft Java Launcher")
                }
            }
        }
    }

    private fun spinner(items: List<String>) {
        val spinner = Spinner(this)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            items
        )
package com.nexora.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(10, 8, 16)
    private val card = Color.rgb(23, 19, 32)
    private val purple = Color.rgb(160, 105, 255)
    private val white = Color.WHITE
    private var accent = Color.rgb(160, 105, 255)

    private lateinit var content: LinearLayout
    private lateinit var tabs: LinearLayout

    private var currentPage = "GENERAL"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildInterface()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun background(color: Int, radius: Int = 12): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun buildInterface() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        // TOP HEADER

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(12), dp(12), dp(12))
            setBackgroundColor(Color.rgb(17, 13, 24))
        }

        val logo = text("NEXORA", 21f, purple, true)
        header.addView(logo)

        val subtitle = text("  /  LAUNCHER", 10f, white, true)
        header.addView(subtitle)

        root.addView(header)

        // MAIN AREA

        val main = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        // LEFT SIDEBAR

        val sidebar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            setPadding(dp(5), dp(12), dp(5), dp(8))
            setBackgroundColor(Color.rgb(39, 27, 56))
        }

        val icons = listOf(
            "⚡" to "HOME",
            "▶" to "VERSIONS",
            "▣" to "MODS",
            "▦" to "PACKS",
            "☺" to "SKINS",
            "⚙" to "SETTINGS"
        )

        icons.forEach { item ->
            val button = TextView(this).apply {
                text = item.first
                textSize = 22f
                gravity = Gravity.CENTER
                setTextColor(white)
                setPadding(0, dp(13), 0, dp(13))
                setOnClickListener {
                    if (item.second == "SETTINGS") {
                        showPage("GENERAL")
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "${item.second} section coming soon",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }

            sidebar.addView(
                button,
                LinearLayout.LayoutParams(
                    dp(43), dp(53)
                )
            )
        }

        main.addView(sidebar)

        // RIGHT CONTENT

        val right = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(12), dp(10), dp(10))
        }

        right.addView(text("SETTINGS", 20f, white, true))
        right.addView(
            text("Customize your launcher experience", 11f, purple)
        )

        // TABS

        val tabScroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }

        tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        listOf("GENERAL", "BACKGROUND", "ADVANCED", "DEBUG").forEach {
            val tab = TextView(this).apply {
                text = it
                textSize = 10f
                setTextColor(white)
                gravity = Gravity.CENTER
                setPadding(dp(12), dp(12), dp(12), dp(12))
                setOnClickListener { showPage(it) }
            }

            tabs.addView(tab)
        }

        tabScroll.addView(tabs)
        right.addView(tabScroll)

        // PAGE CONTENT

        val scroll = ScrollView(this)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(12), 0, dp(15))
        }

        scroll.addView(content)

        right.addView(
            scroll,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        main.addView(
            right,
            LinearLayout.LayoutParams(0, -1, 1f)
        )

        root.addView(
            main,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        setContentView(root)

        showPage("GENERAL")
    }

    private fun section(title: String, description: String = "") {

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(12), dp(10), dp(12))
        }

        box.addView(text(title, 14f, purple, true))

        if (description.isNotEmpty()) {
            box.addView(text(description, 11f, white))
        }

        content.addView(box)
    }

    private fun settingSwitch(label: String, checked: Boolean = false) {

        val sw = Switch(this).apply {
            text = label
            textSize = 12f
            setTextColor(white)
            isChecked = checked
            buttonTintList = null
        }

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(5), dp(8), dp(5))
            background = background(card, 10)
        }

        box.addView(sw)

        val params = LinearLayout.LayoutParams(
            -1, -2
        ).apply {
            bottomMargin = dp(7)
        }

        content.addView(box, params)
    }

    private fun selector(title: String, options: List<String>) {

        section(title)

        val spinner = Spinner(this)

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            options
        )

        content.addView(spinner)
    }

    private fun showPage(page: String) {

        currentPage = page
        content.removeAllViews()

        when (page) {

            "GENERAL" -> {

                section("🌐 LANGUAGE", "Choose the display language")

                selector(
                    "Display Language",
                    listOf("English", "Hindi")
                )

                section(
                    "🎨 ACCENT COLOR",
                    "Choose your preferred launcher color"
                )

                val colors = listOf(
                    Color.rgb(0, 190, 230),
                    Color.rgb(65, 135, 255),
                    Color.rgb(145, 90, 255),
                    Color.rgb(190, 90, 255),
                    Color.rgb(235, 65, 150),
                    Color.rgb(0, 190, 140),
                    Color.rgb(0, 140, 110),
                    Color.rgb(0, 180, 170),
                    Color.rgb(255, 130, 30),
                    Color.rgb(255, 180, 20),
                    Color.rgb(235, 60, 65),
                    Color.rgb(90, 100, 240)
                )

                val palette = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                }

                colors.forEach { color ->

                    val swatch = TextView(this).apply {
                        background = background(color, 8)
                        setOnClickListener {
                            accent = color
                            Toast.makeText(
                                this@MainActivity,
                                "Accent color selected",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    val params = LinearLayout.LayoutParams(
                        dp(29), dp(29)
                    ).apply {
                        marginEnd = dp(6)
                    }

                    palette.addView(swatch, params)
                }

                val paletteScroll = HorizontalScrollView(this)
                paletteScroll.addView(palette)
                content.addView(paletteScroll)

                section("⚙ LAUNCHER OPTIONS")

                settingSwitch("Auto Updates", true)
                settingSwitch("Beta Updates")
                settingSwitch("Open Logs After Starting")
                settingSwitch("Analytics")
                settingSwitch("Discord Presence")
                settingSwitch("Experimental Mode")
                settingSwitch("Hide Window on Launch")
            }

            "BACKGROUND" -> {

                section("BACKGROUND SETTINGS")

                selector(
                    "Background Style",
                    listOf("Default", "Solid Color", "Custom Image")
                )

                settingSwitch("Animated Background")
                settingSwitch("Background Effects")
                settingSwitch("Blur Effects")

                section(
                    "CUSTOM BACKGROUND",
                    "Custom background image support will be added later."
                )
            }

            "ADVANCED" -> {

                section("ADVANCED SETTINGS")

                selector(
                    "Performance Profile",
                    listOf("Balanced", "Performance", "Quality")
                )

                selector(
                    "RAM Allocation",
                    listOf("Automatic", "1024 MB", "2048 MB", "3072 MB", "4096 MB")
                )

                selector(
                    "FPS Limit",
                    listOf("30 FPS", "60 FPS", "90 FPS", "120 FPS", "Unlimited")
                )

                settingSwitch("Show FPS")
                settingSwitch("VSync")
                settingSwitch("Advanced Logging")
            }

            "DEBUG" -> {

                section("DEBUG SETTINGS")

                settingSwitch("Debug Mode")
                settingSwitch("Detailed Logs")
                settingSwitch("Crash Reports")

                section(
                    "LOG DIRECTORY",
                    "Log folder management will be added later."
                )

                section(
                    "ABOUT",
                    "NEXORA Launcher\nVersion 1.0 Prototype"
                )
            }
        }
    }
}
}
