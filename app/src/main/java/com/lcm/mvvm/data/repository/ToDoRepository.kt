package com.lcm.mvvm.data.repository

import android.net.http.HttpResponseCache.install
import com.lcm.mvvm.data.models.ToDoModel
import kotlinx.coroutines.selects.select
import java.util.Locale.filter

class TodoRepository : ToDoService {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://pllxgaxtkmcstuwfbgzg.supabase.co",
        supabaseKey = "sb_publishable_gryw4UHYE85Qa2fdB2_hKg_IyhWUevf"
    ) {
        install(Postgrest)
        install(Storage)
        install(Auth)
    }

    override suspend fun createTask(todo: ToDoModel): ToDoModel? {
        val task = supabase.from("tasks").insert(todo) {
            select()
        }.decodeSingle<ToDoModel>()
        return task
    }

    override suspend fun getAllTasks(): List<ToDoModel> {
        val tasks = supabase.from("tasks").select().decodeList<ToDoModel>()
        return tasks
    }

    override suspend fun getTask(id: Int): ToDoModel? {
        val todo = supabase.from("tasks").select() {
            filter {
                ToDoModel::id eq id
            }
        }.decodeAsOrNull<ToDoModel>()
        return todo
    }

    override suspend fun updateTask(todo: ToDoModel): ToDoModel? {
        val todo = supabase.from("tasks").update(
            todo
        ) {
            select()
            filter {
                eq("id", todo.id!!)
            }
        }.decodeSingle<ToDoModel>()
        return todo
    }

    override suspend fun deleteTask(id: Int): Boolean {
        supabase.from("tasks").delete {
            filter {
                eq("id", id)
            }
        }
        return getTask(id) == null
    }

}