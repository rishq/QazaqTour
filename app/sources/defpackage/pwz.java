package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pwz {
    public static final pwz MultiDayRouteDownloadConfirmation;
    public static final /* synthetic */ pwz[] b;
    public static final /* synthetic */ yra c;

    static {
        pwz pwzVar = new pwz("MultiDayRouteDownloadConfirmation", 0);
        MultiDayRouteDownloadConfirmation = pwzVar;
        pwz[] pwzVarArr = {pwzVar};
        b = pwzVarArr;
        c = new yra(pwzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pwz valueOf(String str) {
        return (pwz) Enum.valueOf(pwz.class, str);
    }

    public static pwz[] values() {
        return (pwz[]) b.clone();
    }
}
