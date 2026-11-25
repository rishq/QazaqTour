package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ve40 extends l540 implements ie40 {
    public final /* synthetic */ byte b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve40(Object obj, byte b) {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.ie40
    public final void T3(le40 le40Var) {
        String strQ;
        String strU;
        String strS;
        String strR;
        Double dValueOf;
        String strJ;
        String strA;
        switch (this.b) {
            case 0:
                f2w f2wVar = new f2w(le40Var);
                lyg lygVar = (lyg) this.c;
                lygVar.getClass();
                rq30 rq30Var = new rq30();
                rq30Var.l = new Bundle();
                le40 le40Var2 = (le40) f2wVar.c;
                Object objE3 = null;
                try {
                    strQ = le40Var2.q();
                } catch (RemoteException e) {
                    zvz.U("", e);
                    strQ = null;
                }
                rq30Var.a = strQ;
                rq30Var.b = (ArrayList) f2wVar.d;
                try {
                    strU = le40Var2.u();
                } catch (RemoteException e2) {
                    zvz.U("", e2);
                    strU = null;
                }
                rq30Var.c = strU;
                rq30Var.d = (id40) f2wVar.e;
                try {
                    strS = le40Var2.s();
                } catch (RemoteException e3) {
                    zvz.U("", e3);
                    strS = null;
                }
                rq30Var.e = strS;
                try {
                    strR = le40Var2.r();
                } catch (RemoteException e4) {
                    zvz.U("", e4);
                    strR = null;
                }
                rq30Var.f = strR;
                try {
                    double dC = le40Var2.c();
                    dValueOf = dC != -1.0d ? Double.valueOf(dC) : null;
                } catch (RemoteException e5) {
                    zvz.U("", e5);
                }
                rq30Var.g = dValueOf;
                try {
                    strJ = le40Var2.J();
                } catch (RemoteException e6) {
                    zvz.U("", e6);
                    strJ = null;
                }
                rq30Var.h = strJ;
                try {
                    strA = le40Var2.A();
                } catch (RemoteException e7) {
                    zvz.U("", e7);
                    strA = null;
                }
                rq30Var.i = strA;
                try {
                    h7g h7gVarM = le40Var2.m();
                    if (h7gVarM != null) {
                        objE3 = ngn.E3(h7gVarM);
                    }
                } catch (RemoteException e8) {
                    zvz.U("", e8);
                }
                rq30Var.k = objE3;
                rq30Var.m = true;
                rq30Var.n = true;
                xg20 xg20Var = (xg20) f2wVar.f;
                try {
                    if (le40Var2.h() != null) {
                        xg20Var.a(le40Var2.h());
                    }
                } catch (RemoteException e9) {
                    zvz.U("Exception occurred while getting video controller", e9);
                }
                rq30Var.j = xg20Var;
                itk itkVar = (itk) lygVar.d;
                AbstractAdViewAdapter abstractAdViewAdapter = (AbstractAdViewAdapter) lygVar.c;
                hys hysVar = (hys) itkVar;
                hysVar.getClass();
                cn1.t("#008 Must be called on the main UI thread.");
                zvz.R("Adapter called onAdLoaded.");
                hysVar.d = rq30Var;
                if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
                    Object obj = new Object();
                    new fj40();
                    synchronized (obj) {
                    }
                }
                try {
                    ((zi40) hysVar.c).B();
                    return;
                } catch (RemoteException e10) {
                    zvz.Y("#007 Could not call remote method.", e10);
                    return;
                }
            default:
                tk40 tk40Var = new tk40(le40Var);
                mxt mxtVar = (mxt) this.c;
                ((oc50) mxtVar.b).b4((String) mxtVar.c, (String) mxtVar.d, tk40Var);
                return;
        }
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        le40 ke40Var;
        if (i != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            ke40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
            ke40Var = iInterfaceQueryLocalInterface instanceof le40 ? (le40) iInterfaceQueryLocalInterface : new ke40(strongBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd", (byte) 3);
        }
        m540.b(parcel);
        T3(ke40Var);
        parcel2.writeNoException();
        return true;
    }
}
