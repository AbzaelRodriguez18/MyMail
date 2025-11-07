package com.example.mymail

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.Spinner
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navigationView: NavigationView = findViewById(R.id.nav_view)

        val headerView = navigationView.getHeaderView(0)
        val spinner: Spinner = headerView.findViewById(R.id.spinner)
        val opciones = listOf(
            "Carladom@gmail.com",
            "Alu123@ieselcaminas.org",
            "correocarla@gmail.es"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()



        navigationView.setNavigationItemSelectedListener { item ->
            val contenedor = findViewById<FrameLayout>(R.id.fragment)
            contenedor.removeAllViews()

            when (item.itemId) {
                R.id.nav_inbox -> {
                    layoutInflater.inflate(R.layout.inbox, contenedor, true)
                    supportActionBar?.title = "Inbox"
                }
               R.id.nav_outbox -> {
                   layoutInflater.inflate(R.layout.outbox, contenedor, true)
                   supportActionBar?.title = "Outbox"
               }
               R.id.nav_spam -> {
                   layoutInflater.inflate(R.layout.spam, contenedor, true)
                   supportActionBar?.title = "Spam"
               }
                R.id.nav_trash -> {
                    layoutInflater.inflate(R.layout.trash, contenedor, true)
                    supportActionBar?.title = "Trash"
                }
            }

            drawerLayout.closeDrawers()
            true
        }
        val contenedor = findViewById<FrameLayout>(R.id.fragment)
        layoutInflater.inflate(R.layout.inbox, contenedor, true)
        supportActionBar?.title = "Inbox"
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.settings -> {
                // Aquí haces algo cuando tocas "Ajustes"
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
