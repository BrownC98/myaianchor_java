package com.example.myaianchorjava.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myaianchorjava.data.Article;
import com.example.myaianchorjava.databinding.ItemArticleBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder> {

    private List<Article> mData;                                // 데이터 리스트
    private OnCheckedCountChangedListener listener;                     // 체크 이벤트 리스너    private onItemClickListener listener;                     // 체크 이벤트 리스너
    private onItemClickListener clickListener;                     // 체크 이벤트 리스너
    private ArrayList<Integer> checkedPositions = new ArrayList<>();    // 체크한 체크박스 포지션 기록

    private int MAX_CHECKED_COUNT;

    // 인터페이스: 체크된 개수가 바뀌면 액티비티에 알려줌
    public interface OnCheckedCountChangedListener {
        void onCheckedCountChanged(List<Long> checkedArticleIds);
    }

    public interface onItemClickListener {
        void onItemClicked(Article article);
    }

    public void setArticles(List<Article> newArticles) {
        // 기존 데이터를 지우고 새 데이터로 채웁니다.
        mData.clear();
        mData.addAll(newArticles);
        // 데이터셋이 변경되었음을 알려 리사이클러뷰를 새로 그리도록 합니다.
        notifyDataSetChanged();
    }

    // 2. 체크된 기사들의 ID 목록을 반환하는 메서드 추가
    public List<Long> getCheckedArticleIds() {

        return checkedPositions.stream()
                .filter(position -> position >= 0 && position < mData.size())
                .map(position -> mData.get(position).getId())
                .collect(Collectors.toList());

    }

    // 생성자에서 데이터 리스트를 전달받음
    public ArticleAdapter(List<Article> list, int maxCheckedCount, onItemClickListener clickListener, OnCheckedCountChangedListener listener) {
        if(list == null) {
            list = new ArrayList<>();
        }

        mData = list;
        this.clickListener = clickListener;
        this.listener = listener;
        MAX_CHECKED_COUNT = maxCheckedCount;
    }

    // 뷰홀더 클래스
    public static class ArticleViewHolder extends RecyclerView.ViewHolder {
        private final ItemArticleBinding binding;

        public ArticleViewHolder(ItemArticleBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(String text) {
            binding.tvArticleTitle.setText(text);
        }
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemArticleBinding binding = ItemArticleBinding.inflate(inflater, parent, false);
        return new ArticleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        Article item = mData.get(position);
        holder.bind(item.getTitle());

        // 아이템 클릭 이벤트 처리
        holder.binding.tvArticleTitle.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClicked(item);
            }
        });

        // 체크 상태 복원
        holder.binding.cbArticleItem.setOnCheckedChangeListener(null);
        holder.binding.cbArticleItem.setChecked(checkedPositions.contains(position));

        holder.binding.cbArticleItem.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (checkedPositions.size() >= MAX_CHECKED_COUNT) {
                    // 최대 개수 초과
                    buttonView.setChecked(false);
                    Toast.makeText(buttonView.getContext(), "최대 " + MAX_CHECKED_COUNT + "개까지만 선택할 수 있습니다.", Toast.LENGTH_SHORT).show();
                } else {
                    checkedPositions.add(position);
                }
            } else {
                checkedPositions.remove(Integer.valueOf(position));
            }

            // 변경사항을 액티비티로 전달
            if (listener != null) {
                listener.onCheckedCountChanged(getCheckedArticleIds());
            }
        });
    }

    @Override
    public int getItemCount() {
        return (mData != null) ? mData.size() : 0;
    }
}
