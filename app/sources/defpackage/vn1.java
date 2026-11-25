package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class vn1 {
    public static final Map a;
    public static final Map b;
    public static final Map c;

    static {
        kn1 kn1Var = kn1.ANON_ID;
        il6 il6Var = il6.USER_DATA;
        Pair pair = new Pair(kn1Var, new rn1(il6Var, jl6.ANON_ID));
        Pair pair2 = new Pair(kn1.APP_USER_ID, new rn1(il6Var, jl6.FB_LOGIN_ID));
        Pair pair3 = new Pair(kn1.ADVERTISER_ID, new rn1(il6Var, jl6.MAD_ID));
        Pair pair4 = new Pair(kn1.PAGE_ID, new rn1(il6Var, jl6.PAGE_ID));
        Pair pair5 = new Pair(kn1.PAGE_SCOPED_USER_ID, new rn1(il6Var, jl6.PAGE_SCOPED_USER_ID));
        kn1 kn1Var2 = kn1.ADV_TE;
        il6 il6Var2 = il6.APP_DATA;
        a = sjk.e(pair, pair2, pair3, pair4, pair5, new Pair(kn1Var2, new rn1(il6Var2, jl6.ADV_TE)), new Pair(kn1.APP_TE, new rn1(il6Var2, jl6.APP_TE)), new Pair(kn1.CONSIDER_VIEWS, new rn1(il6Var2, jl6.CONSIDER_VIEWS)), new Pair(kn1.DEVICE_TOKEN, new rn1(il6Var2, jl6.DEVICE_TOKEN)), new Pair(kn1.EXT_INFO, new rn1(il6Var2, jl6.EXT_INFO)), new Pair(kn1.INCLUDE_DWELL_DATA, new rn1(il6Var2, jl6.INCLUDE_DWELL_DATA)), new Pair(kn1.INCLUDE_VIDEO_DATA, new rn1(il6Var2, jl6.INCLUDE_VIDEO_DATA)), new Pair(kn1.INSTALL_REFERRER, new rn1(il6Var2, jl6.INSTALL_REFERRER)), new Pair(kn1.INSTALLER_PACKAGE, new rn1(il6Var2, jl6.INSTALLER_PACKAGE)), new Pair(kn1.RECEIPT_DATA, new rn1(il6Var2, jl6.RECEIPT_DATA)), new Pair(kn1.URL_SCHEMES, new rn1(il6Var2, jl6.URL_SCHEMES)), new Pair(kn1.USER_DATA, new rn1(il6Var, null)));
        Pair pair6 = new Pair(x47.EVENT_TIME, new qn1(null, gl6.EVENT_TIME));
        Pair pair7 = new Pair(x47.EVENT_NAME, new qn1(null, gl6.EVENT_NAME));
        x47 x47Var = x47.VALUE_TO_SUM;
        il6 il6Var3 = il6.CUSTOM_DATA;
        b = sjk.e(pair6, pair7, new Pair(x47Var, new qn1(il6Var3, gl6.VALUE_TO_SUM)), new Pair(x47.CONTENT_IDS, new qn1(il6Var3, gl6.CONTENT_IDS)), new Pair(x47.CONTENTS, new qn1(il6Var3, gl6.CONTENTS)), new Pair(x47.CONTENT_TYPE, new qn1(il6Var3, gl6.CONTENT_TYPE)), new Pair(x47.CURRENCY, new qn1(il6Var3, gl6.CURRENCY)), new Pair(x47.DESCRIPTION, new qn1(il6Var3, gl6.DESCRIPTION)), new Pair(x47.LEVEL, new qn1(il6Var3, gl6.LEVEL)), new Pair(x47.MAX_RATING_VALUE, new qn1(il6Var3, gl6.MAX_RATING_VALUE)), new Pair(x47.NUM_ITEMS, new qn1(il6Var3, gl6.NUM_ITEMS)), new Pair(x47.PAYMENT_INFO_AVAILABLE, new qn1(il6Var3, gl6.PAYMENT_INFO_AVAILABLE)), new Pair(x47.REGISTRATION_METHOD, new qn1(il6Var3, gl6.REGISTRATION_METHOD)), new Pair(x47.SEARCH_STRING, new qn1(il6Var3, gl6.SEARCH_STRING)), new Pair(x47.SUCCESS, new qn1(il6Var3, gl6.SUCCESS)), new Pair(x47.ORDER_ID, new qn1(il6Var3, gl6.ORDER_ID)), new Pair(x47.AD_TYPE, new qn1(il6Var3, gl6.AD_TYPE)));
        c = sjk.e(new Pair("fb_mobile_achievement_unlocked", hl6.UNLOCKED_ACHIEVEMENT), new Pair("fb_mobile_activate_app", hl6.ACTIVATED_APP), new Pair("fb_mobile_add_payment_info", hl6.ADDED_PAYMENT_INFO), new Pair("fb_mobile_add_to_cart", hl6.ADDED_TO_CART), new Pair("fb_mobile_add_to_wishlist", hl6.ADDED_TO_WISHLIST), new Pair("fb_mobile_complete_registration", hl6.COMPLETED_REGISTRATION), new Pair("fb_mobile_content_view", hl6.VIEWED_CONTENT), new Pair("fb_mobile_initiated_checkout", hl6.INITIATED_CHECKOUT), new Pair("fb_mobile_level_achieved", hl6.ACHIEVED_LEVEL), new Pair("fb_mobile_purchase", hl6.PURCHASED), new Pair("fb_mobile_rate", hl6.RATED), new Pair("fb_mobile_search", hl6.SEARCHED), new Pair("fb_mobile_spent_credits", hl6.SPENT_CREDITS), new Pair("fb_mobile_tutorial_completion", hl6.COMPLETED_TUTORIAL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap] */
    public static final Object a(Object obj, String str) {
        tn1 tn1Var;
        tn1.Companion.getClass();
        if (str.equals(kn1.EXT_INFO.getRawValue()) || str.equals(kn1.URL_SCHEMES.getRawValue()) || str.equals(x47.CONTENT_IDS.getRawValue()) || str.equals(x47.CONTENTS.getRawValue()) || str.equals(pn1.OPTIONS.getRawValue())) {
            tn1Var = tn1.ARRAY;
        } else if (str.equals(kn1.ADV_TE.getRawValue()) || str.equals(kn1.APP_TE.getRawValue())) {
            tn1Var = tn1.BOOL;
        } else {
            tn1Var = str.equals(x47.EVENT_TIME.getRawValue()) ? tn1.INT : null;
        }
        String str2 = obj instanceof String ? (String) obj : null;
        if (tn1Var == null || str2 == null) {
            return obj;
        }
        int i = un1.a[tn1Var.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return StringsKt.toIntOrNull(obj.toString());
                }
                k530.a();
                return null;
            }
            Integer intOrNull = StringsKt.toIntOrNull(str2.toString());
            if (intOrNull != null) {
                return Boolean.valueOf(intOrNull.intValue() != 0);
            }
            return null;
        }
        try {
            ArrayList<??> arrayListW = bb20.w(new JSONArray(str2));
            ArrayList arrayList = new ArrayList();
            for (?? W : arrayListW) {
                try {
                    try {
                        W = bb20.x(new JSONObject((String) W));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    W = bb20.w(new JSONArray((String) W));
                }
                arrayList.add(W);
            }
            return arrayList;
        } catch (JSONException e) {
            ug5 ug5Var = ahj.d;
            ug5.q(ohj.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e);
            return Unit.a;
        }
    }
}
