package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ne40 extends l540 implements ce40 {
    public final /* synthetic */ hys b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne40(hys hysVar) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
        this.b = hysVar;
    }

    @Override // defpackage.ce40
    public final void Z0(vd40 vd40Var, String str) {
        vo30 vo30Var;
        hys hysVar = this.b;
        lyg lygVar = (lyg) hysVar.d;
        if (lygVar == null) {
            return;
        }
        synchronized (hysVar) {
            vo30Var = (vo30) hysVar.e;
            if (vo30Var == null) {
                vo30Var = new vo30(vd40Var);
                hysVar.e = vo30Var;
            }
        }
        hys hysVar2 = (hys) ((itk) lygVar.d);
        hysVar2.getClass();
        try {
            ((zi40) hysVar2.c).K3((vd40) vo30Var.c, str);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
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
        String string = parcel.readString();
        m540.b(parcel);
        Z0(ud40Var, string);
        parcel2.writeNoException();
        return true;
    }
}
