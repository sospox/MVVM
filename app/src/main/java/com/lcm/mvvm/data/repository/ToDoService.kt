package com.lcm.mvvm.data.repository

import com.lcm.mvvm.data.models.ToDoModel

interface ToDoService {

    suspend fun createTask(todo: ToDoModel): ToDoModel? // create task
    suspend fun getAllTasks(): List<ToDoModel> // read all tasks
    suspend fun getTask(id:Int): ToDoModel? // read one task
    suspend fun updateTask(todo: ToDoModel):ToDoModel? // update task
    suspend fun deleteTask(id:Int): Boolean // delete task and return true or false based on success
}