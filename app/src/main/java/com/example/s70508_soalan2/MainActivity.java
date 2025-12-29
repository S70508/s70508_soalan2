package com.example.s70508_soalan2;

import android.os.Bundle;
import android.widget.TextView;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final String TAG ="LifecycleDemo";
    private static final String KEY_COUNTER= "counter value";
    private TextView textViewCounter;
    private int counter=0;
    private boolean firstLaunch=true;
protected void onCreate(Bundle savedInstanceState){
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    
    textViewCounter= findViewById(R.id.textViewCounter);
    
    if (firstLaunch){
    counter=0;
    firstLaunch=false;
    Log.d(TAG, "First Launch.Counter=0");
    }else{
    counter++
    Log.d(TAG, "Rotation detected.Counter will increase to:" +counter);
    }
    
    protected void onStart(){super.onStart();Log.d(TAG,"onStart()");
        protected void onPause(){super.onPause();Log.d(TAG,"onPause()");
            protected void onStop(){super.onStop();Log.d(TAG,"onStop()");
                protected void onDestroy(){super.onDestroy();Log.d(TAG,"onDestroy()");
                    
    protected void onSavedInstanceState( Bundle Bundle outState;
                    outState){
        super.onSaveInstanceState(outState);
        Log.d(TAG "onSavedInstance");
                    }
        