package com.project.mya;

import android.content.Context;
import android.content.res.AssetManager;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class wordXMLParser {
    final static String KEY_WORD="word";
    final static String KEY_NAME="name";
    final static String KEY_PICTURE="picture";
    final static String KEY_TYPE="type";

    public static ArrayList<Word> parseWords(Context context){
        ArrayList<Word> data = null;
        InputStream in = openWordsFile(context);
        XmlPullParserFactory xmlFactoryObject;
        try {
            xmlFactoryObject = XmlPullParserFactory.newInstance();
            XmlPullParser parser = xmlFactoryObject.newPullParser();

            parser.setInput(in, null);
            int eventType = parser.getEventType();
            Word currentWord = null;
            String inTag = "";
            String strTagText = null;

            while (eventType != XmlPullParser.END_DOCUMENT){
                inTag = parser.getName();
                switch (eventType){
                    case XmlPullParser.START_DOCUMENT:
                        data = new ArrayList<Word>();
                        break;
                    case XmlPullParser.START_TAG:
                        if (inTag.equalsIgnoreCase(KEY_WORD))
                            currentWord = new Word();
                        break;
                    case XmlPullParser.TEXT:
                        strTagText = parser.getText();
                        break;
                    case XmlPullParser.END_TAG:
                        if (inTag.equalsIgnoreCase(KEY_WORD))
                            data.add(currentWord);
                        else if (inTag.equalsIgnoreCase(KEY_NAME))
                            currentWord.name = strTagText;
                        else if (inTag.equalsIgnoreCase(KEY_PICTURE))
                            currentWord.pictureName =strTagText;
                        else if (inTag.equalsIgnoreCase(KEY_TYPE))
                            currentWord.type =strTagText;
                        inTag ="";
                        break;
                }//switch
                eventType = parser.next();
            }//while
        } catch (Exception e) {e.printStackTrace();}
        return data;
    }

    private static InputStream openWordsFile(Context context){
        AssetManager assetManager = context.getAssets();
        InputStream in =null;
        try {
            in = assetManager.open("words.xml");
        } catch (IOException e) {e.printStackTrace();}
        return in;
    }

}
