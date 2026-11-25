package defpackage;

import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a840 extends ko implements dn1, pq30 {
    public final etk b;

    public a840(AbstractAdViewAdapter abstractAdViewAdapter, etk etkVar) {
        this.b = etkVar;
    }

    @Override // defpackage.ko
    public final void a() {
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdClosed.");
        try {
            ((zi40) hysVar.c).d();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ko
    public final void b(ryi ryiVar) {
        ((hys) this.b).v(ryiVar);
    }

    @Override // defpackage.ko, defpackage.pq30
    public final void f0() {
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdClicked.");
        try {
            ((zi40) hysVar.c).c();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ko
    public final void g() {
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdLoaded.");
        try {
            ((zi40) hysVar.c).B();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ko
    public final void i() {
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdOpened.");
        try {
            ((zi40) hysVar.c).h3();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.dn1
    public final void y(String str, String str2) {
        hys hysVar = (hys) this.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAppEvent.");
        try {
            ((zi40) hysVar.c).t3(str, str2);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }
}
