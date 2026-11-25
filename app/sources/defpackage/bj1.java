package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bj1 {
    public static Serializable a(String str) {
        ocn ocnVar;
        str.getClass();
        try {
            ect ectVar = gct.c;
            if (str.equals(cj1.SOCIAL_GRAPH.getApiValue())) {
                ocnVar = ocn.NEW_FOLLOWERS_FOLLOW_REQUESTS;
            } else if (str.equals(cj1.LIKES.getApiValue())) {
                ocnVar = ocn.NEW_LIKES;
            } else if (str.equals(cj1.COMMENTS.getApiValue())) {
                ocnVar = ocn.NEW_COMMENTS;
            } else if (str.equals(cj1.OFF_ROUTE.getApiValue())) {
                ocnVar = ocn.OFF_ROUTE_ALERTS;
            } else if (str.equals(cj1.LIFELINE.getApiValue())) {
                ocnVar = ocn.LIVESHARE_REMINDERS;
            } else if (str.equals(cj1.FEATURES_AND_PROMOTIONS.getApiValue())) {
                ocnVar = ocn.PRODUCT_OFFERS_DISCOUNTS;
            } else {
                ocnVar = str.equals(cj1.TIPS_AND_UPDATES.getApiValue()) ? ocn.PRODUCT_TIPS_UPDATES : null;
            }
            if (ocnVar != null) {
                return ocnVar;
            }
            throw new IllegalArgumentException(str.concat(" is not a supported notification type.").toString());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
