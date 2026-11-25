package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u6k {
    public static final u6k EndPreviewClearOverlay;
    public static final u6k EndPreviewShowUpsell;
    public static final /* synthetic */ u6k[] b;
    public static final /* synthetic */ yra c;

    static {
        u6k u6kVar = new u6k("EndPreviewShowUpsell", 0);
        EndPreviewShowUpsell = u6kVar;
        u6k u6kVar2 = new u6k("EndPreviewClearOverlay", 1);
        EndPreviewClearOverlay = u6kVar2;
        u6k[] u6kVarArr = {u6kVar, u6kVar2};
        b = u6kVarArr;
        c = new yra(u6kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static u6k valueOf(String str) {
        return (u6k) Enum.valueOf(u6k.class, str);
    }

    public static u6k[] values() {
        return (u6k[]) b.clone();
    }
}
