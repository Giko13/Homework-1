package com.example.summary2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.summary2.databinding.ActivityUserListBinding

class UserListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUserListBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val userList = intent.getSerializableExtra(MainActivity.USER_LIST_KEY) as? List<User>
        if (userList != null) {
            setupRecyclerView(userList)
        }
    }
    private fun setupRecyclerView(list: List<User>) {
        binding.recyclerViewUsers.apply {
            layoutManager = LinearLayoutManager(this@UserListActivity)
            adapter = UserAdapter(list)
        }
    }
}