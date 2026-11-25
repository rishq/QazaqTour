package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gqm implements lzq {
    public static final gqm CueMarkersEnabled;
    public static final gqm CurrentSegmentHighlightEnabled;
    public static final gqm NavigatorPoiDebugToolsEnabled;
    public static final gqm RawGpsPolylineEnabled;
    public static final gqm TrailSessionOverlayVisible;
    public static final /* synthetic */ gqm[] b;
    public static final /* synthetic */ yra c;

    static {
        gqm gqmVar = new gqm("NavigatorPoiDebugToolsEnabled", 0);
        NavigatorPoiDebugToolsEnabled = gqmVar;
        gqm gqmVar2 = new gqm("CueMarkersEnabled", 1);
        CueMarkersEnabled = gqmVar2;
        gqm gqmVar3 = new gqm("CurrentSegmentHighlightEnabled", 2);
        CurrentSegmentHighlightEnabled = gqmVar3;
        gqm gqmVar4 = new gqm("RawGpsPolylineEnabled", 3);
        RawGpsPolylineEnabled = gqmVar4;
        gqm gqmVar5 = new gqm("TrailSessionOverlayVisible", 4);
        TrailSessionOverlayVisible = gqmVar5;
        gqm[] gqmVarArr = {gqmVar, gqmVar2, gqmVar3, gqmVar4, gqmVar5};
        b = gqmVarArr;
        c = new yra(gqmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gqm valueOf(String str) {
        return (gqm) Enum.valueOf(gqm.class, str);
    }

    public static gqm[] values() {
        return (gqm[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
