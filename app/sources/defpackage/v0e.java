package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v0e extends SQLiteOpenHelper {
    public static final /* synthetic */ int i = 0;
    public final Context b;
    public final rz1 c;
    public final jsx d;
    public final boolean e;
    public boolean f;
    public final war g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0e(Context context, String str, final rz1 rz1Var, final jsx jsxVar, boolean z) {
        super(context, str, null, jsxVar.a, new DatabaseErrorHandler() { // from class: r0e
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i2 = v0e.i;
                sQLiteDatabase.getClass();
                q0e q0eVarH = o41.H(rz1Var, sQLiteDatabase);
                jsxVar.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + q0eVarH + ".path");
                SQLiteDatabase sQLiteDatabase2 = q0eVarH.b;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        jsx.a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                jsx.a((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                jsx.a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    q0eVarH.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        context.getClass();
        jsxVar.getClass();
        this.b = context;
        this.c = rz1Var;
        this.d = jsxVar;
        this.e = z;
        this.g = new war(context.getCacheDir(), str == null ? rr4.f() : str, false);
    }

    public final q0e a(boolean z) {
        war warVar = this.g;
        try {
            warVar.a((this.h || getDatabaseName() == null) ? false : true);
            this.f = false;
            SQLiteDatabase sQLiteDatabaseB = b(z);
            if (!this.f) {
                return o41.H(this.c, sQLiteDatabaseB);
            }
            close();
            return a(z);
        } finally {
            warVar.b();
        }
    }

    public final SQLiteDatabase b(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.h;
        Context context = this.b;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                th = th;
                if (th instanceof s0e) {
                    s0e s0eVar = (s0e) th;
                    int i2 = u0e.a[s0eVar.b.ordinal()];
                    th = s0eVar.c;
                    if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                        throw th;
                    }
                    if (i2 != 5) {
                        k530.a();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.e) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (s0e e) {
                    throw e.c;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        war warVar = this.g;
        try {
            warVar.a(warVar.a);
            super.close();
            this.c.b = null;
            this.h = false;
        } finally {
            warVar.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.f;
        jsx jsxVar = this.d;
        if (!z && jsxVar.a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            jsxVar.b(o41.H(this.c, sQLiteDatabase));
        } catch (Throwable th) {
            throw new s0e(t0e.ON_CONFIGURE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.d.c(o41.H(this.c, sQLiteDatabase));
        } catch (Throwable th) {
            throw new s0e(t0e.ON_CREATE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        this.f = true;
        try {
            this.d.d(o41.H(this.c, sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new s0e(t0e.ON_DOWNGRADE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.f) {
            try {
                this.d.e(o41.H(this.c, sQLiteDatabase));
            } catch (Throwable th) {
                throw new s0e(t0e.ON_OPEN, th);
            }
        }
        this.h = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.getClass();
        this.f = true;
        try {
            this.d.f(o41.H(this.c, sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new s0e(t0e.ON_UPGRADE, th);
        }
    }
}
