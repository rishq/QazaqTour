package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ibu {
    public static final ibu FewerCrowds;
    public static final ibu Popular;
    public static final ibu ScenicViews;
    public static final /* synthetic */ ibu[] b;
    public static final /* synthetic */ yra c;

    static {
        ibu ibuVar = new ibu("Popular", 0);
        Popular = ibuVar;
        ibu ibuVar2 = new ibu("FewerCrowds", 1);
        FewerCrowds = ibuVar2;
        ibu ibuVar3 = new ibu("ScenicViews", 2);
        ScenicViews = ibuVar3;
        ibu[] ibuVarArr = {ibuVar, ibuVar2, ibuVar3};
        b = ibuVarArr;
        c = new yra(ibuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ibu valueOf(String str) {
        return (ibu) Enum.valueOf(ibu.class, str);
    }

    public static ibu[] values() {
        return (ibu[]) b.clone();
    }
}
