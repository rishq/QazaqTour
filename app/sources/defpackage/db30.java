package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class db30 {
    public static final db30 ASCENDING;
    public static final db30 DESCENDING;
    public static final /* synthetic */ db30[] b;

    static {
        db30 db30Var = new db30("ASCENDING", 0);
        ASCENDING = db30Var;
        db30 db30Var2 = new db30("DESCENDING", 1);
        DESCENDING = db30Var2;
        b = new db30[]{db30Var, db30Var2};
    }

    public static db30 valueOf(String str) {
        return (db30) Enum.valueOf(db30.class, str);
    }

    public static db30[] values() {
        return (db30[]) b.clone();
    }
}
