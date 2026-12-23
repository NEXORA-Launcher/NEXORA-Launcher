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
    private val panel = Color.rgb(25, 20, 35)
    private val purple = Color.rgb(160, 105, 255)
    private val white = Color.WHITE

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createUI()
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun makeCard(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(panel)
            cornerRadius = dp(10).toFloat()
        }
    }

    private fun createUI() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        // HEADER

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(15), dp(15), dp(15), dp(15))
        }

        val logo = TextView(this).apply {
            text = "NEXORA"
            textSize = 23f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
        }

        header.addView(logo)
        header.addView(
            TextView(this).apply {
                text = "  /  MINECRAFT LAUNCHER"
                textSize = 10f
                setTextColor(white)
            }
        )

        root.addView(header)

        // MAIN AREA

        val main = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        // SIDEBAR

        val sidebar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            setPadding(dp(4), dp(12), dp(4), dp(10))
            setBackgroundColor(Color.rgb(45, 30, 65))
        }

        val menu = listOf(
            "⚡" to "HOME",
            "▶" to "VERSIONS",
            "▣" to "MODS",
            "▦" to "PACKS",
            "☺" to "SKINS",
            "⚙" to "SETTINGS"
        )

        menu.forEach { item ->

            val icon = TextView(this).apply {
                text = item.first
                textSize = 21f
                gravity = Gravity.CENTER
                setTextColor(white)
                setPadding(0, dp(12), 0, dp(12))

                setOnClickListener {
                    if (item.second == "SETTINGS") {
                        showPage("GENERAL")
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "${item.second} coming soon",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }

            sidebar.addView(
                icon,
                LinearLayout.LayoutParams(dp(42), dp(52))
            )
        }

        main.addView(sidebar)

        // CONTENT AREA

        val right = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(12), dp(10), dp(10))
        }

        right.addView(
            TextView(this).apply {
                text = "SETTINGS"
                textSize = 21f
                setTextColor(white)
                typeface = Typeface.DEFAULT_BOLD
            }
        )

        right.addView(
            TextView(this).apply {
                text = "Customize your launcher"
                textSize = 11f
                setTextColor(purple)
            }
        )

        // TABS

        val tabScroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }

        val tabLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        listOf(
            "GENERAL",
            "BACKGROUND",
            "ADVANCED",
            "DEBUG"
        ).forEach { page ->

            val tab = TextView(this).apply {
                text = page
                textSize = 10f
                setTextColor(white)
                gravity = Gravity.CENTER
                setPadding(dp(12), dp(15), dp(12), dp(15))

                setOnClickListener {
                    showPage(page)
                }
            }

            tabLayout.addView(tab)
        }

        tabScroll.addView(tabLayout)
        right.addView(tabScroll)

        // SCROLL CONTENT

        val scroll = ScrollView(this)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(10), 0, dp(15))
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

    private fun addSection(title: String, description: String = "") {

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(12), dp(10), dp(12))
        }

        box.addView(
            TextView(this).apply {
                text = title
                textSize = 14f
                setTextColor(purple)
                typeface = Typeface.DEFAULT_BOLD
            }
        )

        if (description.isNotEmpty()) {
            box.addView(
                TextView(this).apply {
                    text = description
                    textSize = 11f
                    setTextColor(white)
                }
            )
        }

        content.addView(box)
    }

    private fun addSwitch(label: String, enabled: Boolean = false) {

        val toggle = Switch(this).apply {
            text = label
            textSize = 12f
            setTextColor(white)
            isChecked = enabled
        }

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(5), dp(8), dp(5))
            background = makeCard()
        }

        box.addView(toggle)

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = dp(7)

        content.addView(box, params)
    }

    private fun addSpinner(title: String, options: List<String>) {

        addSection(title)

        val spinner = Spinner(this)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            options
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinner.adapter = adapter
        content.addView(spinner)
    }

    private fun showPage(page: String) {

        content.removeAllViews()

        when (page) {

            "GENERAL" -> {

                addSection(
                    "LANGUAGE",
                    "Choose the display language"
                )

                addSpinner(
                    "Display Language",
                    listOf("English", "Hindi")
                )

                addSection(
                    "ACCENT COLOR",
                    "Choose your preferred launcher color"
                )

                val colors = listOf(
                    Color.CYAN,
                    Color.BLUE,
                    Color.rgb(145, 90, 255),
                    Color.MAGENTA,
                    Color.GREEN,
                    Color.YELLOW,
                    Color.RED
                )

                val palette = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                }

                colors.forEach { color ->

                    val colorBox = TextView(this).apply {
                        background = GradientDrawable().apply {
                            setColor(color)
                            cornerRadius = dp(7).toFloat()
                        }

                        setOnClickListener {
                            Toast.makeText(
                                this@MainActivity,
                                "Color selected",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    val params = LinearLayout.LayoutParams(
                        dp(32), dp(32)
                    )

                    params.marginEnd = dp(7)
                    palette.addView(colorBox, params)
                }

                val colorScroll = HorizontalScrollView(this)
                colorScroll.addView(palette)
                content.addView(colorScroll)

                addSection("LAUNCHER OPTIONS")

                addSwitch("Auto Updates", true)
                addSwitch("Beta Updates")
                addSwitch("Open Logs After Starting", true)
                addSwitch("Analytics")
                addSwitch("Discord Presence")
                addSwitch("Experimental Mode")
            }

            "BACKGROUND" -> {

                addSection("BACKGROUND SETTINGS")

                addSpinner(
                    "Background Style",
                    listOf("Default", "Solid Color", "Custom Image")
                )

                addSwitch("Animated Background")
                addSwitch("Background Effects")
                addSwitch("Blur Effects")

                addSection(
                    "CUSTOM BACKGROUND",
                    "Custom background support coming soon"
                )
            }

            "ADVANCED" -> {

                addSection("ADVANCED SETTINGS")

                addSpinner(
                    "Performance Profile",
                    listOf("Balanced", "Performance", "Quality")
                )

                addSpinner(
                    "RAM Allocation",
                    listOf(
                        "Automatic",
                        "1024 MB",
                        "2048 MB",
                        "3072 MB",
                        "4096 MB"
                    )
                )

                addSpinner(
                    "FPS Limit",
                    listOf(
                        "30 FPS",
                        "60 FPS",
                        "90 FPS",
                        "120 FPS",
                        "Unlimited"
                    )
                )

                addSwitch("Show FPS")
                addSwitch("VSync")
            }

            "DEBUG" -> {

                addSection("DEBUG SETTINGS")

                addSwitch("Debug Mode")
                addSwitch("Detailed Logs")
                addSwitch("Crash Reports")

                addSection(
                    "ABOUT NEXORA",
                    "NEXORA Launcher\nVersion 1.0 Prototype"
                )
            }
        }
    }
}
