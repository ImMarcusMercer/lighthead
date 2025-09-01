package com.example.redblueapp;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

//Red green yellow
//red yellow green, green yellow red vice versa
//Start button - start loop

public class MainActivity extends AppCompatActivity {

    private LinearLayout rootLayout;
    private Button change, disco;
    private boolean disco_mode=false;

    private final int[] index = {0};
    private final int[] direction = {1}; // if end is reached, flip (1, -1)
    private final String[] colors_name = new String[]{
            "RED", "YELLOW", "GREEN"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final int[] _colorList = new int[]{
                getResources().getColor(R.color.red),
                getResources().getColor(R.color.yellow),
                getResources().getColor(R.color.green),
        };

        rootLayout = findViewById(R.id.rootLayout);
        change= findViewById(R.id.changeButton);
        disco=findViewById(R.id.discoMode);

        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rootLayout.setBackgroundColor(_colorList[index[0]]);
                change.setText(colors_name[index[0]]);

                index[0] += direction[0];

                if (index[0] == _colorList.length - 1 || index[0] == 0) {
                    direction[0] *= -1;
                }
            }
        });

        disco.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                toggle();

                if (disco_mode) {
                    disco.setText("Stop");
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (disco_mode) {
                                rootLayout.setBackgroundColor(_colorList[index[0]]);
                                change.setText(colors_name[index[0]]);

                                index[0] += direction[0];

                                if (index[0] == _colorList.length - 1 || index[0] == 0) {
                                    direction[0] *= -1;
                                }

                                handler.postDelayed(this, 1000);
                            }
                        }
                    }, 10);
                }


                else
                {
                    disco.setText("Start!");
                    rootLayout.setBackgroundColor(Color.RED);
                }
            }
        });
    }
    private void toggle(){
        if(disco_mode){
            disco_mode=false;
        }
        else{
            disco_mode=true;
        }
    }
}
