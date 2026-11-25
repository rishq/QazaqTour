package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g6e {
    public static final g6e DEFAULT;
    public static final g6e UNKNOWN;
    public static final g6e YUV;
    public static final /* synthetic */ g6e[] b;

    static {
        g6e g6eVar = new g6e("UNKNOWN", 0);
        UNKNOWN = g6eVar;
        g6e g6eVar2 = new g6e("DEFAULT", 1);
        DEFAULT = g6eVar2;
        g6e g6eVar3 = new g6e("YUV", 2);
        YUV = g6eVar3;
        b = new g6e[]{g6eVar, g6eVar2, g6eVar3};
    }

    public static g6e valueOf(String str) {
        return (g6e) Enum.valueOf(g6e.class, str);
    }

    public static g6e[] values() {
        return (g6e[]) b.clone();
    }
}
