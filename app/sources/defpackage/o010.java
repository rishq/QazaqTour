package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o010 {
    public static final o010 METERS;
    public static final o010 MILES;
    public static final /* synthetic */ o010[] b;
    public static final /* synthetic */ yra c;

    static {
        o010 o010Var = new o010("MILES", 0);
        MILES = o010Var;
        o010 o010Var2 = new o010("METERS", 1);
        METERS = o010Var2;
        o010[] o010VarArr = {o010Var, o010Var2};
        b = o010VarArr;
        c = new yra(o010VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o010 valueOf(String str) {
        return (o010) Enum.valueOf(o010.class, str);
    }

    public static o010[] values() {
        return (o010[]) b.clone();
    }

    public final String resolve() {
        int i = n010.a[ordinal()];
        if (i == 1) {
            return "miles";
        }
        if (i == 2) {
            return "meters";
        }
        k530.a();
        return null;
    }
}
