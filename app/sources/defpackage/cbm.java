package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cbm {
    public static final cbm NavigatorButtons;
    public static final cbm OverlayPlaybackControls;
    public static final cbm RoutePreviewButtons;
    public static final /* synthetic */ cbm[] b;
    public static final /* synthetic */ yra c;

    static {
        cbm cbmVar = new cbm("NavigatorButtons", 0);
        NavigatorButtons = cbmVar;
        cbm cbmVar2 = new cbm("OverlayPlaybackControls", 1);
        OverlayPlaybackControls = cbmVar2;
        cbm cbmVar3 = new cbm("RoutePreviewButtons", 2);
        RoutePreviewButtons = cbmVar3;
        cbm[] cbmVarArr = {cbmVar, cbmVar2, cbmVar3};
        b = cbmVarArr;
        c = new yra(cbmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cbm valueOf(String str) {
        return (cbm) Enum.valueOf(cbm.class, str);
    }

    public static cbm[] values() {
        return (cbm[]) b.clone();
    }
}
