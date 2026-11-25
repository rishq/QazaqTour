package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gyv {
    public static final gyv Challenge;
    public static final gyv Link;
    public static final gyv ParkStamp;
    public static final gyv PhotoStats;
    public static final gyv Recap;
    public static final gyv TransparentCard;
    public static final gyv TransparentPolylineCard;
    public static final /* synthetic */ gyv[] b;
    public static final /* synthetic */ yra c;

    static {
        gyv gyvVar = new gyv("ParkStamp", 0);
        ParkStamp = gyvVar;
        gyv gyvVar2 = new gyv("Challenge", 1);
        Challenge = gyvVar2;
        gyv gyvVar3 = new gyv("Link", 2);
        Link = gyvVar3;
        gyv gyvVar4 = new gyv("PhotoStats", 3);
        PhotoStats = gyvVar4;
        gyv gyvVar5 = new gyv("TransparentCard", 4);
        TransparentCard = gyvVar5;
        gyv gyvVar6 = new gyv("TransparentPolylineCard", 5);
        TransparentPolylineCard = gyvVar6;
        gyv gyvVar7 = new gyv("Recap", 6);
        Recap = gyvVar7;
        gyv[] gyvVarArr = {gyvVar, gyvVar2, gyvVar3, gyvVar4, gyvVar5, gyvVar6, gyvVar7};
        b = gyvVarArr;
        c = new yra(gyvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gyv valueOf(String str) {
        return (gyv) Enum.valueOf(gyv.class, str);
    }

    public static gyv[] values() {
        return (gyv[]) b.clone();
    }
}
