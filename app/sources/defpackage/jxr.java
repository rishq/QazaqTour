package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jxr {
    public static final jxr HeatmapPhaseOne;
    public static final /* synthetic */ jxr[] b;
    public static final /* synthetic */ yra c;

    static {
        jxr jxrVar = new jxr("HeatmapPhaseOne", 0);
        HeatmapPhaseOne = jxrVar;
        jxr[] jxrVarArr = {jxrVar};
        b = jxrVarArr;
        c = new yra(jxrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jxr valueOf(String str) {
        return (jxr) Enum.valueOf(jxr.class, str);
    }

    public static jxr[] values() {
        return (jxr[]) b.clone();
    }
}
