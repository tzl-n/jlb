package com.example.jlb

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    
    private val clubFragment = ClubFragment()
    private val playCarFragment = PlayCarFragment()
    private val viewCarFragment = ViewCarFragment()
    private val messageFragment = MessageFragment()
    private val mineFragment = MineFragment()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        
        // 默认显示第一个Fragment
        loadFragment(clubFragment)
        
        // 设置底部导航点击事件
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_club -> {
                    loadFragment(clubFragment)
                    true
                }
                R.id.nav_play_car -> {
                    loadFragment(playCarFragment)
                    true
                }
                R.id.nav_view_car -> {
                    loadFragment(viewCarFragment)
                    true
                }
                R.id.nav_message -> {
                    loadFragment(messageFragment)
                    true
                }
                R.id.nav_mine -> {
                    loadFragment(mineFragment)
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}