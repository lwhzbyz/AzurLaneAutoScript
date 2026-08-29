package com.local.econquiz;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private static final int REQUEST_IMPORT_DB=1001;
    public static final String SUBJECT_ECON="经济基础知识",SUBJECT_FIN="金融专业知识和实务";
    private AppDatabase db; private RadioButton econRadio,finRadio; private TextView econStats,finStats;
    @Override protected void onCreate(Bundle b){super.onCreate(b);db=new AppDatabase(this);buildUi();}
    @Override protected void onResume(){super.onResume();refreshStats();}
    private void buildUi(){ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setBackgroundColor(Ui.BG);LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(Ui.dp(this,20),Ui.dp(this,28),Ui.dp(this,20),Ui.dp(this,28));scroll.addView(root,new ScrollView.LayoutParams(-1,-2));TextView title=Ui.text(this,"中级经济师刷题",27,Ui.TEXT);Ui.bold(title);root.addView(title);TextView sub=Ui.text(this,"近年真题 + 当前可用专项题 · 离线题库",14,Ui.SUBTEXT);root.addView(sub,Ui.margins(-1,-2,0,5,0,22,this));TextView choose=Ui.text(this,"选择科目",17,Ui.TEXT);Ui.bold(choose);root.addView(choose);RadioGroup g=new RadioGroup(this);g.setOrientation(RadioGroup.VERTICAL);root.addView(g,Ui.margins(-1,-2,0,10,0,18,this));econRadio=radio(SUBJECT_ECON);finRadio=radio(SUBJECT_FIN);g.addView(econRadio);g.addView(finRadio);econRadio.setChecked(true);econStats=Ui.text(this,"",13,Ui.SUBTEXT);finStats=Ui.text(this,"",13,Ui.SUBTEXT);root.addView(econStats);root.addView(finStats);Button imp=new Button(this);imp.setText("导入 / 更换题库文件");imp.setAllCaps(false);imp.setOnClickListener(v->chooseDatabase());root.addView(imp,Ui.margins(-1,Ui.dp(this,48),0,12,0,14,this));root.addView(action("随机 20 题","从 Core 当前有效题池随机抽题","random",Ui.PRIMARY));root.addView(action("错题回炉","只练习你曾经答错的题","wrong",Color.rgb(217,119,6)));root.addView(action("我的收藏","只练习已收藏的题","bookmark",Color.rgb(98,76,168)));TextView note=Ui.text(this,"说明：题库来源包含考生回忆版及第三方整理资料。APP 优先采用已人工修正答案。",12.5f,Ui.SUBTEXT);note.setBackground(Ui.rounded(Color.rgb(238,241,247),12,this));note.setPadding(Ui.dp(this,14),Ui.dp(this,12),Ui.dp(this,14),Ui.dp(this,12));root.addView(note,Ui.margins(-1,-2,0,22,0,0,this));setContentView(scroll);}
    private RadioButton radio(String s){RadioButton r=new RadioButton(this);r.setText(s);r.setTextSize(17);r.setTextColor(Ui.TEXT);r.setPadding(Ui.dp(this,8),Ui.dp(this,10),Ui.dp(this,8),Ui.dp(this,10));return r;}
    private View action(String title,String sub,String mode,int color){LinearLayout c=new LinearLayout(this);c.setOrientation(LinearLayout.VERTICAL);c.setPadding(Ui.dp(this,18),Ui.dp(this,15),Ui.dp(this,18),Ui.dp(this,15));c.setBackground(Ui.rounded(Ui.CARD,14,this));c.setElevation(Ui.dp(this,1));TextView a=Ui.text(this,title,17,color);Ui.bold(a);TextView b=Ui.text(this,sub,13,Ui.SUBTEXT);c.addView(a);c.addView(b);c.setOnClickListener(v->launch(mode));c.setLayoutParams(Ui.margins(-1,-2,0,6,0,6,this));return c;}
    private String subject(){return finRadio.isChecked()?SUBJECT_FIN:SUBJECT_ECON;}
    private void launch(String mode){String s=subject();int n="wrong".equals(mode)?db.getWrongCount(s):("bookmark".equals(mode)?db.getBookmarkCount(s):db.getCoreCount(s));if(n<=0){Toast.makeText(this,"暂无可练习题目",Toast.LENGTH_SHORT).show();return;}Intent i=new Intent(this,QuizActivity.class);i.putExtra("subject",s);i.putExtra("mode",mode);i.putExtra("limit",Math.min(20,n));startActivity(i);}
    private void refreshStats(){if(econStats==null)return;if(!db.hasDatabase()){econStats.setText("尚未导入题库，请先选择 app_seed.sqlite");finStats.setText("");return;}econStats.setText("经济基础：Core "+db.getCoreCount(SUBJECT_ECON)+" 题 · 错题 "+db.getWrongCount(SUBJECT_ECON)+" · 收藏 "+db.getBookmarkCount(SUBJECT_ECON));finStats.setText("金融：Core "+db.getCoreCount(SUBJECT_FIN)+" 题 · 错题 "+db.getWrongCount(SUBJECT_FIN)+" · 收藏 "+db.getBookmarkCount(SUBJECT_FIN));}
    private void chooseDatabase(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");startActivityForResult(i,REQUEST_IMPORT_DB);}
    @Override protected void onActivityResult(int r,int result,Intent data){super.onActivityResult(r,result,data);if(r==REQUEST_IMPORT_DB&&result==RESULT_OK&&data!=null&&data.getData()!=null){Uri u=data.getData();try{db.importDatabase(u);Toast.makeText(this,"题库导入成功",Toast.LENGTH_SHORT).show();refreshStats();}catch(Exception e){Toast.makeText(this,"题库导入失败："+e.getMessage(),Toast.LENGTH_LONG).show();}}}
    @Override protected void onDestroy(){if(db!=null)db.close();super.onDestroy();}
}
