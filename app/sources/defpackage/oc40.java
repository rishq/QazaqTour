package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oc40 extends l540 implements zz40 {
    public final vp40 b;

    public oc40(vp40 vp40Var) {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        this.b = vp40Var;
    }

    @Override // defpackage.zz40
    public final void O(zze zzeVar) {
        if (this.b != null) {
            zzeVar.getClass();
        }
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
            m540.b(parcel);
            O(zzeVar);
        } else if (i == 2) {
            d();
        } else if (i == 3) {
            p();
        } else if (i != 4 && i != 5) {
            return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.zz40
    public final void d() {
        vp40 vp40Var = this.b;
        if (vp40Var != null) {
            hys hysVar = (hys) ((gtk) vp40Var.c);
            hysVar.getClass();
            cn1.t("#008 Must be called on the main UI thread.");
            zvz.R("Adapter called onAdOpened.");
            try {
                ((zi40) hysVar.c).h3();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // defpackage.zz40
    public final void p() {
        vp40 vp40Var = this.b;
        if (vp40Var != null) {
            hys hysVar = (hys) ((gtk) vp40Var.c);
            hysVar.getClass();
            cn1.t("#008 Must be called on the main UI thread.");
            zvz.R("Adapter called onAdClosed.");
            try {
                ((zi40) hysVar.c).d();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // defpackage.zz40
    public final void c() {
    }

    @Override // defpackage.zz40
    public final void n() {
    }
}
