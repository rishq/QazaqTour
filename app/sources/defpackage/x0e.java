package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class x0e implements msx {
    public final SQLiteProgram b;

    public x0e(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.b = sQLiteProgram;
    }

    @Override // defpackage.msx
    public final void G0(int i, byte[] bArr) {
        this.b.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.msx
    public final void p(int i, long j) {
        this.b.bindLong(i, j);
    }

    @Override // defpackage.msx
    public final void r0(int i, String str) {
        str.getClass();
        this.b.bindString(i, str);
    }

    @Override // defpackage.msx
    public final void s(double d, int i) {
        this.b.bindDouble(i, d);
    }

    @Override // defpackage.msx
    public final void t(int i) {
        this.b.bindNull(i);
    }

    @Override // defpackage.msx
    public final void v() {
        this.b.clearBindings();
    }
}
