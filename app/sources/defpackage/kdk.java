package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kdk implements lzq {
    public static final kdk MapServerBoundingBoxEnabled;
    public static final kdk MapZoomLevelEnabled;
    public static final /* synthetic */ kdk[] b;
    public static final /* synthetic */ yra c;

    static {
        kdk kdkVar = new kdk("MapServerBoundingBoxEnabled", 0);
        MapServerBoundingBoxEnabled = kdkVar;
        kdk kdkVar2 = new kdk("MapZoomLevelEnabled", 1);
        MapZoomLevelEnabled = kdkVar2;
        kdk[] kdkVarArr = {kdkVar, kdkVar2};
        b = kdkVarArr;
        c = new yra(kdkVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kdk valueOf(String str) {
        return (kdk) Enum.valueOf(kdk.class, str);
    }

    public static kdk[] values() {
        return (kdk[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
