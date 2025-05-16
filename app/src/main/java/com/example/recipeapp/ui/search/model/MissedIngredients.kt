package com.example.recipeapp.ui.search.model

import com.google.gson.annotations.SerializedName


data class MissedIngredients (

    var id           : Int?              = null,
    var amount       : Double?           = null,
     var unit         : String?           = null,
     var unitLong     : String?           = null,
    var unitShort    : String?           = null,
    var aisle        : String?           = null,
     var name         : String?           = null,
     var original     : String?           = null,
    var originalName : String?           = null,
     var meta         : ArrayList<String> = arrayListOf(),
    var image        : String?           = null

)