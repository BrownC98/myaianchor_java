package com.example.myaianchorjava.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myaianchorjava.databinding.ItemVideoBinding;

import java.util.ArrayList;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private ArrayList<String> mData;                                // 데이터 리스트
    private onItemClickListener listener;                     // 체크 이벤트 리스너
    private ArrayList<Integer> checkedPositions = new ArrayList<>();    // 체크한 체크박스 포지션 기록

    public interface onItemClickListener {
        void onItemClicked();
    }

    // 생성자에서 데이터 리스트를 전달받음
    public VideoAdapter(ArrayList<String> list, onItemClickListener listener) {
        mData = list;
        this.listener = listener;
    }

    // 뷰홀더 클래스
    public static class VideoViewHolder extends RecyclerView.ViewHolder {
        private final ItemVideoBinding binding;

        public VideoViewHolder(ItemVideoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(String text) {
            binding.tvVideoTitle.setText(text);
        }
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemVideoBinding binding = ItemVideoBinding.inflate(inflater, parent, false);
        return new VideoViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        String item = mData.get(position);
        holder.bind(item);

        holder.binding.tvVideoTitle.setOnClickListener(v -> {
            listener.onItemClicked();
        });
    }

    @Override
    public int getItemCount() {
        return (mData != null) ? mData.size() : 0;
    }
}
