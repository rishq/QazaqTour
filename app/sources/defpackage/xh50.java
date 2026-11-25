package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.zzbvb;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class xh50 implements ng50 {
    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        JSONObject jSONObject = fp50Var.v;
        JSONObject jSONObject2 = fp50Var.D;
        zzbvb zzbvbVar = fp50Var.l;
        String strOptString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        dq50 dq50Var = (dq50) zp50Var.a.c;
        cq50 cq50Var = new cq50();
        cq50Var.o.b = dq50Var.o.b;
        zzm zzmVar = dq50Var.d;
        cq50Var.a = zzmVar;
        cq50Var.b = dq50Var.e;
        cq50Var.u = dq50Var.t;
        cq50Var.c = dq50Var.f;
        cq50Var.d = dq50Var.a;
        cq50Var.f = dq50Var.g;
        cq50Var.g = dq50Var.h;
        cq50Var.h = dq50Var.i;
        cq50Var.i = dq50Var.j;
        AdManagerAdViewOptions adManagerAdViewOptions = dq50Var.l;
        cq50Var.j = adManagerAdViewOptions;
        if (adManagerAdViewOptions != null) {
            cq50Var.e = adManagerAdViewOptions.b;
        }
        PublisherAdViewOptions publisherAdViewOptions = dq50Var.m;
        cq50Var.k = publisherAdViewOptions;
        if (publisherAdViewOptions != null) {
            cq50Var.e = publisherAdViewOptions.b;
            cq50Var.l = publisherAdViewOptions.c;
        }
        cq50Var.p = dq50Var.p;
        cq50Var.q = dq50Var.q;
        cq50Var.r = dq50Var.c;
        cq50Var.s = dq50Var.r;
        cq50Var.t = dq50Var.s;
        cq50Var.c = strOptString;
        Bundle bundle = new Bundle(zzmVar.n);
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        Bundle bundle3 = bundle2 == null ? new Bundle() : new Bundle(bundle2);
        bundle3.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundle3.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundle3.putString("_ad", strOptString3);
        }
        bundle3.putBoolean("_noRefresh", true);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundle3.putString(next, strOptString4);
            }
        }
        bundle.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
        cq50Var.a = new zzm(zzmVar.b, zzmVar.c, bundle3, zzmVar.e, zzmVar.f, zzmVar.g, zzmVar.h, zzmVar.i, zzmVar.j, zzmVar.k, zzmVar.l, zzmVar.m, bundle, zzmVar.o, zzmVar.p, zzmVar.q, zzmVar.r, zzmVar.s, zzmVar.t, zzmVar.u, zzmVar.v, zzmVar.w, zzmVar.x, zzmVar.y, zzmVar.z, zzmVar.A);
        dq50 dq50VarA = cq50Var.a();
        Bundle bundle4 = new Bundle();
        hp50 hp50Var = (hp50) zp50Var.b.d;
        Bundle bundle5 = new Bundle();
        bundle5.putStringArrayList("nofill_urls", new ArrayList<>(hp50Var.a));
        bundle5.putInt("refresh_interval", hp50Var.c);
        bundle5.putString("gws_query_id", hp50Var.b);
        bundle4.putBundle("parent_common_config", bundle5);
        dq50 dq50Var2 = (dq50) zp50Var.a.c;
        Bundle bundle6 = new Bundle();
        bundle6.putString("initial_ad_unit_id", dq50Var2.f);
        bundle6.putString("allocation_id", fp50Var.w);
        bundle6.putString("ad_source_name", fp50Var.F);
        bundle6.putStringArrayList("click_urls", new ArrayList<>(fp50Var.c));
        bundle6.putStringArrayList("imp_urls", new ArrayList<>(fp50Var.d));
        bundle6.putStringArrayList("manual_tracking_urls", new ArrayList<>(fp50Var.p));
        bundle6.putStringArrayList("fill_urls", new ArrayList<>(fp50Var.m));
        bundle6.putStringArrayList("video_start_urls", new ArrayList<>(fp50Var.g));
        bundle6.putStringArrayList("video_reward_urls", new ArrayList<>(fp50Var.h));
        bundle6.putStringArrayList("video_complete_urls", new ArrayList<>(fp50Var.i));
        bundle6.putString("transaction_id", fp50Var.j);
        bundle6.putString("valid_from_timestamp", fp50Var.k);
        bundle6.putBoolean("is_closable_area_disabled", fp50Var.P);
        bundle6.putString("recursive_server_response_data", fp50Var.o0);
        bundle6.putBoolean("is_analytics_logging_enabled", fp50Var.W);
        if (zzbvbVar != null) {
            Bundle bundle7 = new Bundle();
            bundle7.putInt("rb_amount", zzbvbVar.c);
            bundle7.putString("rb_type", zzbvbVar.b);
            bundle6.putParcelableArray("rewards", new Bundle[]{bundle7});
        }
        bundle4.putBundle("parent_ad_config", bundle6);
        return c(dq50VarA, bundle4, fp50Var, zp50Var);
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        return !TextUtils.isEmpty(fp50Var.v.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    public abstract qr50 c(dq50 dq50Var, Bundle bundle, fp50 fp50Var, zp50 zp50Var);
}
