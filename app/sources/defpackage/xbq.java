package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xbq {
    public static final xbq HeroImageCarousel;
    public static final xbq PhotoPager;
    public static final /* synthetic */ xbq[] b;
    public static final /* synthetic */ yra c;

    static {
        xbq xbqVar = new xbq("HeroImageCarousel", 0);
        HeroImageCarousel = xbqVar;
        xbq xbqVar2 = new xbq("PhotoPager", 1);
        PhotoPager = xbqVar2;
        xbq[] xbqVarArr = {xbqVar, xbqVar2};
        b = xbqVarArr;
        c = new yra(xbqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xbq valueOf(String str) {
        return (xbq) Enum.valueOf(xbq.class, str);
    }

    public static xbq[] values() {
        return (xbq[]) b.clone();
    }
}
