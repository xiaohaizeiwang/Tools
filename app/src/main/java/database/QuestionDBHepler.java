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

import CustomClass.QuestionInfo;
import CustomClass.StockInfo;

public class QuestionDBHepler  extends SQLiteOpenHelper {

    private static final String DB_NAME = "Custom.db";
    private static final String TABLE_NAME = "questions";
    private static final int DB_VERSION = 1;
    private static QuestionDBHepler mHelper = null;
    private SQLiteDatabase mRDB = null;
    private SQLiteDatabase mWDB = null;

    private QuestionDBHepler(Context context) {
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

    public static QuestionDBHepler getInstance(Context context) {
        if (mHelper == null) {
            mHelper = new QuestionDBHepler(context);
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

    public long insert(QuestionInfo qstInfo) {
        ContentValues values = new ContentValues();
        values.put("Title", qstInfo.m_Title);
        values.put("Content", qstInfo.m_Content);
        values.put("TypeId", qstInfo.m_TypeId);
        values.put("NumOfViews", qstInfo.m_NumOfViews);
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
        String formattedDate=sdf.format(new Date());
        values.put("CreateTime", formattedDate);
        // 执行插入记录动作，该语句返回插入记录的行号
        // 如果第三个参数values 为Null或者元素个数为0， 由于insert()方法要求必须添加一条除了主键之外其它字段为Null值的记录，
        // 为了满足SQL语法的需要， insert语句必须给定一个字段名 ，如：insert into person(name) values(NULL)，
        // 倘若不给定字段名 ， insert语句就成了这样： insert into person() values()，显然这不满足标准SQL的语法。
        // 如果第三个参数values 不为Null并且元素的个数大于0 ，可以把第二个参数设置为null 。
        //return mWDB.insert(TABLE_NAME, null, values);
        try {
            return mWDB.insert(TABLE_NAME, null, values);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public long deleteById(int id) {
        //删除所有
        return mWDB.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
    }

    public long update(QuestionInfo qstInfo) {
        ContentValues values = new ContentValues();
        values.put("Title", qstInfo.m_Title);
        values.put("Content", qstInfo.m_Content);
        values.put("TypeId", qstInfo.m_TypeId);
        values.put("NumOfViews", qstInfo.m_NumOfViews);

        return mWDB.update(TABLE_NAME, values, "id=?", new String[]{String.valueOf(qstInfo.m_Id)});
    }

    public List<QuestionInfo> queryAll() {
        List<QuestionInfo> list = new ArrayList<>();
        // 执行记录查询动作，该语句返回结果集的游标
        try
        {
            Cursor cursor = mRDB.query(TABLE_NAME, null, null, null, null, null, "NumOfViews DESC");
            // 循环取出游标指向的每条记录
            while (cursor.moveToNext()) {
                QuestionInfo qstInfo = new QuestionInfo();

                qstInfo.m_Id=cursor.getInt(0);
                qstInfo.m_Title = cursor.getString(1);
                qstInfo.m_Content = cursor.getString(2);
                qstInfo.m_TypeId = cursor.getInt(3);
                qstInfo.m_NumOfViews = cursor.getInt(4);
                qstInfo.m_CreateTime = cursor.getString(5);
                list.add(qstInfo);
            }
        }
        catch (Exception e) {
            e.printStackTrace();

        };


        return list;
    }

    public List<QuestionInfo> queryByTypeId(int nTypeId) {
        List<QuestionInfo> list = new ArrayList<>();
        // 执行记录查询动作，该语句返回结果集的游标
        try
        {
            Cursor cursor = mRDB.query(TABLE_NAME, null, "TypeId=?", new String[]{String.valueOf(nTypeId)}, null, null, "NumOfViews DESC");
            // 循环取出游标指向的每条记录
            while (cursor.moveToNext()) {
                QuestionInfo qstInfo = new QuestionInfo();

                qstInfo.m_Id=cursor.getInt(0);
                qstInfo.m_Title = cursor.getString(1);
                qstInfo.m_Content = cursor.getString(2);
                qstInfo.m_TypeId = cursor.getInt(3);
                qstInfo.m_NumOfViews = cursor.getInt(4);
                qstInfo.m_CreateTime = cursor.getString(5);
                list.add(qstInfo);
            }
        }
        catch (Exception e) {
            e.printStackTrace();

        };


        return list;
    }

    public QuestionInfo queryById(int nId) {
        // 执行记录查询动作，该语句返回结果集的游标
        Cursor cursor = mRDB.query(TABLE_NAME, null, "id=?", new String[]{String.valueOf(nId)}, null, null, null);
        // 循环取出游标指向的每条记录

        QuestionInfo qstInfo = new QuestionInfo();
        if (cursor.moveToNext()) {
            qstInfo.m_Id=cursor.getInt(0);
            qstInfo.m_Title = cursor.getString(1);
            qstInfo.m_Content = cursor.getString(2);
            qstInfo.m_TypeId = cursor.getInt(3);
            qstInfo.m_NumOfViews = cursor.getInt(4);
            qstInfo.m_CreateTime = cursor.getString(5);
        }
        return qstInfo;
    }
}
