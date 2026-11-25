package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qyg {
    public static final qyg Default;
    public static final qyg ExploreSearchResult;
    public static final qyg PhotoCarousel;
    public static final /* synthetic */ qyg[] b;
    public static final /* synthetic */ yra c;

    static {
        qyg qygVar = new qyg("Default", 0);
        Default = qygVar;
        qyg qygVar2 = new qyg("PhotoCarousel", 1);
        PhotoCarousel = qygVar2;
        qyg qygVar3 = new qyg("ExploreSearchResult", 2);
        ExploreSearchResult = qygVar3;
        qyg[] qygVarArr = {qygVar, qygVar2, qygVar3};
        b = qygVarArr;
        c = new yra(qygVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qyg valueOf(String str) {
        return (qyg) Enum.valueOf(qyg.class, str);
    }

    public static qyg[] values() {
        return (qyg[]) b.clone();
    }
}
