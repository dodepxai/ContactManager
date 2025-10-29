package com.example.contactmanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    private ArrayList<Contact> contacts;
    private ArrayList<Contact> contactsFull;

    public ContactAdapter(ArrayList<Contact> contacts) {
        this.contacts = contacts;
        this.contactsFull = new ArrayList<>(contacts);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, phone, email;

        public ViewHolder(View view) {
            super(view);
            name = view.findViewById(R.id.tvName);
            phone = view.findViewById(R.id.tvPhone);
            email = view.findViewById(R.id.tvEmail);
        }
    }

    @Override
    public ContactAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.name.setText(contact.getName());
        holder.phone.setText(contact.getPhone());
        holder.email.setText(contact.getEmail());
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    public void filter(String text) {
        contacts.clear();
        if (text.isEmpty()) {
            contacts.addAll(contactsFull);
        } else {
            text = text.toLowerCase();
            for (Contact c : contactsFull) {
                if (c.getName().toLowerCase().contains(text)) {
                    contacts.add(c);
                }
            }
        }
        notifyDataSetChanged();
    }
}
