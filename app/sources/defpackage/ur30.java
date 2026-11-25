package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ur30 extends d840 {
    public final /* synthetic */ AdActivity b;
    public final /* synthetic */ n640 c;

    public ur30(n640 n640Var, AdActivity adActivity) {
        this.b = adActivity;
        this.c = n640Var;
    }

    @Override // defpackage.d840
    public final /* bridge */ /* synthetic */ Object a() {
        n640.T(this.b, "ad_overlay");
        return null;
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.N(new ngn(this.b));
    }

    @Override // defpackage.d840
    public final Object c() {
        IInterface hl40Var;
        AdActivity adActivity = this.b;
        xa40.a(adActivity);
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.oa)).booleanValue();
        n640 n640Var = this.c;
        if (!zBooleanValue) {
            me40 me40Var = (me40) n640Var.f;
            try {
                ngn ngnVar = new ngn(adActivity);
                hl40 hl40Var2 = (hl40) ((jl40) me40Var.l(adActivity));
                Parcel parcelL0 = hl40Var2.l0();
                m540.e(parcelL0, ngnVar);
                Parcel parcelI1 = hl40Var2.i1(1, parcelL0);
                IBinder strongBinder = parcelI1.readStrongBinder();
                parcelI1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return iInterfaceQueryLocalInterface instanceof gl40 ? (gl40) iInterfaceQueryLocalInterface : new el40(strongBinder);
            } catch (RemoteException e) {
                zvz.X("Could not create remote AdOverlay.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e2) {
                zvz.X("Could not create remote AdOverlay.", e2);
                return null;
            }
        }
        try {
            ngn ngnVar2 = new ngn(adActivity);
            try {
                IBinder iBinderB = zs40.d(adActivity).b("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl");
                int i = il40.b;
                if (iBinderB == null) {
                    hl40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                    hl40Var = iInterfaceQueryLocalInterface2 instanceof jl40 ? (jl40) iInterfaceQueryLocalInterface2 : new hl40(iBinderB);
                }
                hl40 hl40Var3 = (hl40) hl40Var;
                Parcel parcelL1 = hl40Var3.l0();
                m540.e(parcelL1, ngnVar2);
                Parcel parcelI2 = hl40Var3.i1(1, parcelL1);
                IBinder strongBinder2 = parcelI2.readStrongBinder();
                parcelI2.recycle();
                int i2 = fl40.b;
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return iInterfaceQueryLocalInterface3 instanceof gl40 ? (gl40) iInterfaceQueryLocalInterface3 : new el40(strongBinder2);
            } catch (Exception e3) {
                throw new zzr(e3);
            }
        } catch (RemoteException | zzr | NullPointerException e4) {
            wl40 wl40VarE = vl40.e(adActivity.getApplicationContext());
            n640Var.getClass();
            wl40VarE.c("ClientApiBroker.createAdOverlay", e4);
            return null;
        }
    }
}
