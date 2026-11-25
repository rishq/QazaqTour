package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tou {
    public static final tou Area;
    public static final tou LocalMap;
    public static final tou Park;
    public static final tou RemoteMap;
    public static final tou Trail;
    public static final tou UserList;
    public static final /* synthetic */ tou[] b;
    public static final /* synthetic */ yra c;

    static {
        tou touVar = new tou("Trail", 0);
        Trail = touVar;
        tou touVar2 = new tou("LocalMap", 1);
        LocalMap = touVar2;
        tou touVar3 = new tou("RemoteMap", 2);
        RemoteMap = touVar3;
        tou touVar4 = new tou(fy10.TAG, 3);
        UserList = touVar4;
        tou touVar5 = new tou("Park", 4);
        Park = touVar5;
        tou touVar6 = new tou("Area", 5);
        Area = touVar6;
        tou[] touVarArr = {touVar, touVar2, touVar3, touVar4, touVar5, touVar6};
        b = touVarArr;
        c = new yra(touVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tou valueOf(String str) {
        return (tou) Enum.valueOf(tou.class, str);
    }

    public static tou[] values() {
        return (tou[]) b.clone();
    }
}
