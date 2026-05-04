package com.example.lab9rmp.data

import com.example.lab9rmp.model.Cat
import com.example.lab9rmp.network.CatApi

class CatRepository(private val catDao: CatDao, private val catApi: CatApi) {
    suspend fun getCats(): List<Cat> {
        return try {
            val catsFromApi = catApi.getCats(20)
            catDao.insertCats(catsFromApi)
            catsFromApi
        } catch (e: Exception) {
            catDao.getAllCats()
        }
    }
}
