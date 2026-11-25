package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wha {
    public static final vha Companion;
    public static final wha Guide;
    public static final wha Map;
    public static final wha Review;
    public static final xvh b;
    public static final /* synthetic */ wha[] c;
    public static final /* synthetic */ yra d;

    static {
        wha whaVar = new wha("Guide", 0);
        Guide = whaVar;
        wha whaVar2 = new wha("Map", 1);
        Map = whaVar2;
        wha whaVar3 = new wha("Review", 2);
        Review = whaVar3;
        wha[] whaVarArr = {whaVar, whaVar2, whaVar3};
        c = whaVarArr;
        d = new yra(whaVarArr);
        Companion = new vha();
        b = myh.a(f2i.PUBLICATION, new qba((byte) 10));
    }

    public static wra getEntries() {
        return d;
    }

    public static wha valueOf(String str) {
        return (wha) Enum.valueOf(wha.class, str);
    }

    public static wha[] values() {
        return (wha[]) c.clone();
    }
}
