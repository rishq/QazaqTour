package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wsx {
    public static final wsx All;
    public static final wsx OnlyUS;
    public static final /* synthetic */ wsx[] b;
    public static final /* synthetic */ yra c;

    static {
        wsx wsxVar = new wsx("All", 0);
        All = wsxVar;
        wsx wsxVar2 = new wsx("OnlyUS", 1);
        OnlyUS = wsxVar2;
        wsx[] wsxVarArr = {wsxVar, wsxVar2};
        b = wsxVarArr;
        c = new yra(wsxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wsx valueOf(String str) {
        return (wsx) Enum.valueOf(wsx.class, str);
    }

    public static wsx[] values() {
        return (wsx[]) b.clone();
    }
}
