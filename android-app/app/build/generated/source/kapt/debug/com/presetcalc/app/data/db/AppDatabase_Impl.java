package com.presetcalc.app.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile PresetTypeDao _presetTypeDao;

  private volatile PresetButtonDao _presetButtonDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `preset_types` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `sortOrder` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `preset_buttons` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `typeId` INTEGER NOT NULL, `label` TEXT NOT NULL, `value` REAL NOT NULL, `sortOrder` INTEGER NOT NULL, FOREIGN KEY(`typeId`) REFERENCES `preset_types`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_preset_buttons_typeId` ON `preset_buttons` (`typeId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '78da24eeda5b38bf46a0c74d24409c61')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `preset_types`");
        db.execSQL("DROP TABLE IF EXISTS `preset_buttons`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPresetTypes = new HashMap<String, TableInfo.Column>(3);
        _columnsPresetTypes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetTypes.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetTypes.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPresetTypes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPresetTypes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPresetTypes = new TableInfo("preset_types", _columnsPresetTypes, _foreignKeysPresetTypes, _indicesPresetTypes);
        final TableInfo _existingPresetTypes = TableInfo.read(db, "preset_types");
        if (!_infoPresetTypes.equals(_existingPresetTypes)) {
          return new RoomOpenHelper.ValidationResult(false, "preset_types(com.presetcalc.app.data.db.PresetType).\n"
                  + " Expected:\n" + _infoPresetTypes + "\n"
                  + " Found:\n" + _existingPresetTypes);
        }
        final HashMap<String, TableInfo.Column> _columnsPresetButtons = new HashMap<String, TableInfo.Column>(5);
        _columnsPresetButtons.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetButtons.put("typeId", new TableInfo.Column("typeId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetButtons.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetButtons.put("value", new TableInfo.Column("value", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPresetButtons.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPresetButtons = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPresetButtons.add(new TableInfo.ForeignKey("preset_types", "CASCADE", "NO ACTION", Arrays.asList("typeId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPresetButtons = new HashSet<TableInfo.Index>(1);
        _indicesPresetButtons.add(new TableInfo.Index("index_preset_buttons_typeId", false, Arrays.asList("typeId"), Arrays.asList("ASC")));
        final TableInfo _infoPresetButtons = new TableInfo("preset_buttons", _columnsPresetButtons, _foreignKeysPresetButtons, _indicesPresetButtons);
        final TableInfo _existingPresetButtons = TableInfo.read(db, "preset_buttons");
        if (!_infoPresetButtons.equals(_existingPresetButtons)) {
          return new RoomOpenHelper.ValidationResult(false, "preset_buttons(com.presetcalc.app.data.db.PresetButton).\n"
                  + " Expected:\n" + _infoPresetButtons + "\n"
                  + " Found:\n" + _existingPresetButtons);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "78da24eeda5b38bf46a0c74d24409c61", "f80c0b5dae6a0daa0f0b4910150c2479");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "preset_types","preset_buttons");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `preset_types`");
      _db.execSQL("DELETE FROM `preset_buttons`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PresetTypeDao.class, PresetTypeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PresetButtonDao.class, PresetButtonDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public PresetTypeDao presetTypeDao() {
    if (_presetTypeDao != null) {
      return _presetTypeDao;
    } else {
      synchronized(this) {
        if(_presetTypeDao == null) {
          _presetTypeDao = new PresetTypeDao_Impl(this);
        }
        return _presetTypeDao;
      }
    }
  }

  @Override
  public PresetButtonDao presetButtonDao() {
    if (_presetButtonDao != null) {
      return _presetButtonDao;
    } else {
      synchronized(this) {
        if(_presetButtonDao == null) {
          _presetButtonDao = new PresetButtonDao_Impl(this);
        }
        return _presetButtonDao;
      }
    }
  }
}
