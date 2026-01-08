package com.project.mya;

import android.os.Bundle;
import android.os.PersistableBundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceFragmentCompat;

public class Setting extends AppCompatActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.setting);
        getSupportFragmentManager().beginTransaction().replace(R.id.idFrame, new settingFragment()).commit();
               // (CheckBoxPreference)findViewById(R.id.me);
    }

    public static class settingFragment extends PreferenceFragmentCompat {
        CheckBoxPreference me, rem;
        /*
        @Override
        public void onCreate(Bundle savedInstanceState){

            super.onCreate(savedInstanceState);
            addPreferencesFromResource(R.xml.settingscreen);
        }

         */

        @Override
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.setting, rootKey);
            me=findPreference("rememberMe");
            rem=findPreference("remember");
        }

        public void setUs(Boolean f){
            this.me.setChecked(f);
        }
        public void setMem(Boolean f){
            this.rem.setChecked(f);
        }




    }

}