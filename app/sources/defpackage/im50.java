package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Process;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import ch.qos.logback.core.util.FileSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.zzbf;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class im50 implements Callable {
    public final /* synthetic */ byte b;
    public /* synthetic */ Object c;

    public /* synthetic */ im50(f660 f660Var) {
        this.b = (byte) 6;
        f660 f660Var2 = f660.c;
        this.c = f660Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ActivityInfo activityInfo;
        String str;
        String str2;
        boolean zEquals;
        String str3;
        int i;
        String string = "";
        String str4 = null;
        boolean zIsActiveNetworkMetered = false;
        switch (this.b) {
            case 0:
                hk50 hk50Var = (hk50) this.c;
                qo40 qo40Var = (qo40) hk50Var.b;
                Context context = (Context) hk50Var.d;
                if (!qo40Var.h(context)) {
                    return new jm50(null, null, null, null, null);
                }
                String strC = qo40Var.c(context);
                String str5 = strC == null ? "" : strC;
                String strB = qo40Var.b(context);
                String str6 = strB == null ? "" : strB;
                String strA = qo40Var.a(context);
                String str7 = strA == null ? "" : strA;
                String str8 = true != qo40Var.h(context) ? null : "fa";
                return new jm50(str5, "TIME_OUT".equals(str6) ? (Long) qb40.d.c.a(xa40.k0) : null, str6, str7, str8 == null ? "" : str8);
            case 1:
                ak50 ak50Var = (ak50) this.c;
                Context context2 = (Context) ak50Var.c;
                boolean zD = va30.a(context2).d();
                m170 m170Var = g470.A.c;
                boolean zE = m170.e(context2);
                String str9 = ((VersionInfoParcel) ak50Var.b).b;
                int iMyUid = Process.myUid();
                boolean z = iMyUid == 0 || iMyUid == 1000;
                ApplicationInfo applicationInfo = context2.getApplicationInfo();
                return new km50(zD, zE, str9, z, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, nx9.d(context2, ModuleDescriptor.MODULE_ID, false), nx9.a(context2, ModuleDescriptor.MODULE_ID), (String) ak50Var.e);
            case 2:
                return new kk50(x2j.r0(((mk50) this.c).c, (String) qb40.d.c.a(xa40.M5)), (byte) 3);
            case 3:
                Context context3 = ((mk50) this.c).c;
                return new tm50(wgj.Z(context3, "init_without_write"), wgj.Z(context3, "crash_without_write"));
            case 4:
                Context context4 = ((mk50) this.c).c;
                PackageManager packageManager = context4.getPackageManager();
                Locale locale = Locale.getDefault();
                ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                ResolveInfo resolveInfoResolveActivity2 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                String country = locale.getCountry();
                m170 m170Var2 = g470.A.c;
                sp50 sp50Var = ua40.f.a;
                boolean zL = sp50.l();
                boolean zD0 = cn3.d0(context4);
                boolean zY0 = cn3.y0(context4);
                String language = locale.getLanguage();
                ArrayList arrayList = new ArrayList();
                LocaleList localeList = LocaleList.getDefault();
                for (int i2 = 0; i2 < localeList.size(); i2++) {
                    arrayList.add(localeList.get(i2).getLanguage());
                }
                ResolveInfo resolveInfoResolveActivity3 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                if (resolveInfoResolveActivity3 == null || (activityInfo = resolveInfoResolveActivity3.activityInfo) == null) {
                    str = str4;
                } else {
                    try {
                        PackageInfo packageInfoC = va30.a(context4).c(0, activityInfo.packageName);
                        if (packageInfoC != null) {
                            str4 = packageInfoC.versionCode + "." + activityInfo.packageName;
                            str = str4;
                        } else {
                            str = null;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                try {
                    PackageInfo packageInfoC2 = va30.a(context4).c(128, a.GOOGLE_PLAY_STORE_PACKAGE);
                    str2 = packageInfoC2 != null ? packageInfoC2.versionCode + "." + packageInfoC2.packageName : null;
                    break;
                } catch (Exception unused2) {
                }
                String str10 = Build.FINGERPRINT;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                ResolveInfo resolveInfoResolveActivity4 = packageManager.resolveActivity(intent, 0);
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                if (listQueryIntentActivities == null || resolveInfoResolveActivity4 == null) {
                    zEquals = false;
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= listQueryIntentActivities.size()) {
                            zEquals = false;
                        } else if (resolveInfoResolveActivity4.activityInfo.name.equals(listQueryIntentActivities.get(i3).activityInfo.name)) {
                            zEquals = resolveInfoResolveActivity4.activityInfo.packageName.equals(bv50.a(context4));
                        } else {
                            i3++;
                        }
                    }
                }
                m170 m170Var3 = g470.A.c;
                long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / FileSize.KB_COEFFICIENT;
                qa40 qa40Var = xa40.Xa;
                qb40 qb40Var = qb40.d;
                boolean z2 = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && m170.c(context4);
                if (((Boolean) qb40Var.c.a(xa40.bb)).booleanValue()) {
                    try {
                        Bundle bundle = va30.a(context4).b(128, context4.getPackageName()).metaData;
                        if (bundle == null || !bundle.containsKey("com.google.unity.ads.UNITY_VERSION")) {
                            str3 = null;
                        } else {
                            string = bundle.getString("com.google.unity.ads.UNITY_VERSION");
                            str3 = string;
                        }
                    } catch (PackageManager.NameNotFoundException unused3) {
                    }
                } else {
                    str3 = string;
                }
                boolean z3 = resolveInfoResolveActivity2 != null;
                boolean z4 = resolveInfoResolveActivity != null;
                String str11 = Build.MODEL;
                return new um50(z4, z3, country, zL, zD0, zY0, language, arrayList, str, str2, zEquals, availableBytes, z2, str3, Build.VERSION.SDK_INT);
            case 5:
                Context context5 = ((mk50) this.c).c;
                TelephonyManager telephonyManager = (TelephonyManager) context5.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                int phoneType = telephonyManager.getPhoneType();
                g470 g470Var = g470.A;
                m170 m170Var4 = g470Var.c;
                int i4 = -1;
                if (m170.b(context5, "android.permission.ACCESS_NETWORK_STATE")) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context5.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        int iOrdinal = activeNetworkInfo.getDetailedState().ordinal();
                        i = type;
                        i4 = iOrdinal;
                    } else {
                        i = -1;
                    }
                    zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                } else {
                    i = -2;
                }
                return new vm50(networkOperator, i, g470Var.e.h0(context5), phoneType, zIsActiveNetworkMetered, i4);
            case 6:
                String str12 = (String) ((f660) this.c).b;
                f660 f660Var = f660.c;
                return new gl50(str12, str4, (byte) 2);
            case 7:
                return new ql50((List) ((ck50) this.c).c, (byte) 4);
            case 8:
                ((pr50) this.c).mo425b();
                return null;
            case 9:
                Context context6 = (Context) ((gi40) this.c).c;
                return nv50.b(context6, context6.getPackageName(), Integer.toString(context6.getPackageManager().getPackageInfo(context6.getPackageName(), 0).versionCode));
            case 10:
                return new wr60(((mm60) this.c).m);
            case 11:
                ax60 ax60Var = ((zn60) this.c).b;
                ax60Var.e0();
                pe60 pe60Var = ax60Var.i;
                ax60.A(pe60Var);
                pe60Var.S1();
                ((ln60) pe60Var.c).getClass();
                throw new IllegalStateException("Unexpected call on client side");
            case 12:
                rp50 rp50Var = m170.l;
                m170 m170Var5 = g470.A.c;
                return m170.l((Uri) this.c);
            default:
                k370 k370Var = (k370) this.c;
                return new x340(w340.u(k370Var.e, new wgw(k370Var.b.b)));
        }
    }

    public /* synthetic */ im50(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ im50() {
        this.b = (byte) 10;
    }

    public im50(zn60 zn60Var, zzbf zzbfVar, String str) {
        this.b = (byte) 11;
        this.c = zn60Var;
    }
}
