package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uw6 {
    public static final uw6 OVAL;
    public static final uw6 RECTANGLE;
    public static final /* synthetic */ uw6[] b;

    static {
        uw6 uw6Var = new uw6("RECTANGLE", 0);
        RECTANGLE = uw6Var;
        uw6 uw6Var2 = new uw6("OVAL", 1);
        OVAL = uw6Var2;
        b = new uw6[]{uw6Var, uw6Var2};
    }

    public static uw6 valueOf(String str) {
        return (uw6) Enum.valueOf(uw6.class, str);
    }

    public static uw6[] values() {
        return (uw6[]) b.clone();
    }
}
