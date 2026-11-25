package defpackage;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbqv;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hk40 implements y070 {
    public final /* synthetic */ zzbqv b;

    public hk40(zzbqv zzbqvVar) {
        this.b = zzbqvVar;
    }

    @Override // defpackage.y070
    public final void C2() {
        zvz.R("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        zvz.R("AdMobCustomTabsAdapter overlay is closed.");
        hys hysVar = (hys) this.b.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdClosed.");
        try {
            ((zi40) hysVar.c).d();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.y070
    public final void U2() {
        zvz.R("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // defpackage.y070
    public final void i1() {
        zvz.R("Opening AdMobCustomTabsAdapter overlay.");
        hys hysVar = (hys) this.b.b;
        hysVar.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdOpened.");
        try {
            ((zi40) hysVar.c).h3();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.y070
    public final void l0() {
        zvz.R("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // defpackage.y070
    public final void g0() {
    }
}
