package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yy2 {
    public static final yy2 EXPONENTIAL;
    public static final yy2 LINEAR;
    public static final /* synthetic */ yy2[] b;

    static {
        yy2 yy2Var = new yy2("EXPONENTIAL", 0);
        EXPONENTIAL = yy2Var;
        yy2 yy2Var2 = new yy2("LINEAR", 1);
        LINEAR = yy2Var2;
        b = new yy2[]{yy2Var, yy2Var2};
    }

    public static yy2 valueOf(String str) {
        return (yy2) Enum.valueOf(yy2.class, str);
    }

    public static yy2[] values() {
        return (yy2[]) b.clone();
    }
}
