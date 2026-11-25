package defpackage;

import android.os.RemoteException;
import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lyg extends ko {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public lyg(oc50 oc50Var, String str) {
        this.b = (byte) 1;
        this.c = str;
        this.d = oc50Var;
    }

    @Override // defpackage.ko
    public void a() {
        switch (this.b) {
            case 0:
                y.a("InterstitialAdFragment", "onAdClosed()");
                break;
            case 2:
                hys hysVar = (hys) ((itk) this.d);
                hysVar.getClass();
                cn1.t("#008 Must be called on the main UI thread.");
                zvz.R("Adapter called onAdClosed.");
                try {
                    ((zi40) hysVar.c).d();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.ko
    public final void b(ryi ryiVar) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                y.a("InterstitialAdFragment", "Ad failed to load with error: " + ryiVar);
                break;
            case 1:
                ((oc50) obj).h4(oc50.g4(ryiVar), (String) this.c);
                break;
            default:
                ((hys) ((itk) obj)).y(ryiVar);
                break;
        }
    }

    @Override // defpackage.ko
    public void c() {
        switch (this.b) {
            case 0:
                y.a("InterstitialAdFragment", "onAdImpression()");
                InterstitialAdActivity interstitialAdActivity = (InterstitialAdActivity) this.c;
                int i = InterstitialAdActivity.u;
                vyg vygVarH = interstitialAdActivity.H();
                y.a("InterstitialAdViewModel", "onInterstitialAdServed()");
                ftg ftgVar = vygVarH.e;
                gd0 gd0VarB6 = vygVarH.B6();
                gd0VarB6.getClass();
                ((hz0) ftgVar.c).b(new uo(gd0VarB6));
                break;
            case 2:
                hys hysVar = (hys) ((itk) this.d);
                hysVar.getClass();
                cn1.t("#008 Must be called on the main UI thread.");
                rq30 rq30Var = (rq30) hysVar.d;
                if (((vo30) hysVar.e) == null) {
                    if (rq30Var == null) {
                        zvz.Y("#007 Could not call remote method.", null);
                    } else if (!rq30Var.m) {
                        zvz.R("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                    }
                }
                zvz.R("Adapter called onAdImpression.");
                try {
                    ((zi40) hysVar.c).e0();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.ko, defpackage.pq30
    public void f0() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                y.a("InterstitialAdFragment", "onAdClicked()");
                InterstitialAdActivity interstitialAdActivity = (InterstitialAdActivity) this.c;
                int i = InterstitialAdActivity.u;
                vyg vygVarH = interstitialAdActivity.H();
                po poVar = (po) obj;
                ftg ftgVar = vygVarH.e;
                String str = poVar.a;
                String str2 = poVar.b;
                Long l = poVar.c;
                gd0 gd0VarB6 = vygVarH.B6();
                gd0VarB6.getClass();
                ((hz0) ftgVar.c).b(new ao(str, str2, l, gd0VarB6));
                break;
            case 2:
                hys hysVar = (hys) ((itk) obj);
                hysVar.getClass();
                cn1.t("#008 Must be called on the main UI thread.");
                rq30 rq30Var = (rq30) hysVar.d;
                if (((vo30) hysVar.e) == null) {
                    if (rq30Var == null) {
                        zvz.Y("#007 Could not call remote method.", null);
                    } else if (!rq30Var.n) {
                        zvz.R("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                    }
                }
                zvz.R("Adapter called onAdClicked.");
                try {
                    ((zi40) hysVar.c).c();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.ko
    public void g() {
        switch (this.b) {
            case 0:
                y.a("InterstitialAdFragment", "onAdLoaded()");
                break;
        }
    }

    @Override // defpackage.ko
    public void i() {
        switch (this.b) {
            case 0:
                y.a("InterstitialAdFragment", "onAdLoaded()");
                break;
            case 2:
                hys hysVar = (hys) ((itk) this.d);
                hysVar.getClass();
                cn1.t("#008 Must be called on the main UI thread.");
                zvz.R("Adapter called onAdOpened.");
                try {
                    ((zi40) hysVar.c).h3();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                    return;
                }
                break;
        }
    }

    public /* synthetic */ lyg(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void k() {
    }
}
