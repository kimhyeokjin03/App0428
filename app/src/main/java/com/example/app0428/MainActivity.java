package com.example.app0428;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(new MyView(this));
    }
    private static class MyView extends View {      // MyView로 xml 사용X
        public MyView(Context context) {
            super(context);
        }

        @Override
        protected void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            Paint paint = new Paint();
            paint.setColor(0xFFFF0000);
            paint.setStyle(Paint.Style.FILL);       // 내부 채우기 모드
            paint.setAntiAlias(true);               // 매끈하게 그리기
            canvas.drawCircle(500, 500, 200, paint);
            paint.setColor(Color.BLUE);
            paint.setStyle(Paint.Style.STROKE);     // 테두리 모드
            paint.setStrokeWidth(20);
            canvas.drawRect(500, 800, 700, 1000, paint);

            // drawRoundRect는 끝이 둥근
        }
    }
}