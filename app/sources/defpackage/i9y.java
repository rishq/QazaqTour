package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i9y {
    public static final i9y BuildCustomRoute;
    public static final i9y Dismissed;
    public static final i9y PickAnotherPoint;
    public static final /* synthetic */ i9y[] b;
    public static final /* synthetic */ yra c;

    static {
        i9y i9yVar = new i9y("PickAnotherPoint", 0);
        PickAnotherPoint = i9yVar;
        i9y i9yVar2 = new i9y("BuildCustomRoute", 1);
        BuildCustomRoute = i9yVar2;
        i9y i9yVar3 = new i9y("Dismissed", 2);
        Dismissed = i9yVar3;
        i9y[] i9yVarArr = {i9yVar, i9yVar2, i9yVar3};
        b = i9yVarArr;
        c = new yra(i9yVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static i9y valueOf(String str) {
        return (i9y) Enum.valueOf(i9y.class, str);
    }

    public static i9y[] values() {
        return (i9y[]) b.clone();
    }
}
