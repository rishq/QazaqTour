package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q0e implements Closeable {
    public static final String[] c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] d = new String[0];
    public static final xvh e;
    public static final xvh f;
    public final SQLiteDatabase b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        e = myh.a(f2iVar, new bk((byte) 16));
        f = myh.a(f2iVar, new bk((byte) 17));
    }

    public q0e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        this.b = sQLiteDatabase;
    }

    public final boolean X0() {
        return this.b.inTransaction();
    }

    public final void a() {
        this.b.beginTransaction();
    }

    public final void b() {
        this.b.beginTransactionNonExclusive();
    }

    public final y0e c(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.b.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new y0e(sQLiteStatementCompileStatement);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    public final int e(String str, String str2, Object[] objArr) {
        StringBuilder sbV = d6e.v("DELETE FROM ", str);
        if (str2 != null && str2.length() != 0) {
            sbV.append(" WHERE ");
            sbV.append(str2);
        }
        y0e y0eVarC = c(sbV.toString());
        uq50.l(y0eVarC, objArr);
        return y0eVarC.c.executeUpdateDelete();
    }

    public final void f() {
        this.b.endTransaction();
    }

    public final void g(String str) {
        str.getClass();
        this.b.execSQL(str);
    }

    public final void h(String str, Object[] objArr) {
        this.b.execSQL(str, objArr);
    }

    public final String i() {
        return this.b.getPath();
    }

    public final boolean isOpen() {
        return this.b.isOpen();
    }

    public final int j() {
        return this.b.getVersion();
    }

    public final boolean m() {
        return this.b.isWriteAheadLoggingEnabled();
    }

    public final Cursor o(nsx nsxVar) {
        final t71 t71Var = new t71(nsxVar, (byte) 1);
        Cursor cursorRawQueryWithFactory = this.b.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: p0e
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) t71Var.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, nsxVar.m(), d, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final Cursor q(String str) {
        return o(new fzq((Object) str, (byte) 20));
    }

    public final Cursor r(String str, Object[] objArr) {
        objArr.getClass();
        return o(new fzq(str, objArr, (byte) 20));
    }

    public final void w() {
        this.b.setTransactionSuccessful();
    }

    public final int y(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        int i2 = 0;
        if (contentValues.size() == 0) {
            k530.l("Empty values");
            return 0;
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(c[i]);
        sb.append(str);
        sb.append(" SET ");
        for (String str3 : contentValues.keySet()) {
            sb.append(i2 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i2] = contentValues.get(str3);
            sb.append("=?");
            i2++;
        }
        for (int i3 = size; i3 < length; i3++) {
            objArr2[i3] = objArr[i3 - size];
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        y0e y0eVarC = c(sb.toString());
        uq50.l(y0eVarC, objArr2);
        return y0eVarC.c.executeUpdateDelete();
    }
}
