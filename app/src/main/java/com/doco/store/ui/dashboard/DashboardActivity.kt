package com.doco.store.ui.dashboard;

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.doco.store.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityDashboardBinding.inflate(layoutInflater).root)
    }
}
