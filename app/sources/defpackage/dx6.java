package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dx6 {
    public static final dx6 NONE;
    public static final dx6 RESIZE_EXACT;
    public static final dx6 RESIZE_FIT;
    public static final dx6 RESIZE_INSIDE;
    public static final dx6 SAMPLING;
    public static final /* synthetic */ dx6[] b;

    static {
        dx6 dx6Var = new dx6("NONE", 0);
        NONE = dx6Var;
        dx6 dx6Var2 = new dx6("SAMPLING", 1);
        SAMPLING = dx6Var2;
        dx6 dx6Var3 = new dx6("RESIZE_INSIDE", 2);
        RESIZE_INSIDE = dx6Var3;
        dx6 dx6Var4 = new dx6("RESIZE_FIT", 3);
        RESIZE_FIT = dx6Var4;
        dx6 dx6Var5 = new dx6("RESIZE_EXACT", 4);
        RESIZE_EXACT = dx6Var5;
        b = new dx6[]{dx6Var, dx6Var2, dx6Var3, dx6Var4, dx6Var5};
    }

    public static dx6 valueOf(String str) {
        return (dx6) Enum.valueOf(dx6.class, str);
    }

    public static dx6[] values() {
        return (dx6[]) b.clone();
    }
}
