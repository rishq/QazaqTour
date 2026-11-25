package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lhc {
    public static final lhc BeginPreview;
    public static final lhc EndPreviewShowUpsell;
    public static final /* synthetic */ lhc[] b;
    public static final /* synthetic */ yra c;

    static {
        lhc lhcVar = new lhc("BeginPreview", 0);
        BeginPreview = lhcVar;
        lhc lhcVar2 = new lhc("EndPreviewShowUpsell", 1);
        EndPreviewShowUpsell = lhcVar2;
        lhc[] lhcVarArr = {lhcVar, lhcVar2};
        b = lhcVarArr;
        c = new yra(lhcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lhc valueOf(String str) {
        return (lhc) Enum.valueOf(lhc.class, str);
    }

    public static lhc[] values() {
        return (lhc[]) b.clone();
    }
}
