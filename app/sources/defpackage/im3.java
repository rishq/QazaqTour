package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class im3 {
    public static final im3 DROP_LATEST;
    public static final im3 DROP_OLDEST;
    public static final im3 SUSPEND;
    public static final /* synthetic */ im3[] b;
    public static final /* synthetic */ yra c;

    static {
        im3 im3Var = new im3("SUSPEND", 0);
        SUSPEND = im3Var;
        im3 im3Var2 = new im3("DROP_OLDEST", 1);
        DROP_OLDEST = im3Var2;
        im3 im3Var3 = new im3("DROP_LATEST", 2);
        DROP_LATEST = im3Var3;
        im3[] im3VarArr = {im3Var, im3Var2, im3Var3};
        b = im3VarArr;
        c = new yra(im3VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static im3 valueOf(String str) {
        return (im3) Enum.valueOf(im3.class, str);
    }

    public static im3[] values() {
        return (im3[]) b.clone();
    }
}
