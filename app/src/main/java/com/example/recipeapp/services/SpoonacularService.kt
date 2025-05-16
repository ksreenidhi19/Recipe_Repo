package com.example.recipeapp.services


import com.example.recipeapp.responses.RandomRecipesResponse
import com.example.recipeapp.responses.SearchRecipeRespons
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface SpoonacularService{
    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int = 50
    ): Response<RandomRecipesResponse>

    @GET("recipes/random")
    suspend fun searchRecipes(
        @Query("include-tags") cuisine: String,
        @Query("number") number: Int = 50,
        @Query("apiKey") apiKey: String
    ): Response<RandomRecipesResponse>

    @GET("recipes/complexSearch")
    suspend fun searchComplexRecipes(
        @Query("query") query: String,
        @Query("number") number: Int = 50,
        @Query("apiKey") apiKey: String,
        @Query("fillIngredients") fillIngredients: Boolean = true,
        @Query("sortDirection") sortDirection: String = "desc",
        @Query("sort") sort:String
    ): Response<SearchRecipeRespons>

    @GET("recipes/random")
    suspend fun getRecipesById(
        @Query("id") id: Int?,
        @Query("apiKey") apiKey: String
    ): Response<RandomRecipesResponse>
}
