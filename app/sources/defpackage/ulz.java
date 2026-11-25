package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ulz {
    public static final ulz OnBackPressed;
    public static final ulz OnUpPressed;
    public static final /* synthetic */ ulz[] b;
    public static final /* synthetic */ yra c;

    static {
        ulz ulzVar = new ulz("OnBackPressed", 0);
        OnBackPressed = ulzVar;
        ulz ulzVar2 = new ulz("OnUpPressed", 1);
        OnUpPressed = ulzVar2;
        ulz[] ulzVarArr = {ulzVar, ulzVar2};
        b = ulzVarArr;
        c = new yra(ulzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ulz valueOf(String str) {
        return (ulz) Enum.valueOf(ulz.class, str);
    }

    public static ulz[] values() {
        return (ulz[]) b.clone();
    }
}
