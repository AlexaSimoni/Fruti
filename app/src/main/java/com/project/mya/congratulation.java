package com.project.mya;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class congratulation extends Fragment {
    TextView greating, messageMr, message, level, score, time;
    String name, email;
    ImageView image;

    Button buttonTry, buttonNew, buttonBck;
    FragListener5 listener;
    wordViewModel wordViewModel;
    public TextView getTime(){
        return time;
    }
    public void setTime(int time){
        this.time.setText("YOur time: "+time);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        try{
            this.listener = (FragListener5)context;
        }catch(ClassCastException e) {
            throw new ClassCastException("the class " +
                    context.getClass().getName() +
                    " must implements the interface 'FragAListener'");
        }
        super.onAttach(context);
    }


    @Override
    public View onCreateView( LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        setHasOptionsMenu(true);
        return inflater.inflate(R.layout.fragment_congratulation,container,false);
    }

    @Override
    public void onViewCreated(View view,  Bundle savedInstanceState) {
        this.greating=(TextView)view.findViewById(R.id.congrate);
        this.messageMr=(TextView)view.findViewById(R.id.messageMr);
        this.message=(TextView)view.findViewById(R.id.message);
        this.level=(TextView)view.findViewById(R.id.levelText);
        this.score=(TextView)view.findViewById(R.id.textSc);
        this.time=(TextView)view.findViewById(R.id.textT);
        messageMr.setText("Mr/Mrs "+listener.getUser());
        this.image=view.findViewById(R.id.imageView);
        wordViewModel=listener.getWordViewModel();
        String type=wordViewModel.getSelectedType().getValue();
        int reply=reply();
        int grade=getGrade();
        level.setText("level: "+(level(type)+1)+" - "+type);
        score.setText("correct answers: "+grade+"/"+wordViewModel.getWordList().getValue().size());
        if(reply==1) {
            greating.setText("Congratulations!");
            message.setText("you did great!");
            image.setImageResource(R.drawable.pineapple_rem);
        }
        if(reply==2) {
            greating.setText("Congratulations!");
            message.setText("you passed");
            image.setImageResource(R.drawable.apple_rem);
        }
        if(reply==3) {
            greating.setText("Sorry...");
            message.setText("you answered only "+grade+" tasks correct");
            image.setImageResource(R.drawable.lemon_rem);
        }

        buttonTry=view.findViewById(R.id.button3);
        buttonTry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    listener.createGame(type, false);
            }
        });
        buttonNew=view.findViewById(R.id.button4);
        buttonNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.callLeveldialog();
            }
        });
        buttonBck=view.findViewById(R.id.button5);
        buttonBck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().onBackPressed();

            }
        });
        super.onViewCreated(view, savedInstanceState);
    }

    public int getGrade(){
        int count=0;
        for (Word w: wordViewModel.getWordList().getValue()){
            if (w.getCorrect()=="V") count++;
        }
        return count;
    }
    public int reply(){
        int rep;
        int size=wordViewModel.getWordList().getValue().size();
        int grd=getGrade();
        if ((float)grd/size>0.7) { rep=1;}
        else if ((float)grd/size>0.5) { rep=2;}
        else { rep=3;}
        return rep;
    }
     public int level(String str){
        if (str.equals("fruit")) return 0;
        else if (str.equals("vegetable")) return 1;
        else return 2;
     }
    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu,menu);
        menu.findItem(R.id.show_answers).setVisible(true);
        menu.findItem(R.id.show_setting).setVisible(true);
        menu.findItem(R.id.call_help).setVisible(false);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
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
                // saveData();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    public interface FragListener5{
        //public void setGame(int i);
        public String getUser();
        public void callLeveldialog();
        public wordViewModel getWordViewModel();
        public void createGame(String str, Boolean flag);
        public Intent getmyIntent();
        public void showAnswers();
    }
}