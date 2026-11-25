package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ocn {
    public static final ocn LIVESHARE_REMINDERS;
    public static final ocn NEW_COMMENTS;
    public static final ocn NEW_FOLLOWERS_FOLLOW_REQUESTS;
    public static final ocn NEW_LIKES;
    public static final ocn OFF_ROUTE_ALERTS;
    public static final ocn PRODUCT_OFFERS_DISCOUNTS;
    public static final ocn PRODUCT_TIPS_UPDATES;
    public static final /* synthetic */ ocn[] b;
    public static final /* synthetic */ yra c;

    static {
        ocn ocnVar = new ocn("NEW_FOLLOWERS_FOLLOW_REQUESTS", 0);
        NEW_FOLLOWERS_FOLLOW_REQUESTS = ocnVar;
        ocn ocnVar2 = new ocn("NEW_LIKES", 1);
        NEW_LIKES = ocnVar2;
        ocn ocnVar3 = new ocn("NEW_COMMENTS", 2);
        NEW_COMMENTS = ocnVar3;
        ocn ocnVar4 = new ocn("OFF_ROUTE_ALERTS", 3);
        OFF_ROUTE_ALERTS = ocnVar4;
        ocn ocnVar5 = new ocn("LIVESHARE_REMINDERS", 4);
        LIVESHARE_REMINDERS = ocnVar5;
        ocn ocnVar6 = new ocn("PRODUCT_OFFERS_DISCOUNTS", 5);
        PRODUCT_OFFERS_DISCOUNTS = ocnVar6;
        ocn ocnVar7 = new ocn("PRODUCT_TIPS_UPDATES", 6);
        PRODUCT_TIPS_UPDATES = ocnVar7;
        ocn[] ocnVarArr = {ocnVar, ocnVar2, ocnVar3, ocnVar4, ocnVar5, ocnVar6, ocnVar7};
        b = ocnVarArr;
        c = new yra(ocnVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ocn valueOf(String str) {
        return (ocn) Enum.valueOf(ocn.class, str);
    }

    public static ocn[] values() {
        return (ocn[]) b.clone();
    }
}
