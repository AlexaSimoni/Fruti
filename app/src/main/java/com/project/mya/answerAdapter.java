package com.project.mya;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class answerAdapter extends RecyclerView.Adapter<answerAdapter.ViewHolder> {
    Context context;
    wordViewModel wordViewModel;
    private ItemClickListener itemClickListener;
    interface ItemClickListener {
        void onItemClick();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView answer, comment, userAnswer;
        ImageView image;
        public ViewHolder(View itemView) {
            super(itemView);
            answer = itemView.findViewById(R.id.ans2);
            userAnswer = itemView.findViewById(R.id.userAns2);
            comment = itemView.findViewById(R.id.comment2);
            image = itemView.findViewById(R.id.picImage2);
        }
    }
    public answerAdapter(wordViewModel wViewModel, Context context, ItemClickListener iClickListener) {
        this.wordViewModel = wViewModel;
        Toast.makeText(context, "Adapter2+" + wordViewModel.getSelectedType().getValue(), Toast.LENGTH_SHORT).show();
        ArrayList<Word> wordList = wordViewModel.getWordList().getValue();
        if (wordList == null) {}
        anscheck();
        this.itemClickListener = iClickListener;
        this.context = context;
    }

    @Override
    public answerAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);
        View ansView = inflater.inflate(R.layout.fragment_answer_item, parent, false);
        answerAdapter.ViewHolder viewHolder = new answerAdapter.ViewHolder(ansView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Word word = wordViewModel.getWordList().getValue().get(position);
        TextView answerView = holder.answer;
        answerView.setText(word.getName());
        answerView.setVisibility(View.INVISIBLE);
        TextView userAnsView = holder.userAnswer;
        userAnsView.setText(word.getUserAnswer());
        ImageView imageView = holder.image;
        imageView.setImageResource(word.getPictureAdd());
        TextView commentView = holder.comment;
        commentView.setText(word.getCorrect());

        if (word.getCorrect() == "----") {
            commentView.setTextColor(Color.GRAY);
            answerView.setVisibility(View.VISIBLE);
        }
        if (word.getCorrect() == "V")
            commentView.setTextColor(Color.GREEN);
        if (word.getCorrect() == "X") {
            commentView.setTextColor(Color.RED);
            answerView.setVisibility(View.VISIBLE);
        }
    }
    public void anscheck(){
        LiveData<ArrayList<Word>> wordslive=wordViewModel.getWordList();
        for(Word w: wordslive.getValue()){
            if (w.getUserAnswer()==null||w.getUserAnswer().isEmpty()) {
                w.setCorrect("----");
            }
            else if (w.checkAnswer()){
                w.setCorrect("V");
            }
            else{
                w.setCorrect("X");
            }
        }
        notifyDataSetChanged();
    }
    @Override
    public int getItemCount() {
        return wordViewModel.getWordList().getValue().size();
    }
}
