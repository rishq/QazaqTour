package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p710 {
    public static final p710 ActivitiesSeeAll;
    public static final p710 ActivitiesTab;
    public static final p710 PhotosSeeAll;
    public static final p710 PhotosTab;
    public static final p710 ReviewsTab;
    public static final p710 ReviewsTabSeeAll;
    public static final p710 TrailDetailsHeroImage;
    public static final /* synthetic */ p710[] b;
    public static final /* synthetic */ yra c;

    static {
        p710 p710Var = new p710("TrailDetailsHeroImage", 0);
        TrailDetailsHeroImage = p710Var;
        p710 p710Var2 = new p710("ReviewsTab", 1);
        ReviewsTab = p710Var2;
        p710 p710Var3 = new p710("ReviewsTabSeeAll", 2);
        ReviewsTabSeeAll = p710Var3;
        p710 p710Var4 = new p710("PhotosTab", 3);
        PhotosTab = p710Var4;
        p710 p710Var5 = new p710("PhotosSeeAll", 4);
        PhotosSeeAll = p710Var5;
        p710 p710Var6 = new p710("ActivitiesTab", 5);
        ActivitiesTab = p710Var6;
        p710 p710Var7 = new p710("ActivitiesSeeAll", 6);
        ActivitiesSeeAll = p710Var7;
        p710[] p710VarArr = {p710Var, p710Var2, p710Var3, p710Var4, p710Var5, p710Var6, p710Var7};
        b = p710VarArr;
        c = new yra(p710VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static p710 valueOf(String str) {
        return (p710) Enum.valueOf(p710.class, str);
    }

    public static p710[] values() {
        return (p710[]) b.clone();
    }
}
