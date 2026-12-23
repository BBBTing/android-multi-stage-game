package com.example.assianment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {

    Context context;
    String[] mData;
    public MyAdapter(Context context,String[] mData){
        this.context =context;
        this.mData =mData;
    }
    private OnRecyclerViewClickListener listener;

    public void setItemClickListener(OnRecyclerViewClickListener listener){
        this.listener=listener;
    }
    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_items,parent,false);

        MyViewHolder myViewHolder = new MyViewHolder(view);

        if(listener!=null){
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onItemClickListtener(view);
                }
            });
        }

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.txtItem.setText(mData[position]);
    }

    @Override
    public int getItemCount() {
        return mData.length;
    }
}
