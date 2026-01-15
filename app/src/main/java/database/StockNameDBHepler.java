package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import CustomClass.StockInfo;

public class StockNameDBHepler extends SQLiteOpenHelper {
    private static final String DB_NAME = "Custom.db";
    private static final String TABLE_NAME = "StockName";
    private static final int DB_VERSION = 1;
    private static StockNameDBHepler mHelper = null;
    private SQLiteDatabase mRDB = null;
    private SQLiteDatabase mWDB = null;

    private StockNameDBHepler(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // 打开数据库的读连接
    public SQLiteDatabase openReadLink() {
        if (mRDB == null || !mRDB.isOpen()) {
            mRDB = mHelper.getReadableDatabase();
        }
        return mRDB;
    }

    // 打开数据库的写连接
    public SQLiteDatabase openWriteLink() {
        if (mWDB == null || !mWDB.isOpen()) {
            mWDB = mHelper.getWritableDatabase();
        }
        return mWDB;
    }

    // 关闭数据库连接
    public void closeLink() {
        if (mRDB != null && mRDB.isOpen()) {
            mRDB.close();
            mRDB = null;
        }

        if (mWDB != null && mWDB.isOpen()) {
            mWDB.close();
            mWDB = null;
        }
    }

    public static StockNameDBHepler getInstance(Context context) {
        if (mHelper == null) {
            mHelper = new StockNameDBHepler(context);
        }
        return mHelper;
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String sql = "CREATE TABLE IF NOT EXISTS StockDetails (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                " Name CHAR (256) NOT NULL, " +
                " Number1 INTEGER NOT NULL," +
                " Phase1 REAL NOT NULL," +
                " Cost1 REAL NOT NULL," +
                " Number2 INTEGER NOT NULL," +
                " Phase2 REAL NOT NULL," +
                " Cost2 REAL NOT NULL,"+
                " MinPos INTEGER NOT NULL,"+
                " MPosPrice REAL NOT NULL,"+
                " CurPrice REAL NOT NULL,"+
                " Market INTEGER NOT NULL DEFAULT (- 1), " +
                " StockCode TEXT (128),"+
                " SimplifiedName TEXT (128),"+
                " IsShow INTEGER DEFAULT (0),"+
                " TotalPosition INTEGER NOT NULL DEFAULT (0),"+
                " ShowIndex INTEGER NOT NULL,"+
                " HistoryInfo TEXT," +
                " CreateTime VARCHAR NOT NULL);";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE IF NOT EXISTS StockName (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                " Name VARCHAR NOT NULL," +
                " Time VARCHAR NOT NULL);";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE IF NOT EXISTS questions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                " Title VARCHAR NOT NULL," +
                " Content VARCHAR NOT NULL," +
                " TypeId INTEGER  NOT NULL,"+
                " NumOfViews LONG NOT NULL,"+
                " CreateTime VARCHAR NOT NULL);";
        sqLiteDatabase.execSQL(sql);

        sql = "CREATE TABLE IF NOT EXISTS infoes ("+
                "id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,"+
                " title CHAR (255),"+
                " content CHAR (255),"+
                " remarks CHAR (500),"+
                " ShowIndex INTEGER NOT NULL,"+
                " permission INT8 NOT NULL);";
        sqLiteDatabase.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
//        String sql = "ALTER TABLE " + TABLE_NAME + " ADD COLUMN phone VARCHAR;";
//        sqLiteDatabase.execSQL(sql);
//        sql = "ALTER TABLE " + TABLE_NAME + " ADD COLUMN password VARCHAR;";
//        sqLiteDatabase.execSQL(sql);
    }

    public int insert(String strName) {
        int nNum=queryByName(strName);
        if(nNum>0)
        {
            return -2;
        }

        ContentValues values = new ContentValues();
        values.put("Name", strName);
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
        String formattedDate=sdf.format(new Date());
        values.put("Time", formattedDate);

        try {
            mWDB.insert(TABLE_NAME, null, values);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
        return 0;
    }

    public long deleteByName(String name) {
        //删除所有
        //mWDB.delete(TABLE_NAME, "1=1", null);
        return mWDB.delete(TABLE_NAME, "Name=?", new String[]{name});
    }

    public long update(String name) {
        ContentValues values = new ContentValues();
        values.put("Name", name);
        return mWDB.update(TABLE_NAME, values, "Name=?", new String[]{name});
    }

    public List<String> queryAll() {
        List<String> list = new ArrayList<>();
        // 执行记录查询动作，该语句返回结果集的游标
        Cursor cursor = mRDB.query(TABLE_NAME, null, null, null, null, null, null);
        // 循环取出游标指向的每条记录
        while (cursor.moveToNext()) {
            String strName = cursor.getString(1);
            list.add(strName);
        }
        return list;
    }

    public int queryByName(String name) {
        int nNum=0;
        // 执行记录查询动作，该语句返回结果集的游标
        Cursor cursor = mRDB.query(TABLE_NAME, null, "Name=?", new String[]{name}, null, null, null);
        // 循环取出游标指向的每条记录
        if (cursor.moveToNext()) {
            return 1;
        }
        return 0;
    }
}
