package db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

import model.Goal;
import model.User;
import model.Finance;
import model.FinancialStorage;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "finance_db";
    private static final int DATABASE_VERSION = 1;

    // Table
    public static final String TABLE_USER = "User";
    public static final String TABLE_GOAL = "Goal";
    public static final String TABLE_FINANCE = "Finance";
    public static final String TABLE_FINANCIAL_STORAGE = "FinancialStorage";

    // User Table
    public static final String USER_ID = "User_Id";
    public static final String USER_NAME = "User_Name";
    public static final String USERNAME = "Username";
    public static final String PASSWORD = "Password";

    // Goal Table
    public static final String GOAL_ID = "Goal_Id";
    public static final String GOAL_NAME = "Goal_Name";
    public static final String DATE_CREATED = "Date_Created";
    public static final String TARGET_DATE = "Target_Date";
    public static final String TARGET_AMOUNT = "Target_Amount";
    public static final String SAVED_ALREADY = "Saved_Already";
    public static final String MODI_DATE = "Modi_Date";
    public static final String GOAL_COLOR = "Goal_Color";
    public static final String GOAL_ICON = "Goal_Icon";
    public static final String STATUS = "Status";

    // Finance Table
    public static final String FINANCIAL_ID = "Financial_Id";
    public static final String TYPE_OF_FINANCE = "Type_of_Finance";
    public static final String FINANCE_DATE_CREATED = "Date_Created";
    public static final String AMOUNT = "Amount";
    public static final String STORAGE_ID = "Storage_Id";
    public static final String DESCRIPTION = "Description";

    // Financial Storage Table
    public static final String STORAGE_ID_FS = "Storage_Id";
    public static final String STORAGE_NAME = "Storage_Name";
    public static final String STATUS_FS = "Status";
    public static final String USER_ID_FS = "User_Id";


    private static final String CREATE_TABLE_USER = "CREATE TABLE " + TABLE_USER + " ("
            + USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + USER_NAME + " TEXT, "
            + USERNAME + " TEXT, "
            + PASSWORD + " TEXT);";

    private static final String CREATE_TABLE_GOAL = "CREATE TABLE " + TABLE_GOAL + " ("
            + GOAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + USER_ID + " INTEGER, "
            + GOAL_NAME + " TEXT, "
            + DATE_CREATED + " DATE, "
            + TARGET_DATE + " DATE, "
            + TARGET_AMOUNT + " REAL, "
            + SAVED_ALREADY + " REAL, "
            + MODI_DATE + " DATE, "
            + GOAL_COLOR + " TEXT, "
            + GOAL_ICON + " BLOB, "
            + STATUS + " INTEGER, "
            + "FOREIGN KEY(" + USER_ID + ") REFERENCES " + TABLE_USER + "(" + USER_ID + "));";

    private static final String CREATE_TABLE_FINANCE = "CREATE TABLE " + TABLE_FINANCE + " ("
            + FINANCIAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + USER_ID + " INTEGER, "
            + TYPE_OF_FINANCE + " INTEGER, "
            + FINANCE_DATE_CREATED + " DATE, "
            + AMOUNT + " REAL, "
            + STORAGE_ID + " INTEGER, "
            + DESCRIPTION + " TEXT, "
            + "FOREIGN KEY(" + USER_ID + ") REFERENCES " + TABLE_USER + "(" + USER_ID + "), "
            + "FOREIGN KEY(" + STORAGE_ID + ") REFERENCES " + TABLE_FINANCIAL_STORAGE + "(" + STORAGE_ID_FS + "));";

    private static final String CREATE_TABLE_FINANCIAL_STORAGE = "CREATE TABLE " + TABLE_FINANCIAL_STORAGE + " ("
            + STORAGE_ID_FS + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + STORAGE_NAME + " TEXT, "
            + STATUS_FS + " INTEGER, "
            + USER_ID_FS + " INTEGER, "
            + "FOREIGN KEY(" + USER_ID_FS + ") REFERENCES " + TABLE_USER + "(" + USER_ID + "));";


    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_USER);
        db.execSQL(CREATE_TABLE_GOAL);
        db.execSQL(CREATE_TABLE_FINANCE);
        db.execSQL(CREATE_TABLE_FINANCIAL_STORAGE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GOAL);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FINANCE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FINANCIAL_STORAGE);
        onCreate(db);
    }





    public ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER, null);
        if (cursor.moveToFirst()) {
            do {
                User user = new User();
                user.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                user.setNama(cursor.getString(cursor.getColumnIndexOrThrow(USER_NAME)));
                user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(USERNAME)));
                user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(PASSWORD)));
                users.add(user);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return users;
    }

    public boolean insertUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(USER_NAME, user.getNama());
        values.put(USERNAME, user.getUsername());
        values.put(PASSWORD, user.getPassword());
        long result = db.insert(TABLE_USER, null, values);
        db.close();
        return result != -1;
    }

    public ArrayList<User> getUsernamePassword() {
        ArrayList<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_USER, null);
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    User user = new User();
                    user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(USERNAME)));
                    user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(PASSWORD)));

                    users.add(user);
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return users;
    }



    public boolean insertFinance(Finance finance) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(USER_ID, finance.getUserId());
        values.put(TYPE_OF_FINANCE, finance.getTypeOfFinance());
        values.put(FINANCE_DATE_CREATED, finance.getDateCreated());
        values.put(AMOUNT, finance.getAmount());
        values.put(STORAGE_ID, finance.getStorageId());
        values.put(DESCRIPTION, finance.getDescription());
        long result = db.insert(TABLE_FINANCE, null, values);
        db.close();
        return result != -1;
    }

    public ArrayList<Finance> getAllIncome() {
        ArrayList<Finance> finances = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCE + " WHERE " + TYPE_OF_FINANCE + " = 1 ORDER BY " + FINANCE_DATE_CREATED + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Finance finance = new Finance();
                finance.setFinancialId(cursor.getInt(cursor.getColumnIndexOrThrow(FINANCIAL_ID)));
                finance.setTypeOfFinance(cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE)));
                finance.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(FINANCE_DATE_CREATED)));
                finance.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT)));
                finance.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                finance.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DESCRIPTION)));

                finances.add(finance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return finances;
    }

    public ArrayList<Finance> getAllOutcome() {
        ArrayList<Finance> finances = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCE + " WHERE " + TYPE_OF_FINANCE + " = 0 ORDER BY " + FINANCE_DATE_CREATED + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Finance finance = new Finance();
                finance.setFinancialId(cursor.getInt(cursor.getColumnIndexOrThrow(FINANCIAL_ID)));
                finance.setTypeOfFinance(cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE)));
                finance.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(FINANCE_DATE_CREATED)));
                finance.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT)));
                finance.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                finance.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DESCRIPTION)));

                finances.add(finance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return finances;
    }


    public ArrayList<FinancialStorage> getAllFinancialStorage() {
        ArrayList<FinancialStorage> storages = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCIAL_STORAGE, null);
        if (cursor.moveToFirst()) {
            do {
                FinancialStorage storage = new FinancialStorage();
                storage.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID_FS)));
                storage.setStorageName(cursor.getString(cursor.getColumnIndexOrThrow(STORAGE_NAME)));
                storage.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(STATUS_FS)));
                storages.add(storage);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return storages;
    }

    public boolean insertFinancialStorage(FinancialStorage financialStorage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(STORAGE_NAME, financialStorage.getStorageName());
        values.put(STATUS_FS, financialStorage.getStatus());
        values.put(USER_ID_FS, financialStorage.getUserId());
        long result = db.insert(TABLE_FINANCIAL_STORAGE, null, values);
        db.close();
        return result != -1;
    }



    public void deleteFinancialStorage(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FINANCIAL_STORAGE, STORAGE_ID_FS + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public boolean updateFinancialStorage(FinancialStorage financialStorage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(STORAGE_NAME, financialStorage.getStorageName());
        values.put(STATUS_FS, financialStorage.getStatus());

        int result = db.update(TABLE_FINANCIAL_STORAGE, values, STORAGE_ID_FS + " = ?", new String[]{String.valueOf(financialStorage.getStorageId())});
        db.close();

        return result > 0;
    }

    public ArrayList<FinancialStorage> getAllFinancialStorageByUserId(int userId) {
        ArrayList<FinancialStorage> storages = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCIAL_STORAGE + " WHERE " + USER_ID_FS + " = ?", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                FinancialStorage storage = new FinancialStorage();
                storage.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID_FS)));
                storage.setStorageName(cursor.getString(cursor.getColumnIndexOrThrow(STORAGE_NAME)));
                storage.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(STATUS_FS)));
                storages.add(storage);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return storages;
    }


    public ArrayList<Finance> getAllFinanceForUser(int userId) {
        ArrayList<Finance> finances = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // Update the query to filter by userId
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCE + " WHERE " + USER_ID + " = ? ORDER BY " + FINANCE_DATE_CREATED + " ASC", new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                Finance finance = new Finance();
                finance.setFinancialId(cursor.getInt(cursor.getColumnIndexOrThrow(FINANCIAL_ID)));
                finance.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                finance.setTypeOfFinance(cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE)));
                finance.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(FINANCE_DATE_CREATED)));
                finance.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT)));
                finance.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                finance.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DESCRIPTION)));

                finances.add(finance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return finances;
    }


    public boolean insertGoal(Goal goal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(USER_ID, goal.getUserId());
        values.put(GOAL_NAME, goal.getGoalName());
        values.put(DATE_CREATED, goal.getDateCreated());
        values.put(TARGET_DATE, goal.getTargetDate());
        values.put(TARGET_AMOUNT, goal.getTargetAmount());
        values.put(SAVED_ALREADY, goal.getSavedAlready());
        values.put(MODI_DATE, goal.getModiDate());
        values.put(STATUS, goal.getStatus());
        long result = db.insert(TABLE_GOAL, null, values);
        db.close();
        return result != -1;
    }

    public List<Goal> getAllGoals() {
        List<Goal> goalList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_GOAL;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Goal goal = new Goal();
                goal.setGoalId(cursor.getInt(cursor.getColumnIndexOrThrow(GOAL_ID)));
                goal.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                goal.setGoalName(cursor.getString(cursor.getColumnIndexOrThrow(GOAL_NAME)));
                goal.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(DATE_CREATED)));
                goal.setTargetDate(cursor.getString(cursor.getColumnIndexOrThrow(TARGET_DATE)));
                goal.setTargetAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(TARGET_AMOUNT)));
                goal.setSavedAlready(cursor.getDouble(cursor.getColumnIndexOrThrow(SAVED_ALREADY)));
                goal.setModiDate(cursor.getString(cursor.getColumnIndexOrThrow(MODI_DATE)));
                goal.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(STATUS)));

                goalList.add(goal);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return goalList;
    }

    public Goal getGoalById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query("Goal", null, "Goal_Id = ?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Goal goal = new Goal();
            goal.setGoalId(cursor.getInt(cursor.getColumnIndexOrThrow(GOAL_ID)));
            goal.setGoalName(cursor.getString(cursor.getColumnIndexOrThrow(GOAL_NAME)));
            goal.setSavedAlready(cursor.getDouble(cursor.getColumnIndexOrThrow(SAVED_ALREADY)));
            goal.setTargetAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(TARGET_AMOUNT)));
            goal.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(STATUS)));
            cursor.close();
            return goal;
        }
        return null;
    }

    public boolean updateGoal(Goal goal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(GOAL_NAME, goal.getGoalName());
        values.put(SAVED_ALREADY, goal.getSavedAlready());
        values.put(MODI_DATE, goal.getModiDate());
        values.put(STATUS, goal.getStatus());

        int rowsAffected = db.update("Goal", values, "Goal_Id = ?", new String[]{String.valueOf(goal.getGoalId())});
        db.close();
        return rowsAffected>0;

    }

    // DbHelper.java
    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER,
                new String[]{USERNAME},
                USERNAME + " = ?",
                new String[]{username},
                null,
                null,
                null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }

    public User getUserByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER, null, USERNAME + " = ?", new String[]{username}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            User user = new User();
            user.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
            user.setNama(cursor.getString(cursor.getColumnIndexOrThrow(USER_NAME)));
            user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(USERNAME)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(PASSWORD)));
            cursor.close();
            return user;
        }
        return null;
    }





    public double getTotalIncomeForUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        // Sum amounts where user_id matches and type_of_finance is 1 (income)
        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + AMOUNT + ") FROM " + TABLE_FINANCE +
                        " WHERE " + USER_ID + " = ? AND " + TYPE_OF_FINANCE + " = ?",
                new String[]{String.valueOf(userId), "1"}  // 1 for income
        );
        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }

    public double getTotalOutcomeForUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        // Sum amounts where user_id matches and type_of_finance is 0 (outcome)
        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + AMOUNT + ") FROM " + TABLE_FINANCE +
                        " WHERE " + USER_ID + " = ? AND " + TYPE_OF_FINANCE + " = ?",
                new String[]{String.valueOf(userId), "0"}  // 0 for outcome
        );
        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }



    public ArrayList<Finance> getAllIncomeForUser(int userId) {
        ArrayList<Finance> financeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCE + " WHERE " + USER_ID + " = ? AND " + TYPE_OF_FINANCE + " = 1", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                Finance finance = new Finance();
                finance.setFinancialId(cursor.getInt(cursor.getColumnIndexOrThrow(FINANCIAL_ID)));
                finance.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                finance.setTypeOfFinance(cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE)));
                finance.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(FINANCE_DATE_CREATED)));
                finance.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT)));
                finance.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                finance.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DESCRIPTION)));
                financeList.add(finance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close(); // Close the database connection
        return financeList;
    }



    public ArrayList<Finance> getAllOutcomeForUser(int userId) {
        ArrayList<Finance> financeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCE + " WHERE " + USER_ID + " = ? AND " + TYPE_OF_FINANCE + " = 0", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                Finance finance = new Finance();
                finance.setFinancialId(cursor.getInt(cursor.getColumnIndexOrThrow(FINANCIAL_ID)));
                finance.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                finance.setTypeOfFinance(cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE)));
                finance.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(FINANCE_DATE_CREATED)));
                finance.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT)));
                finance.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                finance.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DESCRIPTION)));
                financeList.add(finance);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close(); // Close the database connection
        return financeList;
    }

    public ArrayList<Goal> getAllGoalsForUser(int userId) {
        ArrayList<Goal> goalList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Query to select all goals for a specific user
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_GOAL + " WHERE " + USER_ID + " = ?", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                // Create Goal object and set its properties from the cursor
                Goal goal = new Goal();
                goal.setGoalId(cursor.getInt(cursor.getColumnIndexOrThrow(GOAL_ID)));
                goal.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)));
                goal.setGoalName(cursor.getString(cursor.getColumnIndexOrThrow(GOAL_NAME)));
                goal.setDateCreated(cursor.getString(cursor.getColumnIndexOrThrow(DATE_CREATED)));
                goal.setTargetDate(cursor.getString(cursor.getColumnIndexOrThrow(TARGET_DATE)));
                goal.setTargetAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(TARGET_AMOUNT)));
                goal.setSavedAlready(cursor.getDouble(cursor.getColumnIndexOrThrow(SAVED_ALREADY)));
                goal.setModiDate(cursor.getString(cursor.getColumnIndexOrThrow(MODI_DATE)));
                goal.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow(STATUS)));

                // Add the goal to the list
                goalList.add(goal);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close(); // Close the database connection
        return goalList;
    }

    public ArrayList<FinancialStorage> getAllFinancialStorageForUser(int userId) {
        ArrayList<FinancialStorage> storageList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_FINANCIAL_STORAGE + " WHERE " + USER_ID + " = ?", new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                FinancialStorage storage = new FinancialStorage();
                storage.setStorageId(cursor.getInt(cursor.getColumnIndexOrThrow(STORAGE_ID)));
                storage.setStorageName(cursor.getString(cursor.getColumnIndexOrThrow(STORAGE_NAME)));
                // Set other fields if necessary

                storageList.add(storage);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return storageList;
    }

    public String getTotalFinance(int userId) {
        double totalFinance = 0.0;
        SQLiteDatabase db = this.getReadableDatabase();

        // Modify SQL query to include userId filter
        Cursor cursor = db.rawQuery(
                "SELECT " + AMOUNT + ", " + TYPE_OF_FINANCE + " FROM " + TABLE_FINANCE +
                        " WHERE " + USER_ID + " = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor.moveToFirst()) {
            do {
                double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(AMOUNT));
                int typeOfFinance = cursor.getInt(cursor.getColumnIndexOrThrow(TYPE_OF_FINANCE));
                if (typeOfFinance == 1) {
                    totalFinance += amount;  // Positive value for TypeOfFinance = 1
                } else if (typeOfFinance == 0) {
                    totalFinance -= amount;  // Negative value for TypeOfFinance = 0
                }
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        // Format totalFinance into Rupiah currency format
        return String.format("Rp %,.2f", totalFinance);
    }

    public int getJumlahIncome(int userId) {
        int jumlahIncome = 0;
        SQLiteDatabase db = this.getReadableDatabase();

        // SQL query to count the number of income entries for the given userId
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_FINANCE +
                        " WHERE " + USER_ID + " = ? AND " + TYPE_OF_FINANCE + " = 1",
                new String[]{String.valueOf(userId)}
        );

        if (cursor.moveToFirst()) {
            jumlahIncome = cursor.getInt(0);
        }
        cursor.close();
        db.close();

        return jumlahIncome;
    }

















}
