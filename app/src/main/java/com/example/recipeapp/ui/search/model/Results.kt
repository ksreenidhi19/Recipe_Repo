package com.example.recipeapp.ui.search.model

import com.google.gson.annotations.SerializedName


data class Results (

    var id                    : Int,
    var usedIngredientCount   : Int?                         = null,
    var missedIngredientCount : Int?                         = null,
    var missedIngredients     : ArrayList<MissedIngredients> = arrayListOf(),
    var likes                 : Int?                         = null,
    var usedIngredients       : ArrayList<String>            = arrayListOf(),
    var unusedIngredients     : ArrayList<String>            = arrayListOf(),
    var title                 : String?                      = null,
    var image                 : String?                      = null,
    var imageType             : String?                      = null,
    var nutrition             : Nutrition?                   = Nutrition()

)