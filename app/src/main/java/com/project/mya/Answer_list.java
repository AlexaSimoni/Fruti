package com.project.mya;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import java.util.ArrayList;

public class Answer_list extends Fragment {
    wordViewModel wordViewModel;
    FragListener4 listener;
    answerAdapter answerAdapter;
    public interface FragListener4 {
        public wordViewModel getWordViewModel();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        try{
            this.listener = (FragListener4)context;
        }catch(ClassCastException e){
            throw new ClassCastException("the class " +
                    context.getClass().getName() +
                    " must implements the interface 'FragAListener'");
        }
        super.onAttach(context);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        setHasOptionsMenu(true);
        return inflater.inflate(R.layout.fragment_answer_list, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView rvWord=view.findViewById(R.id.rvWords2);
        wordViewModel=listener.getWordViewModel();
        answerAdapter=new answerAdapter(wordViewModel, getContext(), new answerAdapter.ItemClickListener() {
            @Override
            public void onItemClick() {
            }
        });
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
        rvWord.setLayoutManager(layoutManager);
        rvWord.setAdapter(answerAdapter);
        wordViewModel.getWordList().observe(this.getViewLifecycleOwner(),new Observer<ArrayList<Word>>(){
            @Override
            public void onChanged(ArrayList<Word> words) {
                answerAdapter.notifyDataSetChanged();}
        });
        wordViewModel.getSelectedItem().observe(this.getViewLifecycleOwner(),new Observer<Integer>(){
            @Override
            public void onChanged(Integer integer) {
                answerAdapter.notifyDataSetChanged();
            }
        });
    }
    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu,menu);
        menu.findItem(R.id.call_help).setVisible(false);

    }
}