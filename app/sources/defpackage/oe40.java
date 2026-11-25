package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oe40 extends l540 implements ee40 {
    public final /* synthetic */ hys b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe40(hys hysVar) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
        this.b = hysVar;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        vd40 ud40Var;
        if (i != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            ud40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
            ud40Var = iInterfaceQueryLocalInterface instanceof vd40 ? (vd40) iInterfaceQueryLocalInterface : new ud40(strongBinder);
        }
        m540.b(parcel);
        b3(ud40Var);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ee40
    public final void b3(vd40 vd40Var) {
        vo30 vo30Var;
        String strE;
        hys hysVar = this.b;
        lyg lygVar = (lyg) hysVar.c;
        synchronized (hysVar) {
            vo30Var = (vo30) hysVar.e;
            if (vo30Var == null) {
                vo30Var = new vo30(vd40Var);
                hysVar.e = vo30Var;
            }
        }
        hys hysVar2 = (hys) ((itk) lygVar.d);
        hysVar2.getClass();
        cn1.t("#008 Must be called on the main UI thread.");
        try {
            strE = ((vd40) vo30Var.c).e();
        } catch (RemoteException e) {
            zvz.U("", e);
            strE = null;
        }
        zvz.R("Adapter called onAdLoaded with template id ".concat(String.valueOf(strE)));
        hysVar2.e = vo30Var;
        try {
            ((zi40) hysVar2.c).B();
        } catch (RemoteException e2) {
            zvz.Y("#007 Could not call remote method.", e2);
        }
    }
}
