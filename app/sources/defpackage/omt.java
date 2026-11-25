package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class omt {
    public static final omt FirstPartyReviews;
    public static final omt OtherUserReviews;
    public static final omt RecentReviewsDialog;
    public static final omt SelfReviews;
    public static final omt ThirdPartyReviews;
    public static final omt TrailDetailsReviewsFullPage;
    public static final omt TrailDetailsReviewsSection;
    public static final /* synthetic */ omt[] b;
    public static final /* synthetic */ yra c;

    static {
        omt omtVar = new omt("TrailDetailsReviewsSection", 0);
        TrailDetailsReviewsSection = omtVar;
        omt omtVar2 = new omt("TrailDetailsReviewsFullPage", 1);
        TrailDetailsReviewsFullPage = omtVar2;
        omt omtVar3 = new omt("SelfReviews", 2);
        SelfReviews = omtVar3;
        omt omtVar4 = new omt("FirstPartyReviews", 3);
        FirstPartyReviews = omtVar4;
        omt omtVar5 = new omt("RecentReviewsDialog", 4);
        RecentReviewsDialog = omtVar5;
        omt omtVar6 = new omt("OtherUserReviews", 5);
        OtherUserReviews = omtVar6;
        omt omtVar7 = new omt("ThirdPartyReviews", 6);
        ThirdPartyReviews = omtVar7;
        omt[] omtVarArr = {omtVar, omtVar2, omtVar3, omtVar4, omtVar5, omtVar6, omtVar7};
        b = omtVarArr;
        c = new yra(omtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static omt valueOf(String str) {
        return (omt) Enum.valueOf(omt.class, str);
    }

    public static omt[] values() {
        return (omt[]) b.clone();
    }
}
