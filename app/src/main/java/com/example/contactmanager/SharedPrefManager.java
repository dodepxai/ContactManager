package com.example.contactmanager;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class SharedPrefManager {
    private static final String PREF_NAME = "contacts_pref";
    private static final String KEY_CONTACTS = "contacts_list";
    private SharedPreferences sharedPreferences;
    private Gson gson = new Gson();

    public SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public ArrayList<Contact> getContacts() {
        String json = sharedPreferences.getString(KEY_CONTACTS, "");
        Type type = new TypeToken<ArrayList<Contact>>(){}.getType();
        ArrayList<Contact> list = gson.fromJson(json, type);
        return list == null ? new ArrayList<>() : list;
    }

    public void saveContacts(ArrayList<Contact> list) {
        String json = gson.toJson(list);
        sharedPreferences.edit().putString(KEY_CONTACTS, json).apply();
    }
}

