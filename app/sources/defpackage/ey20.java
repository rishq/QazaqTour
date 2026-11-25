package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ey20 {
    public static final ey20 Reviews;
    public static final ey20 Weather;
    public static final /* synthetic */ ey20[] b;
    public static final /* synthetic */ yra c;

    static {
        ey20 ey20Var = new ey20("Reviews", 0);
        Reviews = ey20Var;
        ey20 ey20Var2 = new ey20("Weather", 1);
        Weather = ey20Var2;
        ey20[] ey20VarArr = {ey20Var, ey20Var2};
        b = ey20VarArr;
        c = new yra(ey20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ey20 valueOf(String str) {
        return (ey20) Enum.valueOf(ey20.class, str);
    }

    public static ey20[] values() {
        return (ey20[]) b.clone();
    }
}
