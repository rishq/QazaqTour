package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d34 {
    public static final d34 NONE;
    public static final d34 ORBIT;
    public static final d34 PAN;
    public static final d34 ZOOM;
    public static final /* synthetic */ d34[] b;
    public static final /* synthetic */ yra c;

    static {
        d34 d34Var = new d34("NONE", 0);
        NONE = d34Var;
        d34 d34Var2 = new d34("ORBIT", 1);
        ORBIT = d34Var2;
        d34 d34Var3 = new d34("PAN", 2);
        PAN = d34Var3;
        d34 d34Var4 = new d34("ZOOM", 3);
        ZOOM = d34Var4;
        d34[] d34VarArr = {d34Var, d34Var2, d34Var3, d34Var4};
        b = d34VarArr;
        c = new yra(d34VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static d34 valueOf(String str) {
        return (d34) Enum.valueOf(d34.class, str);
    }

    public static d34[] values() {
        return (d34[]) b.clone();
    }
}
