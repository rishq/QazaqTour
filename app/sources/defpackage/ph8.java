package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ph8 {
    public static final ph8 DECODE_DATA;
    public static final ph8 INITIALIZE;
    public static final ph8 SWITCH_TO_SOURCE_SERVICE;
    public static final /* synthetic */ ph8[] b;

    static {
        ph8 ph8Var = new ph8("INITIALIZE", 0);
        INITIALIZE = ph8Var;
        ph8 ph8Var2 = new ph8("SWITCH_TO_SOURCE_SERVICE", 1);
        SWITCH_TO_SOURCE_SERVICE = ph8Var2;
        ph8 ph8Var3 = new ph8("DECODE_DATA", 2);
        DECODE_DATA = ph8Var3;
        b = new ph8[]{ph8Var, ph8Var2, ph8Var3};
    }

    public static ph8 valueOf(String str) {
        return (ph8) Enum.valueOf(ph8.class, str);
    }

    public static ph8[] values() {
        return (ph8[]) b.clone();
    }
}
