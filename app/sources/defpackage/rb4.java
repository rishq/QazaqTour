package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.appsflyer.AdRevenueScheme;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rb4 implements rq00 {
    public final un8 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final qyx e;
    public final qyx f;

    public rb4(Context context, qyx qyxVar, qyx qyxVar2) {
        g9h g9hVar = new g9h();
        kn2 kn2Var = kn2.a;
        g9hVar.a(c93.class, kn2Var);
        g9hVar.a(wq2.class, kn2Var);
        rn2 rn2Var = rn2.a;
        g9hVar.a(ffj.class, rn2Var);
        g9hVar.a(zt2.class, rn2Var);
        ln2 ln2Var = ln2.a;
        g9hVar.a(gq4.class, ln2Var);
        g9hVar.a(cr2.class, ln2Var);
        jn2 jn2Var = jn2.a;
        g9hVar.a(g31.class, jn2Var);
        g9hVar.a(sq2.class, jn2Var);
        qn2 qn2Var = qn2.a;
        g9hVar.a(ddj.class, qn2Var);
        g9hVar.a(xt2.class, qn2Var);
        mn2 mn2Var = mn2.a;
        g9hVar.a(vf5.class, mn2Var);
        g9hVar.a(dr2.class, mn2Var);
        pn2 pn2Var = pn2.a;
        g9hVar.a(z6c.class, pn2Var);
        g9hVar.a(ct2.class, pn2Var);
        on2 on2Var = on2.a;
        g9hVar.a(y6c.class, on2Var);
        g9hVar.a(bt2.class, on2Var);
        sn2 sn2Var = sn2.a;
        g9hVar.a(dxm.class, sn2Var);
        g9hVar.a(eu2.class, sn2Var);
        nn2 nn2Var = nn2.a;
        g9hVar.a(w4b.class, nn2Var);
        g9hVar.a(at2.class, nn2Var);
        g9hVar.e = true;
        this.a = new un8((Object) g9hVar, (byte) 26);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(hs3.c);
        this.e = qyxVar2;
        this.f = qyxVar;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            bwm.q(rr4.l("Invalid url: ", str), e);
            return null;
        }
    }

    public final ys2 a(ys2 ys2Var) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        xs2 xs2VarC = ys2Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map = (HashMap) xs2VarC.i;
        if (map == null) {
            k530.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("sdk-version", String.valueOf(i));
        xs2VarC.a("model", Build.MODEL);
        xs2VarC.a("hardware", Build.HARDWARE);
        xs2VarC.a("device", Build.DEVICE);
        xs2VarC.a("product", Build.PRODUCT);
        xs2VarC.a("os-uild", Build.ID);
        xs2VarC.a("manufacturer", Build.MANUFACTURER);
        xs2VarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = (HashMap) xs2VarC.i;
        if (map2 == null) {
            k530.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? cxm.NONE.getValue() : activeNetworkInfo.getType();
        HashMap map3 = (HashMap) xs2VarC.i;
        if (map3 == null) {
            k530.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("net-type", String.valueOf(value));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            subtype = bxm.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = bxm.COMBINED.getValue();
            } else if (bxm.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = (HashMap) xs2VarC.i;
        if (map4 == null) {
            k530.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        xs2VarC.a(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
        xs2VarC.a("locale", Locale.getDefault().getLanguage());
        Context context = this.c;
        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        xs2VarC.a("mcc_mnc", simOperator);
        try {
            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            ut3.n0("CctTransportBackend", "Unable to find version code for package", e);
        }
        xs2VarC.a("application_build", Integer.toString(i2));
        return xs2VarC.b();
    }
}
