package com.project.mya;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;

public class wordViewModel extends AndroidViewModel {
    private MutableLiveData<ArrayList<Word>> mWordList;
    private MutableLiveData <Integer> itemSelected;
    private MutableLiveData<String> mType;



    public wordViewModel(@NonNull Application application) {
        super(application);
        mWordList=new MutableLiveData<>();
        itemSelected=new MutableLiveData<>();
        mType=new MutableLiveData<>();
    }

    public void initWordList(ArrayList<Word> list){ mWordList.setValue(list);}
    public void initSelected(Integer i) { itemSelected.setValue(i);}

    public void intSelectedType(String tp) { mType.setValue(tp);}

    public LiveData<ArrayList<Word>> getWordList() {return mWordList;}
    public LiveData<Integer> getSelectedItem() {return itemSelected;}

    public LiveData<String> getSelectedType() { return mType;}

    public void resetViewModel(){
        this.initWordList(null);
        this.initSelected(null);
        this.intSelectedType(null);
    }
}
