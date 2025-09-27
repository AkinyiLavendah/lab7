package com.example.lab7;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.tracing.perfetto.handshake.protocol.Response;


import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;

    private Button buttonFetch;

    private static final String URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




        recyclerView.setLayoutManager(new LinearLayoutManager(this));




        buttonFetch.setOnClickListener(v -> fetchPosts());
    }

    private void fetchPosts() {



                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        
                        try {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject obj = response.getJSONObject(i);
                                int userId = obj.getInt("userId");
                                int id = obj.getInt("id");
                                String title = obj.getString("title");
                                String body = obj.getString("body");

                                postList.add(new Post(userId, id, title, body));
                            }
                            postAdapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        Log.d("API Response", response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("API Error", error.toString());
                    }
                };


    }
}
