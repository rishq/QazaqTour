package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xw6 {
    public static final xw6 OFF;
    public static final xw6 ON;
    public static final xw6 ON_TOUCH;
    public static final /* synthetic */ xw6[] b;

    static {
        xw6 xw6Var = new xw6("OFF", 0);
        OFF = xw6Var;
        xw6 xw6Var2 = new xw6("ON_TOUCH", 1);
        ON_TOUCH = xw6Var2;
        xw6 xw6Var3 = new xw6("ON", 2);
        ON = xw6Var3;
        b = new xw6[]{xw6Var, xw6Var2, xw6Var3};
    }

    public static xw6 valueOf(String str) {
        return (xw6) Enum.valueOf(xw6.class, str);
    }

    public static xw6[] values() {
        return (xw6[]) b.clone();
    }
}
