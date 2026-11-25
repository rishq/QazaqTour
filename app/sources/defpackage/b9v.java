package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b9v {
    public static final b9v HeatmapInfo;
    public static final /* synthetic */ b9v[] b;
    public static final /* synthetic */ yra c;

    static {
        b9v b9vVar = new b9v("HeatmapInfo", 0);
        HeatmapInfo = b9vVar;
        b9v[] b9vVarArr = {b9vVar};
        b = b9vVarArr;
        c = new yra(b9vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b9v valueOf(String str) {
        return (b9v) Enum.valueOf(b9v.class, str);
    }

    public static b9v[] values() {
        return (b9v[]) b.clone();
    }
}
