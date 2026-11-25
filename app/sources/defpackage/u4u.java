package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzcec;
import com.userleap.internal.data.ReplayRequest;
import io.ktor.http.ContentType;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u4u implements thy, sg30, qw30, uh60, b260, glg, a350 {
    public final /* synthetic */ byte b;

    public /* synthetic */ u4u(boolean z) {
        this.b = (byte) 4;
    }

    public static boolean c(ckl cklVar) {
        cklVar.getClass();
        return tww.j.contains(cklVar);
    }

    public static pww d(String str, String str2, String str3, String str4) {
        return new pww(str, ckl.e(str2), str3, str4);
    }

    public static final gt40 f(final Context context, final cu40 cu40Var, final String str, final boolean z, final boolean z2, final x340 x340Var, final lb40 lb40Var, final VersionInfoParcel versionInfoParcel, final vwh vwhVar, final g620 g620Var, final i840 i840Var, final fp50 fp50Var, final hp50 hp50Var, final cg50 cg50Var, final eq50 eq50Var) throws zzcec {
        xa40.a(context);
        try {
            c060 c060Var = new c060() { // from class: it40
                @Override // defpackage.c060
                /* JADX INFO: renamed from: b */
                public final Object mo550b() {
                    cu40 cu40Var2 = cu40Var;
                    String str2 = str;
                    boolean z3 = z;
                    i840 i840Var2 = i840Var;
                    boolean z4 = z2;
                    x340 x340Var2 = x340Var;
                    fp50 fp50Var2 = fp50Var;
                    lb40 lb40Var2 = lb40Var;
                    tv60 tv60Var = vwhVar;
                    hp50 hp50Var2 = hp50Var;
                    Context context2 = context;
                    VersionInfoParcel versionInfoParcel2 = versionInfoParcel;
                    g620 g620Var2 = g620Var;
                    eq50 eq50Var2 = eq50Var;
                    cg50 cg50Var2 = cg50Var;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i = st40.z1;
                        bu40 bu40Var = new bu40(context2);
                        bu40Var.setBaseContext(context2);
                        pt40 pt40Var = new pt40(new st40(bu40Var, cu40Var2, str2, z3, x340Var2, lb40Var2, versionInfoParcel2, tv60Var, g620Var2, i840Var2, fp50Var2, hp50Var2, eq50Var2));
                        o570 o570Var = g470.A.e;
                        pt40Var.setWebViewClient(new wt40(pt40Var, i840Var2, z4, new rk40(pt40Var, pt40Var.P(), new nu50(pt40Var.getContext(), (byte) 6)), cg50Var2));
                        pt40Var.setWebChromeClient(new cj30(pt40Var));
                        return pt40Var;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return (gt40) c060Var.mo550b();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            throw new zzcec("Webview initialization failed.", th);
        }
    }

    public static lg50 g(String str, WebView webView, String str2, gg50 gg50Var, fg50 fg50Var, String str3) {
        Object objP = null;
        if (!((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() || !nn1.k.c) {
            return null;
        }
        try {
            objP = new k3l((Object) str, (Object) fg50Var, (Object) str2, (Object) webView, (Serializable) str3, (Object) gg50Var, (byte) 20).P();
        } catch (RuntimeException e) {
            g470.A.g.g("omid exception", e);
        }
        return (lg50) objP;
    }

    public static f2w h(VersionInfoParcel versionInfoParcel, WebView webView) {
        try {
            return new f2w(wuc.c("Google", versionInfoParcel.c + "." + versionInfoParcel.d), webView);
        } catch (RuntimeException e) {
            g470.A.g.g("omid exception", e);
            return null;
        }
    }

    public static String i() {
        if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue()) {
            return "a.1.5.2-google_20241009";
        }
        return null;
    }

    public static void j(xt50 xt50Var, View view) {
        p(new l650(xt50Var, view, (byte) 4));
    }

    public static void k(xt50 xt50Var) {
        if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() && nn1.k.c) {
            p(new dg50(xt50Var, (byte) 0));
        }
    }

    public static boolean l(Context context) {
        Object objMo550b;
        if (!((Boolean) qb40.d.c.a(xa40.U4)).booleanValue()) {
            zvz.W("Omid flag is disabled");
            return false;
        }
        try {
            objMo550b = new ho3(context, (byte) 4).mo550b();
        } catch (RuntimeException e) {
            g470.A.g.g("omid exception", e);
            objMo550b = null;
        }
        Boolean bool = (Boolean) objMo550b;
        return bool != null && bool.booleanValue();
    }

    public static au50 m(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                return au50.HTML_DISPLAY;
            }
            return null;
        }
        if (iHashCode == 112202875) {
            if (str.equals(ContentType.Video.TYPE)) {
                return au50.VIDEO;
            }
            return null;
        }
        if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
            return au50.NATIVE_DISPLAY;
        }
        return null;
    }

    public static du50 n(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    return du50.ONE_PIXEL;
                }
            } else if (str.equals("definedByJavascript")) {
                return du50.DEFINED_BY_JAVASCRIPT;
            }
        } else if (str.equals("beginToRender")) {
            return du50.BEGIN_TO_RENDER;
        }
        return du50.UNSPECIFIED;
    }

    public static eu50 o(String str) {
        if ("native".equals(str)) {
            return eu50.NATIVE;
        }
        return "javascript".equals(str) ? eu50.JAVASCRIPT : eu50.NONE;
    }

    public static final void p(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            g470.A.g.g("omid exception", e);
        }
    }

    @Override // defpackage.thy
    public String G() {
        return "DownloadButton";
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 20:
                ((y050) obj).i();
                break;
            case 21:
                ((y070) obj).g0();
                break;
            case 22:
                ((b450) obj).l("MalformedJson");
                break;
            default:
                q450 q450Var = (q450) obj;
                if (!q450Var.d) {
                    q450Var.b.b(q450Var.a, q450Var.c);
                    q450Var.d = true;
                }
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 14:
                cw60.c.get();
                Long l = (Long) fw60.a.a();
                l.getClass();
                return l;
            case 17:
                dx60.c.get();
                Boolean bool = (Boolean) gx60.c.a();
                bool.getClass();
                return bool;
            case 19:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.T.a()).longValue());
            case 24:
                iw60.c.get();
                Boolean bool2 = (Boolean) mw60.c.a();
                bool2.getClass();
                return bool2;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hz60.c.get();
                Long l2 = (Long) kz60.e.a();
                l2.getClass();
                return l2;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.I.a();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cw60.c.get();
                Boolean bool3 = (Boolean) fw60.z.a();
                bool3.getClass();
                return bool3;
            default:
                hw60.c.get();
                return Integer.valueOf((int) ((Long) kw60.a.a()).longValue());
        }
    }

    @Override // defpackage.sg30
    public ti30 e(ReplayRequest replayRequest) {
        return new tg30(replayRequest);
    }

    @Override // defpackage.thy
    public String getName() {
        return "DownloadButton";
    }

    @Override // defpackage.qw30
    public String y(String str, String str2) {
        return null;
    }

    public /* synthetic */ u4u(byte b) {
        this.b = b;
    }
}
