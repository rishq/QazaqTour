package defpackage;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dk50 implements nm50 {
    public final dq50 a;
    public final long b;

    public dk50(dq50 dq50Var, long j) {
        this.a = dq50Var;
        this.b = j;
    }

    @Override // defpackage.nm50
    public final void a(Object obj) {
        Bundle bundle = ((k050) obj).b;
        dq50 dq50Var = this.a;
        bundle.putString("slotname", dq50Var.f);
        zzm zzmVar = dq50Var.d;
        boolean z = zzmVar.g;
        Bundle bundle2 = zzmVar.d;
        if (z) {
            bundle.putBoolean("test_request", true);
        }
        int i = zzmVar.h;
        iq50.e(i, bundle, "tag_for_child_directed_treatment", i != -1);
        if (zzmVar.b >= 8) {
            int i2 = zzmVar.u;
            iq50.e(i2, bundle, "tag_for_under_age_of_consent", i2 != -1);
        }
        iq50.c(RtspHeaders.Values.URL, zzmVar.m, bundle);
        iq50.d(bundle, "neighboring_content_urls", zzmVar.w);
        Bundle bundle3 = (Bundle) bundle2.clone();
        HashSet hashSet = new HashSet(Arrays.asList(((String) qb40.d.c.a(xa40.j7)).split(",", -1)));
        for (String str : bundle2.keySet()) {
            if (!hashSet.contains(str)) {
                bundle3.remove(str);
            }
        }
        if (bundle3 != null) {
            bundle.putBundle("extras", bundle3);
        }
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        dq50 dq50Var = this.a;
        zzm zzmVar = dq50Var.d;
        Bundle bundle2 = zzmVar.d;
        int i = zzmVar.x;
        long j = zzmVar.c;
        int i2 = zzmVar.b;
        bundle.putInt("http_timeout_millis", i);
        bundle.putString("slotname", dq50Var.f);
        byte b = dq50Var.o.b;
        if (b == 0) {
            throw null;
        }
        int i3 = b - 1;
        if (i3 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i3 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        bundle.putLong("start_signals_timestamp", this.b);
        iq50.g(bundle, "is_sdk_preload", true, bundle2.getBoolean("is_sdk_preload", false));
        iq50.f(bundle, "cust_age", new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(j)), j != -1);
        bundle.putBundle("extras", bundle2);
        int i4 = zzmVar.e;
        iq50.e(i4, bundle, "cust_gender", i4 != -1);
        iq50.d(bundle, "kw", zzmVar.f);
        int i5 = zzmVar.h;
        iq50.e(i5, bundle, "tag_for_child_directed_treatment", i5 != -1);
        if (zzmVar.g) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", zzmVar.z);
        iq50.e(1, bundle, "d_imp_hdr", i2 >= 2 && zzmVar.i);
        String str = zzmVar.j;
        iq50.f(bundle, "ppid", str, i2 >= 2 && !TextUtils.isEmpty(str));
        Location location = zzmVar.l;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("radius", accuracy);
            bundle3.putLong("lat", (long) latitude);
            bundle3.putLong("long", (long) longitude);
            bundle3.putLong(RtspHeaders.Values.TIME, time);
            bundle.putBundle("uule", bundle3);
        }
        iq50.c(RtspHeaders.Values.URL, zzmVar.m, bundle);
        iq50.d(bundle, "neighboring_content_urls", zzmVar.w);
        Bundle bundle4 = zzmVar.o;
        if (bundle4 != null) {
            bundle.putBundle("custom_targeting", bundle4);
        }
        iq50.d(bundle, "category_exclusions", zzmVar.p);
        iq50.c("request_agent", zzmVar.q, bundle);
        iq50.c("request_pkg", zzmVar.r, bundle);
        iq50.g(bundle, "is_designed_for_families", zzmVar.s, i2 >= 7);
        if (i2 >= 8) {
            int i6 = zzmVar.u;
            iq50.e(i6, bundle, "tag_for_under_age_of_consent", i6 != -1);
            iq50.c("max_ad_content_rating", zzmVar.v, bundle);
        }
    }
}
