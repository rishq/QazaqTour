package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y0e extends x0e implements msx {
    public final SQLiteStatement c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        sQLiteStatement.getClass();
        this.c = sQLiteStatement;
    }

    public final void a() {
        this.c.execute();
    }

    public final long b() {
        return this.c.executeInsert();
    }

    public final int c() {
        return this.c.executeUpdateDelete();
    }
}
