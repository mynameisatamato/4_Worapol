package com.worapol.pscmenu.activity

import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.worapol.pscmenu.R

class MainActivity : AppCompatActivity() {
    // ตัดตัวแปรที่เกี่ยวข้องกับ DrawerLayout และ NavigationView ออกไป
    lateinit var navController: NavController
    lateinit var appBarConfiguration: AppBarConfiguration
    lateinit var navHostFragment: NavHostFragment
    lateinit var mainToolbar: Toolbar
    lateinit var mainBottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ทำการ Finde View
        mainToolbar = findViewById(R.id.main_toolbar)
        // ตรวจสอบ ID ของ BottomNavigationView ให้ตรงกับ XML ของคุณ
        mainBottomNavigationView = findViewById(R.id.main_bottom_navigation_veiw)

        // กำหนดค่าเริ่มต้นให้กับ navcontroller
        // ตรวจสอบ ID ของ NavHostFragment ให้ตรงกับ XML ของคุณ
        navHostFragment = supportFragmentManager.findFragmentById(R.id.main_nav_host) as NavHostFragment
        navController = navHostFragment.navController

        // กำหนด appBar
        // **ตัด .setOpenableLayout(mainDrawerLayout) ออกไป**
        appBarConfiguration = AppBarConfiguration.Builder(
            R.id.homeFragment,
            R.id.productFragment,
            R.id.accountfregment
        ).build() // สังเกตว่าไม่มี .setOpenableLayout() แล้ว

        // เรียกการทำงานกับ Toolbar
        setSupportActionBar(mainToolbar)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // **ตัดส่วนนี้ออกไปเพราะไม่มีเมนูด้านข้างแล้ว**
        // mainNavigationView.setupWithNavController(navController)

        // เรียกใช้งานเมนูด้านล่าง
        mainBottomNavigationView.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        // ยังคงใช้ NavigationUI.navigateUp เพื่อรองรับปุ่ม Back/Up ใน AppBar
        return NavigationUI.navigateUp(navController, appBarConfiguration)
    }
}