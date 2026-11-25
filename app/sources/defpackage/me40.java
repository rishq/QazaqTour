package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class me40 extends o7 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ me40(String str, byte b) {
        super(str);
        this.c = b;
    }

    public mo40 E(Context context, zzr zzrVar, String str, ui40 ui40Var, int i) {
        ip40 ip40Var;
        xa40.a(context);
        if (((Boolean) qb40.d.c.a(xa40.oa)).booleanValue()) {
            try {
                ngn ngnVar = new ngn(context);
                try {
                    IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.ChimeraAdManagerCreatorImpl");
                    if (iBinderB == null) {
                        ip40Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                        ip40Var = iInterfaceQueryLocalInterface instanceof ip40 ? (ip40) iInterfaceQueryLocalInterface : new ip40(iBinderB);
                    }
                    IBinder iBinderE3 = ip40Var.E3(ngnVar, zzrVar, str, ui40Var, i);
                    if (iBinderE3 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = iBinderE3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                        return iInterfaceQueryLocalInterface2 instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface2 : new xm40(iBinderE3);
                    }
                } catch (Exception e) {
                    throw new com.google.android.gms.ads.internal.util.client.zzr(e);
                }
            } catch (RemoteException e2) {
                e = e2;
                Exception exc = e;
                vl40.e(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc);
                zvz.Y("#007 Could not call remote method.", exc);
                return null;
            } catch (com.google.android.gms.ads.internal.util.client.zzr e3) {
                e = e3;
                Exception exc2 = e;
                vl40.e(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc2);
                zvz.Y("#007 Could not call remote method.", exc2);
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                Exception exc3 = e;
                vl40.e(context).c("AdManagerCreator.newAdManagerByDynamiteLoader", exc3);
                zvz.Y("#007 Could not call remote method.", exc3);
                return null;
            }
        } else {
            try {
                IBinder iBinderE4 = ((ip40) l(context)).E3(new ngn(context), zzrVar, str, ui40Var, i);
                if (iBinderE4 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = iBinderE4.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    return iInterfaceQueryLocalInterface3 instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface3 : new xm40(iBinderE4);
                }
            } catch (RemoteException e5) {
                e = e5;
                zvz.S("Could not create remote AdManager.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e6) {
                e = e6;
                zvz.S("Could not create remote AdManager.", e);
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.o7
    public final /* synthetic */ Object k(IBinder iBinder) {
        switch (this.c) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                return iInterfaceQueryLocalInterface instanceof td40 ? (td40) iInterfaceQueryLocalInterface : new rd40(iBinder);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                return iInterfaceQueryLocalInterface2 instanceof jl40 ? (jl40) iInterfaceQueryLocalInterface2 : new hl40(iBinder);
            case 2:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                return iInterfaceQueryLocalInterface3 instanceof jm40 ? (jm40) iInterfaceQueryLocalInterface3 : new jm40(iBinder);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface4 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                return iInterfaceQueryLocalInterface4 instanceof ip40 ? (ip40) iInterfaceQueryLocalInterface4 : new ip40(iBinder);
        }
    }
}
