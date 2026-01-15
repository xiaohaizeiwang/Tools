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

import CustomClass.ImportantInfo;
import CustomClass.QuestionInfo;
import CustomClass.StockInfo;

public class InfoDBHepler extends SQLiteOpenHelper {
    private static final String DB_NAME = "Custom.db";
    private static final String TABLE_NAME = "infoes";
    private static final int DB_VERSION = 1;
    private static InfoDBHepler mHelper = null;
    private SQLiteDatabase mRDB = null;
    private SQLiteDatabase mWDB = null;

    private InfoDBHepler(Context context) {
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

    public static InfoDBHepler getInstance(Context context) {
        if (mHelper == null) {
            mHelper = new InfoDBHepler(context);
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

    public long insert(ImportantInfo iptInfo) {
        ContentValues values = new ContentValues();
        values.put("Title", iptInfo.m_Title);
        values.put("Content", iptInfo.m_Content);
        values.put("remarks", iptInfo.m_Remarks);
        values.put("ShowIndex", iptInfo.m_ShowIndex);
        values.put("permission", iptInfo.m_Permission);
        try {
            return mWDB.insert(TABLE_NAME, null, values);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public long deleteById(long id) {
        //删除所有
        //mWDB.delete(TABLE_NAME, "1=1", null);
        return mWDB.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
    }

    public long update(ImportantInfo iptInfo) {
        ContentValues values = new ContentValues();
        values.put("Title", iptInfo.m_Title);
        values.put("Content", iptInfo.m_Content);
        values.put("remarks", iptInfo.m_Remarks);
        values.put("ShowIndex", iptInfo.m_ShowIndex);
        values.put("permission", iptInfo.m_Permission);
        return mWDB.update(TABLE_NAME, values, "id=?", new String[]{String.valueOf(iptInfo.m_Id)});
    }

    public List<ImportantInfo> queryAll() {
        List<ImportantInfo> list = new ArrayList<>();
        // 执行记录查询动作，该语句返回结果集的游标
        Cursor cursor = mRDB.query(TABLE_NAME, null, null, null, null, null, null);
        // 循环取出游标指向的每条记录
        while (cursor.moveToNext()) {
            ImportantInfo iptInfo=new ImportantInfo();
            iptInfo.m_Id = cursor.getInt(0);
            iptInfo.m_Title = cursor.getString(1);
            iptInfo.m_Content = cursor.getString(2);
            iptInfo.m_Remarks = cursor.getString(3);
            iptInfo.m_ShowIndex = cursor.getInt(4);
            iptInfo.m_Permission = cursor.getInt(0);
            list.add(iptInfo);
        }
        return list;
    }

    public ImportantInfo queryById(int nId) {
        // 执行记录查询动作，该语句返回结果集的游标
        Cursor cursor = mRDB.query(TABLE_NAME, null, "id=?", new String[]{String.valueOf(nId)}, null, null, null);
        // 循环取出游标指向的每条记录

        ImportantInfo iptInfo = new ImportantInfo();
        if (cursor.moveToNext()) {
            iptInfo.m_Id = cursor.getInt(0);
            iptInfo.m_Title = cursor.getString(1);
            iptInfo.m_Content = cursor.getString(2);
            iptInfo.m_Remarks = cursor.getString(3);
            iptInfo.m_ShowIndex = cursor.getInt(4);
            iptInfo.m_Permission = cursor.getInt(0);
        }
        return iptInfo;
    }

}
