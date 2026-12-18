package com.anzz.gear;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.IBinder;
import android.provider.Settings;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {
    private WindowManager wm;
    private View panel;
    private WindowManager.LayoutParams params;

    @Override public void onCreate() {
        super.onCreate();
        if (!Settings.canDrawOverlays(this)) { stopSelf(); return; }
        wm = (WindowManager)getSystemService(WINDOW_SERVICE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(14,10,14,10);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.argb(235,5,25,42));
        bg.setCornerRadius(22);
        bg.setStroke(2,Color.rgb(0,200,255));
        box.setBackground(bg);

        TextView title = new TextView(this);
        title.setText("ANZZ GEAR  ⋮");
        title.setTextColor(Color.rgb(0,210,255));
        title.setTextSize(13);
        title.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        box.addView(title);

        TextView info = new TextView(this);
        info.setText("MONITORING AKTIF\\nKetuk × untuk menutup");
        info.setTextColor(Color.WHITE);
        info.setTextSize(11);
        info.setPadding(0,7,0,0);
        box.addView(info);

        title.setOnClickListener(v -> stopSelf());
        box.setOnTouchListener(new View.OnTouchListener() {
            int startX,startY; float touchX,touchY;
            @Override public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction()==MotionEvent.ACTION_DOWN) {
                    startX=params.x; startY=params.y; touchX=e.getRawX(); touchY=e.getRawY(); return true;
                }
                if (e.getAction()==MotionEvent.ACTION_MOVE) {
                    params.x=startX+(int)(e.getRawX()-touchX);
                    params.y=startY+(int)(e.getRawY()-touchY);
                    wm.updateViewLayout(panel,params); return true;
                }
                return false;
            }
        });
        panel=box;
        int type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        );
        params.gravity=Gravity.TOP|Gravity.END;
        params.x=24; params.y=180;
        wm.addView(panel,params);
    }

    @Override public int onStartCommand(Intent intent,int flags,int startId) { return START_NOT_STICKY; }
    @Override public void onDestroy() {
        if (wm!=null && panel!=null) try { wm.removeView(panel); } catch(Exception ignored) {}
        panel=null; super.onDestroy();
    }
    @Override public IBinder onBind(Intent intent) { return null; }
}
