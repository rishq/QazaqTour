package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ht50 {
    public final ci50 a;
    public final String b;
    public final String c;
    public final String d;
    public final Context e;
    public final aq50 f;
    public final bq50 g;
    public final vl8 h;
    public final x340 i;

    public ht50(ci50 ci50Var, VersionInfoParcel versionInfoParcel, String str, String str2, Context context, aq50 aq50Var, bq50 bq50Var, vl8 vl8Var, x340 x340Var) {
        this.a = ci50Var;
        this.b = versionInfoParcel.b;
        this.c = str;
        this.d = str2;
        this.e = context;
        this.f = aq50Var;
        this.g = bq50Var;
        this.h = vl8Var;
        this.i = x340Var;
    }

    public static String c(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final ArrayList a(zp50 zp50Var, fp50 fp50Var, List list) {
        return b(zp50Var, fp50Var, false, "", "", list);
    }

    public final ArrayList b(zp50 zp50Var, fp50 fp50Var, boolean z, String str, String str2, List list) {
        long j;
        ci50 ci50Var = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z2 = true;
            String strC = c(c(c((String) it.next(), "@gw_adlocid@", ((dq50) zp50Var.a.c).f), "@gw_adnetrefresh@", true != z ? "0" : "1"), "@gw_sdkver@", this.b);
            if (fp50Var != null) {
                strC = ro40.d(c(c(c(strC, "@gw_qdata@", fp50Var.y), "@gw_adnetid@", fp50Var.x), "@gw_allocid@", fp50Var.w), this.e, fp50Var.W, fp50Var.w0);
            }
            String strC2 = c(strC, "@gw_adnetstatus@", ci50Var.b());
            synchronized (ci50Var) {
                j = ci50Var.h;
            }
            String strC3 = c(c(c(strC2, "@gw_ttr@", Long.toString(j, 10)), "@gw_seqnum@", this.c), "@gw_sessid@", this.d);
            boolean z3 = false;
            if (((Boolean) qb40.d.c.a(xa40.w3)).booleanValue() && !TextUtils.isEmpty(str)) {
                z3 = true;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean z4 = !zIsEmpty;
            if (z3) {
                z2 = z4;
            } else {
                if (!zIsEmpty) {
                }
                arrayList.add(strC3);
            }
            if (this.i.c(Uri.parse(strC3))) {
                Uri.Builder builderBuildUpon = Uri.parse(strC3).buildUpon();
                if (z3) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                }
                if (z2) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                }
                strC3 = builderBuildUpon.build().toString();
            }
            arrayList.add(strC3);
        }
        return arrayList;
    }
}
