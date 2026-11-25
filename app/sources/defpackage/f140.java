package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f140 extends d840 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ oi40 d;
    public final /* synthetic */ n640 e;

    public f140(n640 n640Var, Context context, String str, oi40 oi40Var) {
        this.b = context;
        this.c = str;
        this.d = oi40Var;
        this.e = n640Var;
    }

    @Override // defpackage.d840
    public final Object a() {
        n640.T(this.b, "native_ad");
        return new bs50();
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.S2(new ngn(this.b), this.c, this.d, 250505300);
    }

    @Override // defpackage.d840
    public final Object c() {
        jm40 jm40Var;
        Context context = this.b;
        xa40.a(context);
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.oa)).booleanValue();
        oi40 oi40Var = this.d;
        String str = this.c;
        n640 n640Var = this.e;
        if (!zBooleanValue) {
            me40 me40Var = (me40) n640Var.d;
            try {
                ngn ngnVar = new ngn(context);
                jm40 jm40Var2 = (jm40) me40Var.l(context);
                Parcel parcelL0 = jm40Var2.l0();
                m540.e(parcelL0, ngnVar);
                parcelL0.writeString(str);
                m540.e(parcelL0, oi40Var);
                parcelL0.writeInt(250505300);
                Parcel parcelI1 = jm40Var2.i1(1, parcelL0);
                IBinder strongBinder = parcelI1.readStrongBinder();
                parcelI1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface instanceof ul40 ? (ul40) iInterfaceQueryLocalInterface : new kk40(strongBinder);
            } catch (RemoteException e) {
                e = e;
                zvz.X("Could not create remote builder for AdLoader.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e2) {
                e = e2;
                zvz.X("Could not create remote builder for AdLoader.", e);
                return null;
            }
        }
        try {
            ngn ngnVar2 = new ngn(context);
            try {
                IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl");
                if (iBinderB == null) {
                    jm40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    jm40Var = iInterfaceQueryLocalInterface2 instanceof jm40 ? (jm40) iInterfaceQueryLocalInterface2 : new jm40(iBinderB);
                }
                Parcel parcelL1 = jm40Var.l0();
                m540.e(parcelL1, ngnVar2);
                parcelL1.writeString(str);
                m540.e(parcelL1, oi40Var);
                parcelL1.writeInt(250505300);
                Parcel parcelI2 = jm40Var.i1(1, parcelL1);
                IBinder strongBinder2 = parcelI2.readStrongBinder();
                parcelI2.recycle();
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface3 instanceof ul40 ? (ul40) iInterfaceQueryLocalInterface3 : new kk40(strongBinder2);
            } catch (Exception e3) {
                throw new zzr(e3);
            }
        } catch (RemoteException e4) {
            e = e4;
            wl40 wl40VarE = vl40.e(context);
            n640Var.getClass();
            wl40VarE.c("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (zzr e5) {
            e = e5;
            wl40 wl40VarE2 = vl40.e(context);
            n640Var.getClass();
            wl40VarE2.c("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (NullPointerException e6) {
            e = e6;
            wl40 wl40VarE3 = vl40.e(context);
            n640Var.getClass();
            wl40VarE3.c("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        }
    }
}
