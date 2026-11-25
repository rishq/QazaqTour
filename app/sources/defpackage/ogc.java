package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ogc implements lzq {
    public static final ogc ShortenCachedOfflineMapPreview;
    public static final /* synthetic */ ogc[] b;
    public static final /* synthetic */ yra c;

    static {
        ogc ogcVar = new ogc("ShortenCachedOfflineMapPreview", 0);
        ShortenCachedOfflineMapPreview = ogcVar;
        ogc[] ogcVarArr = {ogcVar};
        b = ogcVarArr;
        c = new yra(ogcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ogc valueOf(String str) {
        return (ogc) Enum.valueOf(ogc.class, str);
    }

    public static ogc[] values() {
        return (ogc[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
