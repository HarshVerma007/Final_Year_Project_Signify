package com.example.signify.Utils

import com.example.signify.R

data class bottomnavitem(
    val label:String,
    val icon:Int
)


fun getllistofnavitems():List<bottomnavitem>{
    return listOf(
        bottomnavitem(
            label = "Home",
            icon = R.drawable.home),
        bottomnavitem(
            "Course",
            R.drawable.book
        ),
        bottomnavitem(
            label = "Search",
            icon = R.drawable.history),
        bottomnavitem(
            label = "Settings",
            icon = R.drawable.settings),
        )

}