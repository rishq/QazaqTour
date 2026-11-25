package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q860 extends mj60 {
    public final f340 e;
    public boolean f;

    public q860(ln60 ln60Var) {
        super(ln60Var);
        this.e = new f340(this, ((ln60) this.c).b);
    }

    public static long b2(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j = cursorQuery.getLong(0);
            cursorQuery.close();
            return j;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:110:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0060, SQLiteException -> 0x0064, SQLiteDatabaseLockedException -> 0x0068, SQLiteFullException -> 0x00c7, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:25:0x0055, B:27:0x005b, B:40:0x007d, B:42:0x009f, B:44:0x00a7, B:46:0x00af, B:58:0x00cf), top: B:107:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103 A[Catch: all -> 0x0107, TryCatch #4 {all -> 0x0107, blocks: (B:73:0x00fd, B:75:0x0103, B:78:0x010b), top: B:110:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    public final boolean c2(int i, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseE2;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        long j;
        long j2;
        long jDelete;
        S1();
        boolean z3 = false;
        z3 = false;
        if (!this.f) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(LinkHeader.Parameters.Type, Integer.valueOf(i));
            contentValues.put("entry", bArr);
            int i2 = 0;
            int i3 = 5;
            for (int i4 = 5; i2 < i4; i4 = 5) {
                Cursor cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                cursor = null;
                Cursor cursor2 = null;
                Cursor cursor3 = null;
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseE2 = e2();
                    if (sQLiteDatabaseE2 != null) {
                        try {
                            try {
                                sQLiteDatabaseE2.beginTransaction();
                                cursorRawQuery = sQLiteDatabaseE2.rawQuery("select count(1) from messages", null);
                                if (cursorRawQuery == null) {
                                    j = 0;
                                    if (j >= 100000) {
                                        j().h.b("Data loss, local db full");
                                        j2 = 100001 - j;
                                        jDelete = sQLiteDatabaseE2.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                        if (jDelete != j2) {
                                            vd60 vd60Var = j().h;
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                            vd60Var.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                        } else {
                                            z = z3 ? 1 : 0;
                                            z2 = true;
                                        }
                                    } else {
                                        z = z3 ? 1 : 0;
                                        z2 = true;
                                    }
                                    sQLiteDatabaseE2.insertOrThrow("messages", null, contentValues);
                                    sQLiteDatabaseE2.setTransactionSuccessful();
                                    sQLiteDatabaseE2.endTransaction();
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    sQLiteDatabaseE2.close();
                                    return z2;
                                }
                                try {
                                    try {
                                        try {
                                            if (cursorRawQuery.moveToFirst()) {
                                                j = cursorRawQuery.getLong(z3 ? 1 : 0);
                                            } else {
                                                j = 0;
                                            }
                                            if (j >= 100000) {
                                                try {
                                                    j().h.b("Data loss, local db full");
                                                    j2 = 100001 - j;
                                                    jDelete = sQLiteDatabaseE2.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                    if (jDelete != j2) {
                                                        vd60 vd60Var2 = j().h;
                                                        z = z3 ? 1 : 0;
                                                        try {
                                                            try {
                                                                z2 = true;
                                                                try {
                                                                    vd60Var2.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                                                } catch (SQLiteFullException e) {
                                                                    e = e;
                                                                    cursor3 = cursorRawQuery;
                                                                    j().h.a(e, "Error writing entry; local database full");
                                                                    this.f = true;
                                                                    if (cursor3 != null) {
                                                                        cursor3.close();
                                                                    }
                                                                    if (sQLiteDatabaseE2 != null) {
                                                                        sQLiteDatabaseE2.close();
                                                                    }
                                                                    i2++;
                                                                    z3 = z;
                                                                } catch (SQLiteException e2) {
                                                                    e = e2;
                                                                    sQLiteDatabase = sQLiteDatabaseE2;
                                                                    if (sQLiteDatabase != null) {
                                                                        if (sQLiteDatabase.inTransaction()) {
                                                                            sQLiteDatabase.endTransaction();
                                                                        }
                                                                    }
                                                                    j().h.a(e, "Error writing entry to local database");
                                                                    this.f = z2;
                                                                    if (cursorRawQuery != null) {
                                                                        cursorRawQuery.close();
                                                                    }
                                                                    if (sQLiteDatabase != null) {
                                                                        sQLiteDatabase.close();
                                                                    }
                                                                    i2++;
                                                                    z3 = z;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused) {
                                                                cursor2 = cursorRawQuery;
                                                                SystemClock.sleep(i3);
                                                                i3 += 20;
                                                                if (cursor2 != null) {
                                                                    cursor2.close();
                                                                }
                                                                if (sQLiteDatabaseE2 != null) {
                                                                    sQLiteDatabaseE2.close();
                                                                }
                                                                i2++;
                                                                z3 = z;
                                                            }
                                                        } catch (SQLiteFullException e3) {
                                                            e = e3;
                                                            cursor3 = cursorRawQuery;
                                                            j().h.a(e, "Error writing entry; local database full");
                                                            this.f = true;
                                                            if (cursor3 != null) {
                                                                cursor3.close();
                                                            }
                                                            if (sQLiteDatabaseE2 != null) {
                                                                sQLiteDatabaseE2.close();
                                                            }
                                                            i2++;
                                                            z3 = z;
                                                        } catch (SQLiteException e4) {
                                                            e = e4;
                                                            z2 = true;
                                                            sQLiteDatabase = sQLiteDatabaseE2;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            j().h.a(e, "Error writing entry to local database");
                                                            this.f = z2;
                                                            if (cursorRawQuery != null) {
                                                                cursorRawQuery.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i2++;
                                                            z3 = z;
                                                        }
                                                    } else {
                                                        z = z3 ? 1 : 0;
                                                        z2 = true;
                                                    }
                                                } catch (SQLiteFullException e5) {
                                                    e = e5;
                                                    z = z3 ? 1 : 0;
                                                }
                                            } else {
                                                z = z3 ? 1 : 0;
                                                z2 = true;
                                            }
                                            sQLiteDatabaseE2.insertOrThrow("messages", null, contentValues);
                                            sQLiteDatabaseE2.setTransactionSuccessful();
                                            sQLiteDatabaseE2.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseE2.close();
                                            return z2;
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseE2 != null) {
                                                sQLiteDatabaseE2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e6) {
                                        e = e6;
                                        z = z3 ? 1 : 0;
                                        cursor3 = cursorRawQuery;
                                        j().h.a(e, "Error writing entry; local database full");
                                        this.f = true;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        if (sQLiteDatabaseE2 != null) {
                                            sQLiteDatabaseE2.close();
                                        }
                                        i2++;
                                        z3 = z;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    z = z3 ? 1 : 0;
                                    cursor2 = cursorRawQuery;
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseE2 != null) {
                                        sQLiteDatabaseE2.close();
                                    }
                                    i2++;
                                    z3 = z;
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    sQLiteDatabase = sQLiteDatabaseE2;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    j().h.a(e, "Error writing entry to local database");
                                    this.f = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i2++;
                                    z3 = z;
                                }
                            } catch (SQLiteDatabaseLockedException unused3) {
                                z = z3 ? 1 : 0;
                            }
                        } catch (SQLiteFullException e8) {
                            e = e8;
                            z = z3 ? 1 : 0;
                        } catch (SQLiteException e9) {
                            e = e9;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseE2 != null) {
                            sQLiteDatabaseE2.close();
                        }
                        throw th;
                    }
                    try {
                        try {
                            this.f = true;
                            if (sQLiteDatabaseE2 != null) {
                                sQLiteDatabaseE2.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteFullException e10) {
                        e = e10;
                        z = z3 ? 1 : 0;
                        j().h.a(e, "Error writing entry; local database full");
                        this.f = true;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        if (sQLiteDatabaseE2 != null) {
                            sQLiteDatabaseE2.close();
                        }
                        i2++;
                        z3 = z;
                    } catch (SQLiteException e11) {
                        e = e11;
                        z = z3 ? 1 : 0;
                        cursorRawQuery = null;
                        z2 = true;
                        sQLiteDatabase = sQLiteDatabaseE2;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteDatabaseE2 = sQLiteDatabase;
                                cursor = cursorRawQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseE2 != null) {
                                    sQLiteDatabaseE2.close();
                                }
                                throw th;
                            }
                        }
                        j().h.a(e, "Error writing entry to local database");
                        this.f = z2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i2++;
                        z3 = z;
                    }
                    z = z3 ? 1 : 0;
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseE2 = null;
                } catch (SQLiteFullException e12) {
                    e = e12;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseE2 = null;
                } catch (SQLiteException e13) {
                    e = e13;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseE2 = null;
                }
                SystemClock.sleep(i3);
                i3 += 20;
                if (cursor2 != null) {
                    cursor2.close();
                }
                if (sQLiteDatabaseE2 != null) {
                    sQLiteDatabaseE2.close();
                }
                i2++;
                z3 = z;
            }
            boolean z4 = z3 ? 1 : 0;
            j().p.b("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }

    public final boolean d2() {
        S1();
        if (!this.f && ((ln60) this.c).b.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseE2 = e2();
                            if (sQLiteDatabaseE2 != null) {
                                sQLiteDatabaseE2.beginTransaction();
                                sQLiteDatabaseE2.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseE2.setTransactionSuccessful();
                                sQLiteDatabaseE2.endTransaction();
                                sQLiteDatabaseE2.close();
                                return true;
                            }
                            this.f = true;
                            if (sQLiteDatabaseE2 != null) {
                                sQLiteDatabaseE2.close();
                            }
                        } catch (SQLiteException e) {
                            if (0 != 0) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                            j().h.a(e, "Error deleting app launch break from local database");
                            this.f = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i);
                        i += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteFullException e2) {
                    j().h.a(e2, "Error deleting app launch break from local database");
                    this.f = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            j().k.b("Error deleting app launch break from local database in reasonable time");
            return false;
        }
        return false;
    }

    public final SQLiteDatabase e2() {
        if (this.f) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.e.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f = true;
        return null;
    }

    public final void k0() {
        int iDelete;
        S1();
        try {
            SQLiteDatabase sQLiteDatabaseE2 = e2();
            if (sQLiteDatabaseE2 == null || (iDelete = sQLiteDatabaseE2.delete("messages", null, null)) <= 0) {
                return;
            }
            j().p.a(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e) {
            j().h.a(e, "Error resetting local analytics data. error");
        }
    }
}
