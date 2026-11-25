package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a910 {
    public static final a910 MANUAL;
    public static final a910 RENDER;
    public static final a910 RESUME;
    public static final /* synthetic */ a910[] b;
    public static final /* synthetic */ yra c;

    static {
        a910 a910Var = new a910("RESUME", 0);
        RESUME = a910Var;
        a910 a910Var2 = new a910("RENDER", 1);
        RENDER = a910Var2;
        a910 a910Var3 = new a910("MANUAL", 2);
        MANUAL = a910Var3;
        a910[] a910VarArr = {a910Var, a910Var2, a910Var3};
        b = a910VarArr;
        c = new yra(a910VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a910 valueOf(String str) {
        return (a910) Enum.valueOf(a910.class, str);
    }

    public static a910[] values() {
        return (a910[]) b.clone();
    }
}
