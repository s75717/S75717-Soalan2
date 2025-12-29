package com.example.s75717_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";//logcat
    private static final String KEY_COUNTER = "counterKey";
    TextView counterTextView;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate()");

        counterTextView = findViewById(R.id.counter);

        if (savedInstanceState != null) {
            // recreated due to screen rotation
            count = savedInstanceState.getInt(KEY_COUNTER);
            count++; // increment counter by 1 when phone rotated
        } else {
            // first start
            count = 0;
        }

        // update UI
        counterTextView.setText(String.valueOf(count));
    }


    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState()");
        // save the current counter value , did not restart back to 0 even when the phone finished the orientation
        outState.putInt(KEY_COUNTER, count);
    }
    //lifecycle logging requirement
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy()");
    }
}