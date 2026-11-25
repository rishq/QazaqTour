package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h6f {
    public static final h6f HeatmapInfo;
    public static final h6f Menu;
    public static final /* synthetic */ h6f[] b;
    public static final /* synthetic */ yra c;

    static {
        h6f h6fVar = new h6f("Menu", 0);
        Menu = h6fVar;
        h6f h6fVar2 = new h6f("HeatmapInfo", 1);
        HeatmapInfo = h6fVar2;
        h6f[] h6fVarArr = {h6fVar, h6fVar2};
        b = h6fVarArr;
        c = new yra(h6fVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h6f valueOf(String str) {
        return (h6f) Enum.valueOf(h6f.class, str);
    }

    public static h6f[] values() {
        return (h6f[]) b.clone();
    }
}
