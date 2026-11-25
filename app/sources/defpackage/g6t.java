package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g6t {
    public static final g6t MARGIN;
    public static final g6t PADDING;
    public static final /* synthetic */ g6t[] b;
    public static final /* synthetic */ yra c;

    static {
        g6t g6tVar = new g6t("MARGIN", 0);
        MARGIN = g6tVar;
        g6t g6tVar2 = new g6t("PADDING", 1);
        PADDING = g6tVar2;
        g6t[] g6tVarArr = {g6tVar, g6tVar2};
        b = g6tVarArr;
        c = new yra(g6tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static g6t valueOf(String str) {
        return (g6t) Enum.valueOf(g6t.class, str);
    }

    public static g6t[] values() {
        return (g6t[]) b.clone();
    }
}
