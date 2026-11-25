package defpackage;

import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xx40 extends l540 implements r640 {
    public final wx40 b;
    public final mo40 c;
    public final sn50 d;
    public boolean e;
    public final pa50 f;

    public xx40(wx40 wx40Var, mo40 mo40Var, sn50 sn50Var, pa50 pa50Var) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        this.e = ((Boolean) qb40.d.c.a(xa40.I0)).booleanValue();
        this.b = wx40Var;
        this.c = mo40Var;
        this.d = sn50Var;
        this.f = pa50Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        w640 v640Var;
        switch (i) {
            case 2:
                parcel2.writeNoException();
                m540.e(parcel2, this.c);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                }
                m540.b(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    v640Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    v640Var = iInterfaceQueryLocalInterface instanceof w640 ? (w640) iInterfaceQueryLocalInterface : new v640(strongBinder2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback", (byte) 3);
                }
                m540.b(parcel);
                c2(h7gVarN3, v640Var);
                parcel2.writeNoException();
                return true;
            case 5:
                vd50 vd50VarD = d();
                parcel2.writeNoException();
                m540.e(parcel2, vd50VarD);
                return true;
            case 6:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                this.e = zF;
                parcel2.writeNoException();
                return true;
            case 7:
                na50 na50VarB4 = ix50.b4(parcel.readStrongBinder());
                m540.b(parcel);
                cn1.t("setOnPaidEventListener must be called on the main UI thread.");
                sn50 sn50Var = this.d;
                if (sn50Var != null) {
                    try {
                        if (!na50VarB4.d()) {
                            this.f.b();
                        }
                    } catch (RemoteException e) {
                        zvz.S("Error in making CSI ping for reporting paid event callback", e);
                    }
                    sn50Var.h.set(na50VarB4);
                    break;
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.r640
    public final void c2(h7g h7gVar, w640 w640Var) {
        try {
            this.d.e.set(w640Var);
            this.b.c((Activity) ngn.E3(h7gVar), this.e);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.r640
    public final vd50 d() {
        if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue()) {
            return this.b.f;
        }
        return null;
    }
}
