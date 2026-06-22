package com.example.dairy_mart77

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecentSearchActivty : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recent_search_activty)

        val recyclerView=findViewById<RecyclerView>(R.id.searchRecycler)
        val clearBtn=findViewById<Button>(R.id.clearBtn)


        recyclerView.layoutManager= LinearLayoutManager(this)
        val adapter= SearchAdapeter(SearchHistory.getSearchList())
        recyclerView.adapter=adapter
        clearBtn.setOnClickListener {
            SearchHistory.clearHistory(this)
            adapter.notifyDataSetChanged()
        }
    }
}