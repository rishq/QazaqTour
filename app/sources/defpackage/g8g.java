package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8g {
    public static final g8g Horizontal;
    public static final g8g Vertical;
    public static final /* synthetic */ g8g[] b;
    public static final /* synthetic */ yra c;

    static {
        g8g g8gVar = new g8g("Vertical", 0);
        Vertical = g8gVar;
        g8g g8gVar2 = new g8g("Horizontal", 1);
        Horizontal = g8gVar2;
        g8g[] g8gVarArr = {g8gVar, g8gVar2};
        b = g8gVarArr;
        c = new yra(g8gVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static g8g valueOf(String str) {
        return (g8g) Enum.valueOf(g8g.class, str);
    }

    public static g8g[] values() {
        return (g8g[]) b.clone();
    }
}
