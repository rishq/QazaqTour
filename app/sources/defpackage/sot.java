package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sot {
    public static final sot CLEAR_FILTERS;
    public static final sot CLEAR_SEARCH;
    public static final sot RETRY;
    public static final /* synthetic */ sot[] b;
    public static final /* synthetic */ yra c;

    static {
        sot sotVar = new sot("RETRY", 0);
        RETRY = sotVar;
        sot sotVar2 = new sot("CLEAR_SEARCH", 1);
        CLEAR_SEARCH = sotVar2;
        sot sotVar3 = new sot("CLEAR_FILTERS", 2);
        CLEAR_FILTERS = sotVar3;
        sot[] sotVarArr = {sotVar, sotVar2, sotVar3};
        b = sotVarArr;
        c = new yra(sotVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sot valueOf(String str) {
        return (sot) Enum.valueOf(sot.class, str);
    }

    public static sot[] values() {
        return (sot[]) b.clone();
    }
}
