package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.measurement.internal.zzaj;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class is60 extends g440 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ uq60 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is60(uq60 uq60Var, sp60 sp60Var, byte b) {
        super(sp60Var);
        this.e = b;
        this.f = uq60Var;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0170  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0253 A[Catch: IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, TryCatch #5 {IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, blocks: (B:80:0x0207, B:82:0x0253, B:87:0x025e, B:89:0x0264, B:91:0x026c, B:92:0x0272, B:93:0x0276), top: B:114:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0264 A[Catch: IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, TryCatch #5 {IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, blocks: (B:80:0x0207, B:82:0x0253, B:87:0x025e, B:89:0x0264, B:91:0x026c, B:92:0x0272, B:93:0x0276), top: B:114:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x026c A[Catch: IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, TryCatch #5 {IllegalArgumentException -> 0x025a, MalformedURLException -> 0x025c, blocks: (B:80:0x0207, B:82:0x0253, B:87:0x025e, B:89:0x0264, B:91:0x026c, B:92:0x0272, B:93:0x0276), top: B:114:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x028e  */
    @Override // defpackage.g440
    public final void c() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        zzaj zzajVarF1;
        Bundle bundle;
        i540 i540VarB;
        String str;
        int i;
        String str2;
        qy60 qy60Var;
        String string;
        String strConcat;
        byte b = this.e;
        uq60 uq60Var = this.f;
        switch (b) {
            case 0:
                uq60Var.v2();
                break;
            case 1:
                uq60Var.u2();
                break;
            default:
                ln60 ln60Var = (ln60) uq60Var.c;
                uj60 uj60Var = ln60Var.i;
                qc60 qc60Var = ln60Var.j;
                dn60 dn60Var = ln60Var.k;
                ln60.e(dn60Var);
                dn60Var.S1();
                wt60 wt60Var = ln60Var.s;
                ln60.e(wt60Var);
                ln60.e(wt60Var);
                String strB2 = ln60Var.o().b2();
                Boolean boolD2 = ln60Var.h.d2("google_analytics_adid_collection_enabled");
                boolean z = false;
                if (boolD2 == null || boolD2.booleanValue()) {
                    ln60.c(uj60Var);
                    ln60 ln60Var2 = (ln60) uj60Var.c;
                    uj60Var.S1();
                    if (uj60Var.e2().i(xp60.AD_STORAGE)) {
                        ln60Var2.o.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (uj60Var.k == null || jElapsedRealtime >= uj60Var.m) {
                            wu30 wu30Var = ln60Var2.h;
                            wu30Var.getClass();
                            uj60Var.m = wu30Var.a2(strB2, se40.b) + jElapsedRealtime;
                            try {
                                mw mwVarA = nw.a(ln60Var2.b);
                                uj60Var.k = "";
                                String str3 = mwVarA.a;
                                if (str3 != null) {
                                    uj60Var.k = str3;
                                }
                                uj60Var.l = mwVarA.b;
                            } catch (Exception e) {
                                uj60Var.j().o.a(e, "Unable to get advertising id");
                                uj60Var.k = "";
                            }
                            pair = new Pair(uj60Var.k, Boolean.valueOf(uj60Var.l));
                        } else {
                            pair = new Pair(uj60Var.k, Boolean.valueOf(uj60Var.l));
                        }
                    } else {
                        pair = new Pair("", Boolean.FALSE);
                    }
                    if (((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                        ln60.e(qc60Var);
                        qc60Var.p.b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    } else {
                        ln60.e(wt60Var);
                        wt60Var.V1();
                        ConnectivityManager connectivityManager = (ConnectivityManager) ((ln60) wt60Var.c).b.getSystemService("connectivity");
                        URL url = null;
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                                activeNetworkInfo = null;
                            }
                        } else {
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ln60.e(qc60Var);
                            qc60Var.k.b("Network is not available for Deferred Deep Link request. Skipping");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            ou60 ou60VarQ = ln60Var.q();
                            ou60VarQ.S1();
                            ou60VarQ.Y1();
                            if (ou60VarQ.k2() && ou60VarQ.Q1().f() < 234200) {
                                qy60Var = ln60Var.m;
                                ln60.c(qy60Var);
                                ln60Var.o();
                                String str4 = (String) pair.first;
                                long jA = uj60Var.x.a() - 1;
                                string = sb.toString();
                                try {
                                    cn1.u(str4);
                                    cn1.u(strB2);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v106000." + qy60Var.f()) + "&rdid=" + str4 + "&bundleid=" + strB2 + "&retry=" + jA;
                                    if (strB2.equals(((ln60) qy60Var.c).h.W1("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    qy60Var.j().h.a(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                } catch (MalformedURLException e3) {
                                    e = e3;
                                    qy60Var.j().h.a(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                }
                                if (url != null) {
                                    ln60.e(wt60Var);
                                    bm60 bm60Var = new bm60();
                                    bm60Var.a = ln60Var;
                                    wt60Var.S1();
                                    wt60Var.V1();
                                    wt60Var.m().b2(new c86(wt60Var, strB2, url, bm60Var));
                                }
                            } else {
                                uq60 uq60Var2 = ln60Var.q;
                                ln60.d(uq60Var2);
                                uq60Var2.S1();
                                ou60 ou60VarQ2 = ((ln60) uq60Var2.c).q();
                                ou60VarQ2.S1();
                                ou60VarQ2.Y1();
                                j660 j660Var = ou60VarQ2.f;
                                if (j660Var == null) {
                                    ou60VarQ2.g2();
                                    ou60VarQ2.j().o.b("Failed to get consents; not connected to service yet.");
                                } else {
                                    try {
                                        zzajVarF1 = j660Var.F1(ou60VarQ2.n2(false));
                                        ou60VarQ2.m2();
                                    } catch (RemoteException e4) {
                                        ou60VarQ2.j().h.a(e4, "Failed to get consents; remote exception");
                                        zzajVarF1 = null;
                                    }
                                    if (zzajVarF1 != null) {
                                        bundle = zzajVarF1.b;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        int i2 = ln60Var.G;
                                        ln60Var.G = i2 + 1;
                                        z = i2 < 10;
                                        ln60.e(qc60Var);
                                        vd60 vd60Var = qc60Var.o;
                                        if (z) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        vd60Var.a(Integer.valueOf(ln60Var.G), d6e.B("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                                    } else {
                                        zp60 zp60VarC = zp60.c(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(zp60VarC.l());
                                        i540VarB = i540.b(100, bundle);
                                        str = i540VarB.d;
                                        sb.append("&dma=");
                                        if (i540VarB.c == Boolean.FALSE) {
                                            i = 0;
                                        } else {
                                            i = 1;
                                        }
                                        sb.append(i);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        int i3 = i540.a(bundle) == Boolean.TRUE ? 0 : 1;
                                        sb.append("&npa=");
                                        sb.append(i3);
                                        ln60.e(qc60Var);
                                        qc60Var.p.a(sb, "Consent query parameters to Bow");
                                        qy60Var = ln60Var.m;
                                        ln60.c(qy60Var);
                                        ln60Var.o();
                                        String str5 = (String) pair.first;
                                        long jA2 = uj60Var.x.a() - 1;
                                        string = sb.toString();
                                        cn1.u(str5);
                                        cn1.u(strB2);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v106000." + qy60Var.f()) + "&rdid=" + str5 + "&bundleid=" + strB2 + "&retry=" + jA2;
                                        if (strB2.equals(((ln60) qy60Var.c).h.W1("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                        if (url != null) {
                                            ln60.e(wt60Var);
                                            bm60 bm60Var2 = new bm60();
                                            bm60Var2.a = ln60Var;
                                            wt60Var.S1();
                                            wt60Var.V1();
                                            wt60Var.m().b2(new c86(wt60Var, strB2, url, bm60Var2));
                                        }
                                    }
                                }
                                zzajVarF1 = null;
                                if (zzajVarF1 != null) {
                                    bundle = zzajVarF1.b;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    int i4 = ln60Var.G;
                                    ln60Var.G = i4 + 1;
                                    if (i4 < 10) {
                                    }
                                    ln60.e(qc60Var);
                                    vd60 vd60Var2 = qc60Var.o;
                                    if (z) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    vd60Var2.a(Integer.valueOf(ln60Var.G), d6e.B("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                                } else {
                                    zp60 zp60VarC2 = zp60.c(100, bundle);
                                    sb.append("&gcs=");
                                    sb.append(zp60VarC2.l());
                                    i540VarB = i540.b(100, bundle);
                                    str = i540VarB.d;
                                    sb.append("&dma=");
                                    if (i540VarB.c == Boolean.FALSE) {
                                        i = 0;
                                    } else {
                                        i = 1;
                                    }
                                    sb.append(i);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb.append("&dma_cps=");
                                        sb.append(str);
                                    }
                                    if (i540.a(bundle) == Boolean.TRUE) {
                                    }
                                    sb.append("&npa=");
                                    sb.append(i3);
                                    ln60.e(qc60Var);
                                    qc60Var.p.a(sb, "Consent query parameters to Bow");
                                    qy60Var = ln60Var.m;
                                    ln60.c(qy60Var);
                                    ln60Var.o();
                                    String str6 = (String) pair.first;
                                    long jA3 = uj60Var.x.a() - 1;
                                    string = sb.toString();
                                    cn1.u(str6);
                                    cn1.u(strB2);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v106000." + qy60Var.f()) + "&rdid=" + str6 + "&bundleid=" + strB2 + "&retry=" + jA3;
                                    if (strB2.equals(((ln60) qy60Var.c).h.W1("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        ln60.e(wt60Var);
                                        bm60 bm60Var3 = new bm60();
                                        bm60Var3.a = ln60Var;
                                        wt60Var.S1();
                                        wt60Var.V1();
                                        wt60Var.m().b2(new c86(wt60Var, strB2, url, bm60Var3));
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ln60.e(qc60Var);
                    qc60Var.p.b("ADID collection is disabled from Manifest. Skipping");
                }
                if (z) {
                    uq60Var.u.b(2000L);
                }
                break;
        }
    }
}
