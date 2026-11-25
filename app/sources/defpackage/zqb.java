package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zqb {
    public static final zqb BoundingBox;
    public static final zqb Place;
    public static final zqb PlaceGeometry;
    public static final zqb SearchConfig;
    public static final zqb SearchResults;
    public static final zqb Summary;
    public static final /* synthetic */ zqb[] b;
    public static final /* synthetic */ yra c;

    static {
        zqb zqbVar = new zqb("SearchResults", 0);
        SearchResults = zqbVar;
        zqb zqbVar2 = new zqb("BoundingBox", 1);
        BoundingBox = zqbVar2;
        zqb zqbVar3 = new zqb("Summary", 2);
        Summary = zqbVar3;
        zqb zqbVar4 = new zqb("PlaceGeometry", 3);
        PlaceGeometry = zqbVar4;
        zqb zqbVar5 = new zqb("Place", 4);
        Place = zqbVar5;
        zqb zqbVar6 = new zqb("SearchConfig", 5);
        SearchConfig = zqbVar6;
        zqb[] zqbVarArr = {zqbVar, zqbVar2, zqbVar3, zqbVar4, zqbVar5, zqbVar6};
        b = zqbVarArr;
        c = new yra(zqbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zqb valueOf(String str) {
        return (zqb) Enum.valueOf(zqb.class, str);
    }

    public static zqb[] values() {
        return (zqb[]) b.clone();
    }
}
