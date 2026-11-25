package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lq3 {
    public static final lq3 Horizontal;
    public static final lq3 Vertical;
    public static final /* synthetic */ lq3[] b;
    public static final /* synthetic */ yra c;

    static {
        lq3 lq3Var = new lq3("Horizontal", 0);
        Horizontal = lq3Var;
        lq3 lq3Var2 = new lq3("Vertical", 1);
        Vertical = lq3Var2;
        lq3[] lq3VarArr = {lq3Var, lq3Var2};
        b = lq3VarArr;
        c = new yra(lq3VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lq3 valueOf(String str) {
        return (lq3) Enum.valueOf(lq3.class, str);
    }

    public static lq3[] values() {
        return (lq3[]) b.clone();
    }
}
