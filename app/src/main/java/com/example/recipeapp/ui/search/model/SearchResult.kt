package com.example.recipeapp.ui.search.model

data class SearchResult (
    var results      : ArrayList<Results> = arrayListOf(),
    var offset       : Int?               = null,
var number       : Int?               = null,
var totalResults : Int?               = null

)