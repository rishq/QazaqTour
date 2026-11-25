package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ex6 {
    public static final ex6 CENTER;
    public static final ex6 CENTER_CROP;
    public static final ex6 CENTER_INSIDE;
    public static final ex6 FIT_CENTER;
    public static final /* synthetic */ ex6[] b;

    static {
        ex6 ex6Var = new ex6("FIT_CENTER", 0);
        FIT_CENTER = ex6Var;
        ex6 ex6Var2 = new ex6("CENTER", 1);
        CENTER = ex6Var2;
        ex6 ex6Var3 = new ex6("CENTER_CROP", 2);
        CENTER_CROP = ex6Var3;
        ex6 ex6Var4 = new ex6("CENTER_INSIDE", 3);
        CENTER_INSIDE = ex6Var4;
        b = new ex6[]{ex6Var, ex6Var2, ex6Var3, ex6Var4};
    }

    public static ex6 valueOf(String str) {
        return (ex6) Enum.valueOf(ex6.class, str);
    }

    public static ex6[] values() {
        return (ex6[]) b.clone();
    }
}
