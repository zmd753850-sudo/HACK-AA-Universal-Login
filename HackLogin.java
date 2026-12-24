package com.hackaa.login;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Dark HACK A.A login dialog for apps you own or are authorized to modify. */
public final class HackLogin {
 private HackLogin() {}
 public static void show(Activity activity, LicenseVerifier verifier, LoginListener listener) {
  if (activity == null || activity.isFinishing() || verifier == null) return;
  int white=Color.WHITE, cyan=Color.rgb(75,195,255), muted=Color.rgb(166,187,211);
  LinearLayout root=new LinearLayout(activity); root.setOrientation(1);
  root.setPadding(dp(activity,22),dp(activity,22),dp(activity,22),dp(activity,18));
  root.setBackground(round(Color.rgb(9,15,28),20));
  TextView brand=new TextView(activity); brand.setText("HACK A.A"); brand.setTextColor(cyan);
  brand.setTextSize(23); brand.setTypeface(Typeface.DEFAULT,Typeface.BOLD); brand.setGravity(Gravity.CENTER);
  root.addView(brand,lp());
  TextView sub=new TextView(activity); sub.setText("SECURE GAME ACCESS"); sub.setTextColor(muted);
  sub.setTextSize(11); sub.setGravity(Gravity.CENTER);
  LinearLayout.LayoutParams slp=lp(); slp.bottomMargin=dp(activity,18); root.addView(sub,slp);
  EditText input=new EditText(activity); input.setSingleLine(true); input.setHint("Enter your license key");
  input.setHintTextColor(Color.GRAY); input.setTextColor(white); input.setTextSize(15);
  input.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
  input.setPadding(dp(activity,13),0,dp(activity,13),0); input.setBackground(round(Color.rgb(20,32,51),10));
  root.addView(input,new LinearLayout.LayoutParams(-1,dp(activity,52)));
  TextView status=new TextView(activity); status.setTextColor(muted); status.setTextSize(12);
  status.setGravity(Gravity.CENTER); status.setPadding(0,dp(activity,10),0,dp(activity,5)); root.addView(status,lp());
  Button btn=new Button(activity); btn.setText("ACTIVATE"); btn.setTextColor(white); btn.setAllCaps(false);
  btn.setTypeface(Typeface.DEFAULT,Typeface.BOLD); btn.setBackground(round(Color.rgb(8,127,208),10));
  LinearLayout.LayoutParams blp=lp(); blp.topMargin=dp(activity,12); root.addView(btn,blp);
  AlertDialog dialog=new AlertDialog.Builder(activity).setView(root).setCancelable(false).create();
  btn.setOnClickListener(v->{
   String key=input.getText().toString().trim();
   if(key.isEmpty()){status.setText("Please enter your license key.");return;}
   btn.setEnabled(false); btn.setText("VERIFYING..."); status.setText("Checking license securely...");
   verifier.verify(key,(valid,message)->activity.runOnUiThread(()->{
    if(!dialog.isShowing()||activity.isFinishing())return;
    btn.setEnabled(true);btn.setText("ACTIVATE");
    status.setText(message==null?(valid?"Activated.":"Activation failed."):message);
    if(valid){dialog.dismiss();if(listener!=null)listener.onActivated(key);}
   }));
  });
  dialog.setOnCancelListener(d->{if(listener!=null)listener.onCancelled();});
  dialog.show(); if(dialog.getWindow()!=null)dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
 }
 private static int dp(Activity a,int n){return (int)(n*a.getResources().getDisplayMetrics().density+0.5f);}
 private static LinearLayout.LayoutParams lp(){return new LinearLayout.LayoutParams(-1,-2);}
 private static GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
}
