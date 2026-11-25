package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class plg {
    public static final plg AfterAnalytics;
    public static final plg AfterAnalyticsUtil;
    public static final plg AfterDagger;
    public static final plg Init;
    public static final /* synthetic */ plg[] b;
    public static final /* synthetic */ yra c;

    static {
        plg plgVar = new plg("Init", 0);
        Init = plgVar;
        plg plgVar2 = new plg("AfterDagger", 1);
        AfterDagger = plgVar2;
        plg plgVar3 = new plg("AfterAnalyticsUtil", 2);
        AfterAnalyticsUtil = plgVar3;
        plg plgVar4 = new plg("AfterAnalytics", 3);
        AfterAnalytics = plgVar4;
        plg[] plgVarArr = {plgVar, plgVar2, plgVar3, plgVar4};
        b = plgVarArr;
        c = new yra(plgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static plg valueOf(String str) {
        return (plg) Enum.valueOf(plg.class, str);
    }

    public static plg[] values() {
        return (plg[]) b.clone();
    }
}
