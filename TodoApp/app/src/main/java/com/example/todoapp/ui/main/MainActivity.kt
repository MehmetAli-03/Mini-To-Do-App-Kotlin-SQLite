package com.example.todoapp.ui.main
import android.widget.RadioGroup
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.data.local.HelperDatabase
import com.example.todoapp.R
import com.example.todoapp.data.local.model.Todd
import com.example.todoapp.ui.main.adapter.ToddAdapter
import com.example.todoapp.data.local.ToddsDao
import com.example.todoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var ToddListesi:ArrayList<Todd>
    private lateinit var adapter: ToddAdapter
    private lateinit var hp: HelperDatabase
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar2)
        binding.toolbar2.title = "Görevlerim"

        binding.RV.setHasFixedSize(true)
        binding.RV.layoutManager=LinearLayoutManager(this)


        hp= HelperDatabase(this)

        AllTodd()

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    true
                }

                R.id.nav_add -> {
                    ShowAlert()
                    false
                }

                R.id.nav_settings -> {
                    supportActionBar?.title = "Ayarlar"
                    true
                }

                else -> false
            }
        }

        binding.btnAll.setOnClickListener {
            AllTodd()
        }

        binding.btnSchool.setOnClickListener {
            FilterByCategory("Okul")
        }

        binding.btnWork.setOnClickListener {
            FilterByCategory("İş")
        }

        binding.btnPerson.setOnClickListener {
            FilterByCategory("Kişisel")
        }






    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.navbar_bottom, menu)
        return true
    }

    fun ShowAlert() {
        val tasarim = LayoutInflater.from(this).inflate(R.layout.alert_add, null)

        val etTaskName = tasarim.findViewById<EditText>(R.id.etTaskName)
        val etTaskDate = tasarim.findViewById<EditText>(R.id.etTaskDate)

        val rgCategory = tasarim.findViewById<RadioGroup>(R.id.rgCategory)
        val rgPriority = tasarim.findViewById<RadioGroup>(R.id.rgPriority)

        val ad = AlertDialog.Builder(this)
        ad.setView(tasarim)

        ad.setPositiveButton("Ekle") { _, _ ->

            val taskName = etTaskName.text.toString().trim()
            val taskDate = etTaskDate.text.toString().trim()

            // 📌 KATEGORİ
            val category = when (rgCategory.checkedRadioButtonId) {
                R.id.rbSchool -> "Okul"
                R.id.rbWork -> "İş"
                R.id.rbPersonal -> "Kişisel"
                else -> "Genel"
            }

            // 📌 ÖNCELİK
            val priority = when (rgPriority.checkedRadioButtonId) {
                R.id.rbLow -> 1
                R.id.rbMedium -> 2
                R.id.rbHigh -> 3
                else -> 1
            }

            if (taskName.isNotEmpty() && taskDate.isNotEmpty()) {
                ToddsDao().AddTodd(
                    hp,
                    taskName,
                    taskDate,
                    category,
                    priority
                )
                AllTodd()
            }

        }


        ad.setNegativeButton("İptal") { _, _ -> }

        ad.show()
    }


    fun AllTodd() {
        ToddListesi = ToddsDao().AllTodd(hp)

        adapter = ToddAdapter(this, ToddListesi) { todd ->

            AlertDialog.Builder(this)
                .setTitle("Silme Onayı")
                .setMessage("\"${todd.todd_name}\" silinsin mi?")
                .setPositiveButton("Evet") { _, _ ->
                    ToddsDao().DeleteTodd(hp, todd.todd_id)
                    AllTodd() // listeyi yenile
                }
                .setNegativeButton("Hayır", null)
                .show()
        }

        binding.RV.adapter = adapter
    }

    fun FilterByCategory(category: String) {
        ToddListesi = ToddsDao().AllToddByCategory(hp, category)
        adapter = ToddAdapter(this, ToddListesi) { todd ->
            ToddsDao().DeleteTodd(hp, todd.todd_id)
            FilterByCategory(category)
        }
        binding.RV.adapter = adapter
    }




}
