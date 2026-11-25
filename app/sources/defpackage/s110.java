package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s110 {
    public static final s110 None;
    public static final s110 Route;
    public static final s110 Segment;
    public static final /* synthetic */ s110[] b;
    public static final /* synthetic */ yra c;

    static {
        s110 s110Var = new s110("None", 0);
        None = s110Var;
        s110 s110Var2 = new s110("Route", 1);
        Route = s110Var2;
        s110 s110Var3 = new s110("Segment", 2);
        Segment = s110Var3;
        s110[] s110VarArr = {s110Var, s110Var2, s110Var3};
        b = s110VarArr;
        c = new yra(s110VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s110 valueOf(String str) {
        return (s110) Enum.valueOf(s110.class, str);
    }

    public static s110[] values() {
        return (s110[]) b.clone();
    }
}
