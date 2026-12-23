package com.nexora.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private val bg = Color.rgb(5, 8, 20)
    private val panel = Color.rgb(15, 20, 40)
    private val blue = Color.rgb(40, 150, 255)
    private val purple = Color.rgb(150, 90, 255)
    private val white = Color.WHITE

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showSettings()
    }

    private fun showSettings() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(bg)
        root.setPadding(18, 20, 18, 15)

        val title = TextView(this)
        title.text = "NEXORA SETTINGS"
        title.textSize = 25f
        title.setTextColor(purple)
        title.typeface = Typeface.DEFAULT_BOLD
        root.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Customize your Minecraft experience"
        subtitle.textSize = 13f
        subtitle.setTextColor(blue)
        root.addView(subtitle)

        val scroll = ScrollView(this)
        content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(0, 15, 0, 10)

        scroll.addView(content)
        root.addView(scroll)

        val menu = LinearLayout(this)
        menu.orientation = LinearLayout.HORIZONTAL

        val pages = listOf(
            "Performance",
            "Mods",
            "Appearance",
            "Game",
            "Launcher"
        )

        pages.forEach { page ->
            val button = Button(this)
            button.text = page
            button.textSize = 10f
            button.setOnClickListener { showPage(page) }
            menu.addView(
                button,
                LinearLayout.LayoutParams(
                    0,
                    55,
                    1f
                )
            )
        }

        root.addView(menu)
        setContentView(root)
        showPage("Performance")
    }

    private fun heading(text: String) {
        val view = TextView(this)
        view.text = text
        view.textSize = 20f
        view.setTextColor(purple)
        view.typeface = Typeface.DEFAULT_BOLD
        view.setPadding(0, 15, 0, 12)
        content.addView(view)
    }

    private fun info(text: String) {
        val view = TextView(this)
        view.text = text
        view.textSize = 14f
        view.setTextColor(white)
        view.setPadding(12, 12, 12, 12)
        view.setBackgroundColor(panel)
        content.addView(view)
    }

    private fun showPage(page: String) {
        content.removeAllViews()

        when (page) {

            "Performance" -> {
                heading("Performance Settings")
                info("RAM Allocation (UI demo)")

                val ram = SeekBar(this)
                ram.max = 4096
                ram.progress = 2048
                content.addView(ram)

                info("FPS Limit")
                spinner(
                    listOf("30 FPS", "60 FPS", "90 FPS", "120 FPS", "Unlimited")
                )

                info("Resolution")
                spinner(
                    listOf("Default", "75%", "50%", "25%")
                )

                info("Performance options")
                check("Show FPS")
                check("VSync")
                check("Background optimization")
            }

            "Mods" -> {
                heading("Mods Settings")
                info("Mod Loader")
                spinner(listOf("Vanilla", "Fabric", "Forge", "NeoForge"))

                check("Enable Mods")
                info("Mods folder management will be added later.")
                actionButton("Open Mods Folder") {
                    message("Mod folder feature coming soon")
                }
            }

            "Appearance" -> {
                heading("Appearance Settings")
                info("Launcher Theme")
                spinner(listOf("NEXORA Dark", "Blue", "Purple"))

                info("Interface")
                check("Show animations")
                check("Compact layout")
                check("Show launcher logo")
            }

            "Game" -> {
                heading("Game Settings")
                info("Minecraft Version")
                spinner(
                    listOf("1.21.4", "1.20.4", "1.19.4", "1.18.2", "1.16.5")
                )

                info("Java Runtime")
                spinner(listOf("Automatic", "Java 17", "Java 21"))

                check("Keep game logs")
                check("Close launcher after game starts")
            }

            "Launcher" -> {
                heading("Launcher Settings")
                info("NEXORA Launcher")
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
        spinner.adapter = adapter
        content.addView(spinner)
    }

    private fun check(label: String) {
        val box = CheckBox(this)
        box.text = label
        box.setTextColor(white)
        content.addView(box)
    }

    private fun actionButton(label: String, action: () -> Unit) {
        val button = Button(this)
        button.text = label
        button.setOnClickListener { action() }
        content.addView(button)
    }

    private fun message(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }
}











