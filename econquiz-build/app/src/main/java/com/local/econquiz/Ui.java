package com.local.econquiz;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class Ui {
    private Ui() {}
    public static int dp(Context c,int v){return Math.round(v*c.getResources().getDisplayMetrics().density);}
    public static GradientDrawable rounded(int color,float radius,Context c){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(c,(int)radius));return d;}
    public static TextView text(Context c,String value,float sp,int color){TextView t=new TextView(c);t.setText(value);t.setTextSize(sp);t.setTextColor(color);t.setLineSpacing(0f,1.18f);return t;}
    public static LinearLayout.LayoutParams margins(int w,int h,int l,int t,int r,int b,Context c){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.setMargins(dp(c,l),dp(c,t),dp(c,r),dp(c,b));return p;}
    public static void bold(TextView t){t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);}
    public static final int BG=Color.rgb(248,249,252),TEXT=Color.rgb(30,34,45),SUBTEXT=Color.rgb(102,110,126),PRIMARY=Color.rgb(63,81,181),PRIMARY_DARK=Color.rgb(48,63,159),CARD=Color.WHITE,GOOD=Color.rgb(27,130,86),BAD=Color.rgb(190,52,52);
}
