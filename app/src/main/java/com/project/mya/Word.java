package com.project.mya;

import java.nio.channels.Pipe;

public class Word {
    String name;
    String pictureName;
    Integer pictureAdd;
    String type;
    String userAnswer;
    String correct;


    public Word() {}

    public Word(String name, String pictureName, Integer pictureAdd, String type, String userAnswer, String correct) {
        this.name = name;
        this.pictureName=pictureName;
        this.pictureAdd = pictureAdd;
        this.type = type;
        this.userAnswer = userAnswer;
        this.correct=correct;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }
    public Boolean checkAnswer() {
        return name.equalsIgnoreCase(userAnswer);
    }
    public String getCorrect(){
        return correct;
    }
    public void setCorrect(String correct){
        this.correct=correct;
    }

    public String getPicture() {
        return pictureName;
    }

    public void setPicture(String picture) {
        this.pictureName = picture;
    }

    public Integer getPictureAdd() {return pictureAdd;}
    public void setPictureAdd(Integer add) { this.pictureAdd=add;}


}
