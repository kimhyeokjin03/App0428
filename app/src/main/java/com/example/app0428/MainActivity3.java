package com.example.app0428;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {
    final static int LINE = 1, CIRCLE = 2, RECTANGLE = 3;
    final static int RED = 4, BLUE = 5, YELLOW = 6;
    static int curShape = LINE;             // default 모형
    static int curColor = RED;              // default 색상
    static Paint paint = new Paint();       // static으로 paint 선언
    MyView myView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myView = new MyView(this);
        paint.setColor(Color.RED);
        paint.setStrokeWidth(10);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        setContentView(myView);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu1, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        super.onOptionsItemSelected(item);
        if (item.getItemId() == R.id.line) {
            curShape = LINE;
        } else if (item.getItemId() == R.id.circle) {
            curShape = CIRCLE;
        } else if (item.getItemId() == R.id.rectangles) {
            curShape = RECTANGLE;
        } else if (item.getItemId() == R.id.red) {
            paint.setColor(Color.RED);
        } else if (item.getItemId() == R.id.blue) {
            paint.setColor(Color.BLUE);
        } else if (item.getItemId() == R.id.yellow) {
            paint.setColor(Color.YELLOW);
        } else if (item.getItemId() == R.id.stroke) {
            paint.setStyle(Paint.Style.STROKE);
        } else if (item.getItemId() == R.id.fill) {
            paint.setStyle(Paint.Style.FILL);
        }

        myView.invalidate();    // 새로 그리기 위해 사용함
        myView.startX = -1;
        myView.startY = -1;
        myView.stopX = -1;
        myView.stopY = -1;
        return true;
    }

        private static class MyView extends View {
            int startX = -1, startY = -1, stopX = -1, stopY = -1;
            public MyView(Context context) {
                super(context);
            }

            @Override
            public boolean onTouchEvent(MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = (int) event.getX();
                        startY = (int) event.getY();
                        break;
                    case MotionEvent.ACTION_MOVE:
                    case MotionEvent.ACTION_UP:
                        stopX = (int) event.getX();
                        stopY = (int) event.getY();
                        this.invalidate();
                        break;
                }
                return true;
            }

        @Override
        protected void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            if (curShape == LINE) {
                canvas.drawLine(startX, startY, stopX, stopY, paint);
            } else if (curShape == CIRCLE) {
                int radius = (int) Math.sqrt(Math.pow(stopX - startX, 2)
                        + Math.pow(stopY - startY, 2));
                canvas.drawCircle(startX, startY, radius, paint);
            } else if (curShape == RECTANGLE) {
                canvas.drawRect(startX, startY, stopX, stopY, paint);
            }
        }
    }
}

// switch-case 문으로 첫 번째 선택 이후에 다른 선택을 할 경우 invalidate를 하여 초기값을 없앤다?

// 현재 기본으로 생성되는 모형의 x, y 좌표가 동일 -1이라는 게 쓰레기값이 아닌?

/*
    paint.setStyle(Paint.Style.FILL);       // 내부 채우기 모드
    paint.setStyle(Paint.Style.STROKE);     // 테두리 모드
 */