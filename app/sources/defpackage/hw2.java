package defpackage;

import android.os.Bundle;
import android.util.Log;
import io.ktor.http.LinkHeader;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw2 {
    public static final un8 a = new un8(y8c.a(), (byte) 23);

    public static final void a(String str, String str2, boolean z) {
        mq50 mq50Var;
        str2.getClass();
        xuc xucVarB = avc.b(y8c.b());
        if (xucVarB != null && s620.b() && xucVarB.f) {
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(str2);
                Bundle bundle = new Bundle(1);
                bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
                bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
                bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
                bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
                bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString(LinkHeader.Parameters.Title));
                bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
                String strOptString = jSONObject2.optString(LinkHeader.Parameters.Type);
                bundle.putCharSequence("fb_iap_product_type", strOptString);
                if (Intrinsics.f(strOptString, "subs")) {
                    bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                    bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                    bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                    String strOptString2 = jSONObject2.optString("introductoryPriceCycles");
                    strOptString2.getClass();
                    if (strOptString2.length() != 0) {
                        bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                        bundle.putCharSequence("fb_intro_price_cycles", strOptString2);
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
                }
                BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
                Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
                currency.getClass();
                mq50Var = new mq50(bigDecimal, currency, bundle);
            } catch (JSONException e) {
                Log.e("hw2", "Error parsing in-app subscription data.", e);
                mq50Var = null;
            }
            if (mq50Var == null) {
                return;
            }
            un8 un8Var = a;
            if (z) {
                AtomicBoolean atomicBoolean = vuc.a;
                if (vuc.b("app_events_if_auto_log_subs", y8c.b(), false)) {
                    String str3 = ghg.a.h(str2) ? "StartTrial" : "Subscribe";
                    BigDecimal bigDecimalO = mq50Var.o();
                    Currency currencyK = mq50Var.k();
                    Bundle bundleM = mq50Var.m();
                    un8Var.getClass();
                    if (s620.b()) {
                        ao1 ao1Var = (ao1) un8Var.c;
                        if (qp6.a.contains(ao1Var) || currencyK == null) {
                            return;
                        }
                        try {
                            bundleM.putString("fb_currency", currencyK.getCurrencyCode());
                            ao1Var.e(str3, Double.valueOf(bigDecimalO.doubleValue()), bundleM, true, oi.b());
                            return;
                        } catch (Throwable th) {
                            qp6.a(ao1Var, th);
                            return;
                        }
                    }
                    return;
                }
            }
            BigDecimal bigDecimalO2 = mq50Var.o();
            Currency currencyK2 = mq50Var.k();
            Bundle bundleM2 = mq50Var.m();
            un8Var.getClass();
            y8c y8cVar = y8c.a;
            if (s620.b()) {
                ao1 ao1Var2 = (ao1) un8Var.c;
                if (qp6.a.contains(ao1Var2)) {
                    return;
                }
                try {
                    ao1Var2.g(bigDecimalO2, currencyK2, bundleM2);
                } catch (Throwable th2) {
                    qp6.a(ao1Var2, th2);
                }
            }
        }
    }
}
