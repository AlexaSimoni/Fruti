package com.project.mya;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class wordAdapter extends RecyclerView.Adapter<wordAdapter.ViewHolder> {
    wordXMLParser wordXMLParser;
    Context context;
    ArrayList<Words_Pictures> picslist;
    wordViewModel wordViewModel;
    private ItemClickListener itemClickListener;
    interface ItemClickListener {
        void onItemClick();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView answer, comment;
        EditText userAnswer;
        ImageView image;
        public ViewHolder(View itemView){
            super(itemView);
            answer=itemView.findViewById(R.id.ans);
            userAnswer=itemView.findViewById(R.id.userAns);
            comment=itemView.findViewById(R.id.comment);
            image=itemView.findViewById(R.id.picImage);
        }
    }
    public wordAdapter(wordViewModel wViewModel, Context context, ArrayList<Words_Pictures> picslist, ItemClickListener iClickListener){
        this.wordViewModel=wViewModel;
        Toast.makeText(context, "Adapter+"+wordViewModel.getSelectedType().getValue(), Toast.LENGTH_SHORT).show();
        ArrayList<Word> wordList=wordViewModel.getWordList().getValue();
        if(wordList==null){
            ArrayList<Word> buff=wordXMLParser.parseWords(context);
            ArrayList<Word> buff2=new ArrayList<>();
            if (wordViewModel.getSelectedType().getValue()!=null) {
                if (wordViewModel.getSelectedType().getValue().equalsIgnoreCase("fruit")) {
                    for (Word b : buff) {
                        if (b.getType().equalsIgnoreCase("fruit"))
                            buff2.add(b);
                    }
                } else if (wordViewModel.getSelectedType().getValue().equalsIgnoreCase("vegetable")) {
                    for (Word b : buff) {
                        if (b.getType().equalsIgnoreCase("vegetable"))
                            buff2.add(b);
                    }
                } else for (Word b : buff) {
                    if (!b.getType().equalsIgnoreCase("vegetable") &&
                            !b.getType().equalsIgnoreCase("fruit"))
                        buff2.add(b);
                }
                wordViewModel.initWordList(buff2);
                Toast.makeText(context, "newAdapter " +wordViewModel.getSelectedType().getValue().toString(), Toast.LENGTH_SHORT).show();

            }
            else wordViewModel.initWordList(buff);
        }
        this.picslist=picslist;
        LiveData<ArrayList<Word>> wordslive=wordViewModel.getWordList();
        for (Word w:wordslive.getValue()){
            for (Words_Pictures p:picslist){
                if (p.getName().equalsIgnoreCase(w.getPicture())) w.setPictureAdd(p.getAdd());
            }
        }
        this.itemClickListener=iClickListener;
        this.context=context;
    }

    @Override
    public wordAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context=parent.getContext();
        LayoutInflater inflater=LayoutInflater.from(context);
        View wordView=inflater.inflate(R.layout.fragment_word_item,parent,false);
        ViewHolder viewHolder=new ViewHolder(wordView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull wordAdapter.ViewHolder holder, int position) {
        Word word = wordViewModel.getWordList().getValue().get(position);
        TextView answerView = holder.answer;
        answerView.setText(word.getName());
        answerView.setVisibility(View.INVISIBLE);
        EditText userAnsView = holder.userAnswer;
        LiveData<ArrayList<Word>> wordslive = wordViewModel.getWordList();
        userAnsView.setText(word.getUserAnswer());
        userAnsView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                wordslive.getValue().get(holder.getAdapterPosition()).setUserAnswer(userAnsView.getText().toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
        ImageView imageView = holder.image;
        imageView.setImageResource(word.getPictureAdd());
        TextView commentView = holder.comment;
        commentView.setText(word.getCorrect());
        if (word.getCorrect() == "V") commentView.setTextColor(Color.GREEN);
        if (word.getCorrect() == "X") commentView.setTextColor(Color.RED);
        if (word.getCorrect() == "----") commentView.setTextColor(Color.GRAY);

        holder.itemView.setOnLongClickListener(view -> {
            wordViewModel.initSelected(position);
            wordslive.getValue().get(position).setCorrect("----");
            commentView.setTextColor(Color.GRAY);
            return false;
        });

        if (wordViewModel.getSelectedItem().getValue() != null) {
            if (wordViewModel.getSelectedItem().getValue() != position) {
                answerView.setVisibility(View.INVISIBLE);
            }
            if (wordViewModel.getSelectedItem().getValue() == position) {
                answerView.setVisibility(View.VISIBLE);
            }
        }
    }
    public void check(){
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
