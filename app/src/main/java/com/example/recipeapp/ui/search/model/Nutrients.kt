package com.example.recipeapp.ui.search.model

import com.google.gson.annotations.SerializedName


data class Nutrients (

    var name   : String? = null,
    var amount : Int?    = null,
    var unit   : String? = null

)