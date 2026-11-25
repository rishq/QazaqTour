package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oxt {
    public static final oxt DescribeRoute;
    public static final oxt None;
    public static final oxt SuggestedSplit;
    public static final /* synthetic */ oxt[] b;
    public static final /* synthetic */ yra c;

    static {
        oxt oxtVar = new oxt("None", 0);
        None = oxtVar;
        oxt oxtVar2 = new oxt("SuggestedSplit", 1);
        SuggestedSplit = oxtVar2;
        oxt oxtVar3 = new oxt("DescribeRoute", 2);
        DescribeRoute = oxtVar3;
        oxt[] oxtVarArr = {oxtVar, oxtVar2, oxtVar3};
        b = oxtVarArr;
        c = new yra(oxtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oxt valueOf(String str) {
        return (oxt) Enum.valueOf(oxt.class, str);
    }

    public static oxt[] values() {
        return (oxt[]) b.clone();
    }
}
