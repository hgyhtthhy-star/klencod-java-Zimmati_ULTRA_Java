package com.zimmati.ultra;
import android.content.*;import android.database.*;import android.database.sqlite.*;import java.security.*;
public class DB extends SQLiteOpenHelper{
 public DB(Context c){super(c,"zimmati.db",null,1);}
 public void onCreate(SQLiteDatabase d){
 d.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY, username TEXT UNIQUE, phone TEXT, pass TEXT)");
 d.execSQL("CREATE TABLE customers(id INTEGER PRIMARY KEY, uid INTEGER, name TEXT, phone TEXT)");
 d.execSQL("CREATE TABLE moves(id INTEGER PRIMARY KEY, uid INTEGER,cid INTEGER,amount REAL,kind TEXT,note TEXT,date TEXT)");
 }
 public void onUpgrade(SQLiteDatabase d,int a,int b){}
 static String hash(String s){try{byte[] b=MessageDigest.getInstance("SHA-256").digest(s.getBytes("UTF-8"));StringBuilder x=new StringBuilder();for(byte v:b)x.append(String.format("%02x",v));return x.toString();}catch(Exception e){return s;}}
 public boolean register(String u,String p,String w){try{ContentValues v=new ContentValues();v.put("username",u);v.put("phone",p);v.put("pass",hash(w));getWritableDatabase().insertOrThrow("users",null,v);return true;}catch(Exception e){return false;}}
 public int login(String u,String w){Cursor c=getReadableDatabase().rawQuery("SELECT id FROM users WHERE username=? AND pass=?",new String[]{u,hash(w)});int n=c.moveToFirst()?c.getInt(0):-1;c.close();return n;}
 public void addCustomer(int u,String n,String p){ContentValues v=new ContentValues();v.put("uid",u);v.put("name",n);v.put("phone",p);getWritableDatabase().insert("customers",null,v);}
 public void move(int u,int c,double a,String k,String note){ContentValues v=new ContentValues();v.put("uid",u);v.put("cid",c);v.put("amount",a);v.put("kind",k);v.put("note",note);v.put("date",java.text.DateFormat.getDateTimeInstance().format(new java.util.Date()));getWritableDatabase().insert("moves",null,v);}
 public Cursor customers(int u){return getReadableDatabase().rawQuery("SELECT c.id,c.name,c.phone,IFNULL((SELECT SUM(CASE WHEN m.kind='دين' THEN m.amount ELSE -m.amount END) FROM moves m WHERE m.cid=c.id),0) FROM customers c WHERE c.uid=? ORDER BY c.name",new String[]{""+u});}
 public Cursor totals(int u){return getReadableDatabase().rawQuery("SELECT IFNULL(SUM(CASE WHEN kind='دين' THEN amount ELSE 0 END),0),IFNULL(SUM(CASE WHEN kind='تسديد' THEN amount ELSE 0 END),0) FROM moves WHERE uid=?",new String[]{""+u});}
 public Cursor history(int u,int c){return getReadableDatabase().rawQuery("SELECT kind,amount,note,date FROM moves WHERE uid=? AND cid=? ORDER BY id DESC",new String[]{""+u,""+c});}
}
