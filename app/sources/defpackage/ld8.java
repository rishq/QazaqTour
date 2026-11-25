package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import ch.qos.logback.core.joran.action.Action;
import com.amplitude.android.migration.CursorWindowAllocationException;
import java.io.File;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ld8 extends SQLiteOpenHelper {
    public final zgj b;
    public final File c;
    public boolean d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld8(Context context, String str, zgj zgjVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
        context.getClass();
        zgjVar.getClass();
        this.b = zgjVar;
        File databasePath = context.getDatabasePath(str);
        databasePath.getClass();
        this.c = databasePath;
        this.d = true;
        this.e = 4;
    }

    public static void b(RuntimeException runtimeException) {
        String message = runtimeException.getMessage();
        if (message == null || message.length() == 0) {
            throw runtimeException;
        }
        if (!c.t(message, "Cursor window allocation of", false) && !c.t(message, "Could not allocate CursorWindow", false)) {
            throw runtimeException;
        }
        throw new CursorWindowAllocationException(message);
    }

    public final void a() {
        try {
            close();
        } catch (Exception e) {
            jgj jgjVar = jgj.b;
            jgj.b.error("close failed: " + e.getMessage());
        }
    }

    public final synchronized Long c(String str) {
        return (Long) e("long_store", str);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0092 A[PHI: r14
  0x0092: PHI (r14v7 android.database.Cursor) = (r14v5 android.database.Cursor), (r14v6 android.database.Cursor), (r14v8 android.database.Cursor) binds: [B:54:0x00b9, B:49:0x0090, B:56:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    public final Object e(String str, String str2) throws Throwable {
        Throwable th;
        RuntimeException runtimeException;
        IllegalStateException illegalStateException;
        Cursor cursorQuery;
        String str3;
        StackOverflowError stackOverflowError;
        SQLiteException sQLiteException;
        ?? r3 = 0;
        Object string = null;
        try {
            if (this.c.exists()) {
                try {
                    try {
                        SQLiteDatabase readableDatabase = getReadableDatabase();
                        if (!this.d) {
                            close();
                            return null;
                        }
                        readableDatabase.getClass();
                        str3 = str;
                        try {
                            cursorQuery = readableDatabase.query(str3, new String[]{Action.KEY_ATTRIBUTE, "value"}, "key = ?", new String[]{str2}, null, null, null, null);
                            try {
                                cursorQuery.getClass();
                                if (cursorQuery.moveToFirst()) {
                                    string = str3.equals("store") ? cursorQuery.getString(1) : Long.valueOf(cursorQuery.getLong(1));
                                }
                                cursorQuery.close();
                                close();
                                return string;
                            } catch (SQLiteException e) {
                                sQLiteException = e;
                            } catch (IllegalStateException e2) {
                                illegalStateException = e2;
                                f(illegalStateException);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                close();
                                return null;
                            } catch (RuntimeException e3) {
                                runtimeException = e3;
                                b(runtimeException);
                                throw null;
                            } catch (StackOverflowError e4) {
                                stackOverflowError = e4;
                                jgj.b.error("getValue from " + str3 + " failed: " + stackOverflowError.getMessage());
                                a();
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                close();
                                return null;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                            sQLiteException = e;
                            cursorQuery = null;
                        } catch (StackOverflowError e6) {
                            e = e6;
                            stackOverflowError = e;
                            cursorQuery = null;
                            jgj.b.error("getValue from " + str3 + " failed: " + stackOverflowError.getMessage());
                            a();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            close();
                            return null;
                        }
                    } catch (SQLiteException e7) {
                        e = e7;
                        str3 = str;
                    } catch (StackOverflowError e8) {
                        e = e8;
                        str3 = str;
                    }
                } catch (IllegalStateException e9) {
                    illegalStateException = e9;
                    cursorQuery = null;
                } catch (RuntimeException e10) {
                    runtimeException = e10;
                } catch (Throwable th2) {
                    th = th2;
                    if (r3 != 0) {
                        r3.close();
                    }
                    close();
                    throw th;
                }
                sQLiteException = e;
                cursorQuery = null;
                jgj.b.error("getValue from " + str3 + " failed: " + sQLiteException.getMessage());
                a();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            r3 = str;
        }
    }

    public final void f(IllegalStateException illegalStateException) {
        String message = illegalStateException.getMessage();
        if (message == null || message.length() == 0 || !StringsKt.L(message, "Couldn't read", false) || !StringsKt.L(message, "CursorWindow", false)) {
            throw illegalStateException;
        }
        a();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a7 A[PHI: r4
  0x00a7: PHI (r4v6 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v5 android.database.Cursor), (r4v7 android.database.Cursor) binds: [B:60:0x00d1, B:55:0x00a5, B:62:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9  */
    public final AbstractList g(String str) throws Throwable {
        RuntimeException runtimeException;
        Cursor cursor;
        String str2;
        Throwable th;
        if (!this.c.exists()) {
            return new ArrayList();
        }
        LinkedList linkedList = new LinkedList();
        Cursor cursor2 = null;
        try {
            try {
                try {
                    SQLiteDatabase readableDatabase = getReadableDatabase();
                    if (!this.d) {
                        ArrayList arrayList = new ArrayList();
                        close();
                        return arrayList;
                    }
                    readableDatabase.getClass();
                    str2 = str;
                    try {
                        Cursor cursorQuery = readableDatabase.query(str2, new String[]{"id", "event"}, null, null, null, null, "id ASC", null);
                        while (true) {
                            try {
                                cursorQuery.getClass();
                                if (!cursorQuery.moveToNext()) {
                                    cursorQuery.close();
                                    close();
                                    return linkedList;
                                }
                                long j = cursorQuery.getLong(0);
                                String string = cursorQuery.getString(1);
                                if (string != null && string.length() != 0) {
                                    JSONObject jSONObject = new JSONObject(string);
                                    jSONObject.put("$rowId", j);
                                    linkedList.add(jSONObject);
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                cursor2 = cursorQuery;
                                jgj.b.error("read events from " + str2 + " failed: " + e.getMessage());
                                a();
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                close();
                                return linkedList;
                            } catch (IllegalStateException e2) {
                                e = e2;
                                cursor2 = cursorQuery;
                                f(e);
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                close();
                                return linkedList;
                            } catch (RuntimeException e3) {
                                cursor = cursorQuery;
                                runtimeException = e3;
                                try {
                                    b(runtimeException);
                                    throw null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    close();
                                    throw th;
                                }
                            } catch (StackOverflowError e4) {
                                e = e4;
                                cursor2 = cursorQuery;
                                jgj.b.error("read events from " + str2 + " failed: " + e.getMessage());
                                a();
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                close();
                                return linkedList;
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursorQuery;
                                th = th;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                close();
                                throw th;
                            }
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                    } catch (StackOverflowError e6) {
                        e = e6;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (SQLiteException e7) {
                e = e7;
                str2 = str;
            } catch (StackOverflowError e8) {
                e = e8;
                str2 = str;
            }
        } catch (IllegalStateException e9) {
            e = e9;
        } catch (RuntimeException e10) {
            runtimeException = e10;
            cursor = null;
        }
    }

    public final synchronized List h() {
        if (this.e < 4) {
            return y9a.b;
        }
        return g("identify_interceptor");
    }

    public final void i(long j, String str) {
        try {
            getWritableDatabase().delete(str, "id = ?", new String[]{String.valueOf(j)});
        } catch (StackOverflowError e) {
            jgj.b.error("remove events from " + str + " failed: " + e.getMessage());
            a();
        } catch (SQLiteException e2) {
            jgj.b.error("remove events from " + str + " failed: " + e2.getMessage());
            a();
        } finally {
            close();
        }
    }

    public final synchronized void j(String str) {
        m(str);
    }

    public final void m(String str) {
        try {
            getWritableDatabase().delete("long_store", "key = ?", new String[]{str});
        } catch (SQLiteException e) {
            jgj.b.error("remove value from long_store failed: " + e.getMessage());
            a();
        } catch (StackOverflowError e2) {
            jgj.b.error("remove value from long_store failed: " + e2.getMessage());
            a();
        } finally {
            close();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        this.d = false;
        this.b.error("Attempt to re-create existing legacy database file " + this.c.getAbsolutePath());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.e = i;
    }
}
