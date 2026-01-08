package com.project.mya;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.PreferenceManager;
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

public class word_list extends Fragment {
    wordViewModel wordViewModel;
    FragListener3 listener;
    Words_Pictures pics;
    ArrayList<Words_Pictures> piclist;
    wordAdapter wordAdapter;

    String type;
    public interface FragListener3 {
        public wordViewModel getWordViewModel();
        public void callLeveldialog();
        public Intent getmyIntent();
        public void showAnswers();
        public void showCongratulations();
        public void saveData();
        public void saveLastUser();
        public ArrayList<String> resList();
        public ArrayList<String> readChanges();

        public void callMemdialog();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        try{
            this.listener = (FragListener3)context;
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
        return inflater.inflate(R.layout.fragment_word_list, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView rvWord=view.findViewById(R.id.rvWords);
        wordViewModel=listener.getWordViewModel();
        pics=new Words_Pictures();
        piclist= pics.setPics();
        wordAdapter=new wordAdapter(wordViewModel, getContext(), piclist, new wordAdapter.ItemClickListener() {
            @Override
            public void onItemClick() {}
        });

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
        rvWord.setLayoutManager(layoutManager);
        rvWord.setAdapter(wordAdapter);
        wordViewModel.getWordList().observe(this.getViewLifecycleOwner(),new Observer<ArrayList<Word>>(){
            @Override
            public void onChanged(ArrayList<Word> words) {
                wordAdapter.notifyDataSetChanged();}
        });
        wordViewModel.getSelectedItem().observe(this.getViewLifecycleOwner(),new Observer<Integer>(){
            @Override
            public void onChanged(Integer integer) {
                wordAdapter.notifyDataSetChanged();
            }
        });


    }
    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu,menu);
        menu.findItem(R.id.check_answers).setVisible(true);
        menu.findItem(R.id.stage_select).setVisible(true);
        menu.findItem(R.id.show_answers).setVisible(true);
        menu.findItem(R.id.show_setting).setVisible(true);
        menu.findItem(R.id.call_help).setVisible(false);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.check_answers:
                checkMyAnswers();
                return true;
            case R.id.stage_select:
                listener.callLeveldialog();
                return true;
            case R.id.show_answers:
                listener.showAnswers();
                return true;
            case R.id.show_setting:
                Intent intent=listener.getmyIntent();
                try {
                    startActivityForResult(intent, 1);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(getContext(), "set run issue", Toast.LENGTH_LONG).show();
                }
                listener.saveData();
                listener.saveLastUser();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
    public void checkMyAnswers() {
        wordAdapter.check();
        wordAdapter.notifyDataSetChanged();
        listener.showCongratulations();
    }

    public void updateListfromfile(Boolean flag) {
        if (flag) {
            LiveData<ArrayList<Word>> savedWords = wordViewModel.getWordList();
            int i = 0;
            try {
                ArrayList<String> readed = listener.resList();
                if (!readed.isEmpty()) {

                    for (Word w : savedWords.getValue()) {
                        i = readed.indexOf(w.getName());
                        if (!readed.get(i + 1).equals("null") &&
                                !readed.get(i + 1).equals(readed.get(0)))
                            w.setUserAnswer(readed.get(i + 1));
                    }
                    wordAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
            }
        }
    }

    @Override
    public void onStop() {
        SharedPreferences Sp = PreferenceManager.getDefaultSharedPreferences(getActivity().getBaseContext());
        Boolean myRes = Sp.getBoolean("remember", false);
        if (myRes==false) listener.callMemdialog();
        listener.saveLastUser();
        listener.saveData();
        super.onStop();
    }
}