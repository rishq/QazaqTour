package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bb30 {
    public static final bb30 EVENT;
    public static final bb30 FLUSH;
    public static final /* synthetic */ bb30[] b;
    public static final /* synthetic */ yra c;

    static {
        bb30 bb30Var = new bb30("EVENT", 0);
        EVENT = bb30Var;
        bb30 bb30Var2 = new bb30("FLUSH", 1);
        FLUSH = bb30Var2;
        bb30[] bb30VarArr = {bb30Var, bb30Var2};
        b = bb30VarArr;
        c = new yra(bb30VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bb30 valueOf(String str) {
        return (bb30) Enum.valueOf(bb30.class, str);
    }

    public static bb30[] values() {
        return (bb30[]) b.clone();
    }
}
