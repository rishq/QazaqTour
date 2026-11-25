package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class r3l {
    public final int a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public r3l(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(q0e q0eVar) {
        q0eVar.getClass();
        throw new v6n("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public void b(ofu ofuVar) {
        ofuVar.getClass();
        if (!(ofuVar instanceof isx)) {
            throw new v6n("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        a(((isx) ofuVar).a());
    }
}
