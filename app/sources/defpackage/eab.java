package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eab {
    public static final eab ExploreListView;
    public static final eab ExploreMapView;
    public static final eab Unknown;
    public static final /* synthetic */ eab[] b;
    public static final /* synthetic */ yra c;

    static {
        eab eabVar = new eab("ExploreListView", 0);
        ExploreListView = eabVar;
        eab eabVar2 = new eab("ExploreMapView", 1);
        ExploreMapView = eabVar2;
        eab eabVar3 = new eab("Unknown", 2);
        Unknown = eabVar3;
        eab[] eabVarArr = {eabVar, eabVar2, eabVar3};
        b = eabVarArr;
        c = new yra(eabVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eab valueOf(String str) {
        return (eab) Enum.valueOf(eab.class, str);
    }

    public static eab[] values() {
        return (eab[]) b.clone();
    }
}
