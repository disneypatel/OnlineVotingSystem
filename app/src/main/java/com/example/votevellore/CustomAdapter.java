package com.example.votevellore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class CustomAdapter extends BaseAdapter {
    private final Context mContext;
    private final ArrayList<String> names;
    private final ArrayList<String> candidates;

    public CustomAdapter(Context context, ArrayList<String> names, ArrayList<String> candidates) {
        this.mContext = context;
        this.names = names;
        this.candidates = candidates;
    }

    @Override
    public int getCount() {
        return names.size();
    }

    @Override
    public Object getItem(int position) {
        return names.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.single_item, parent, false);
            holder = new ViewHolder();
            holder.name = convertView.findViewById(R.id.party_name);
            holder.candidate = convertView.findViewById(R.id.cand_name);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.name.setText(names.get(position));
        holder.candidate.setText(candidates.get(position));

        return convertView;
    }

    private static class ViewHolder {
        TextView name;
        TextView candidate;
    }
}