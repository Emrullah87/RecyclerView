package com.amu.recyclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {


    private lateinit var recyclerView: RecyclerView
    private lateinit var dataList: ArrayList<DataClass>
    lateinit var imageList: Array<Int>
    lateinit var titleList: Array<String>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageList = arrayOf(
            R.drawable.ic_list,
            R.drawable.ic_date,
            R.drawable.ic_edit,
            R.drawable.ic_text,
            R.drawable.ic_time,
            R.drawable.ic_camera,
            R.drawable.ic_checkbox,
            R.drawable.ic_image,
            R.drawable.ic_rating,
            R.drawable.ic_toggle
        )

        titleList = arrayOf(
            "List",
            "Date",
            "Edit",
            "Text",
            "Time",
            "Camera",
            "Checkbox",
            "Image",
            "Rating",
            "Toggle"
        )

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        dataList = arrayListOf<DataClass>()
        getData()


    }


    private fun getData(){
        for(i in imageList.indices) {
            val dataClass = DataClass(imageList[i], titleList[i])
            dataList.add(dataClass)
        }
        recyclerView.adapter = AdapterClass(dataList)
    }

}