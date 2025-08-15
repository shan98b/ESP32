package com.machete.circle3d.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.machete.circle3d.Constants;
import com.machete.circle3d.MainActivity;
import com.machete.circle3d.R;

import java.util.ArrayList;
import java.util.List;

public class deviceAdapter extends RecyclerView.Adapter {
    public int curPosition = -1;
    private final List<String> deviceList;
    /* access modifiers changed from: private */
    public OnItemClickListener listener;
    private final MainActivity mActivity;

    public interface OnItemClickListener {
        void onClick(int i);
    }

    public interface OnRecyclerItemClickListener {
        void onItemClick(View view, int i);
    }

    public void setCurPosition(int i) {
        this.curPosition = i;
    }

    public void addDevices(List<String> list) {
        List<String> list2 = this.deviceList;
        if (list2 != null) {
            list2.clear();
        }
        for (String add : list) {
            this.deviceList.add(add);
        }
    }

    public deviceAdapter(List<String> list, OnRecyclerItemClickListener onRecyclerItemClickListener, Context context) {
        this.mActivity = (MainActivity) context;
        this.deviceList = new ArrayList();
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }

    class Myholder extends RecyclerView.ViewHolder {
        TextView noTextview;
        ImageView playingIcon;
        TextView subjectTitle;

        public Myholder(View view) {
            super(view);
            this.subjectTitle =  view.findViewById(R.id.textViewTitleLeft);
            this.noTextview =  view.findViewById(R.id.textViewNo);
            this.playingIcon =  view.findViewById(R.id.imageView);
        }
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new Myholder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.devicelistlayout, viewGroup, false));
    }

    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        Myholder myholder = (Myholder) viewHolder;
        String valueOf = String.valueOf(i + 1);
        if (this.deviceList.size() == 0) {myholder.playingIcon.setVisibility(View.INVISIBLE);
           myholder.noTextview.setText("");
            if (this.mActivity.isSocketConnected) {
                myholder.subjectTitle.setText(this.mActivity.getString(R.string.connected));
            } else {
                myholder.subjectTitle.setText(this.mActivity.getString(R.string.disconnected));
            }
        } else {
            myholder.subjectTitle.setText(this.deviceList.get(i));
            if (valueOf.length() == 1) {
                valueOf = "0" + valueOf;
            }
            if (this.curPosition == i) {
                myholder.playingIcon.setVisibility(0);
            } else {
                myholder.playingIcon.setVisibility(4);
            }
            myholder.noTextview.setText(valueOf);
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (deviceAdapter.this.listener != null) {
                    deviceAdapter.this.listener.onClick(i);
                }
            }
        });
    }

    public int getItemCount() {
        if (this.deviceList.size() == 0) {
            return 1;
        }
        return this.deviceList.size();
    }
}
