package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e5y {
    public static final e5y DisplayTabs;
    public static final e5y Indicator;
    public static final e5y NaturalTabs;
    public static final e5y Separator;
    public static final /* synthetic */ e5y[] b;
    public static final /* synthetic */ yra c;

    static {
        e5y e5yVar = new e5y("NaturalTabs", 0);
        NaturalTabs = e5yVar;
        e5y e5yVar2 = new e5y("DisplayTabs", 1);
        DisplayTabs = e5yVar2;
        e5y e5yVar3 = new e5y("Indicator", 2);
        Indicator = e5yVar3;
        e5y e5yVar4 = new e5y("Separator", 3);
        Separator = e5yVar4;
        e5y[] e5yVarArr = {e5yVar, e5yVar2, e5yVar3, e5yVar4};
        b = e5yVarArr;
        c = new yra(e5yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e5y valueOf(String str) {
        return (e5y) Enum.valueOf(e5y.class, str);
    }

    public static e5y[] values() {
        return (e5y[]) b.clone();
    }
}
