package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x440 extends d840 {
    public final /* synthetic */ lll b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ n640 e;

    public x440(n640 n640Var, lll lllVar, FrameLayout frameLayout, Context context) {
        this.b = lllVar;
        this.c = frameLayout;
        this.d = context;
        this.e = n640Var;
    }

    @Override // defpackage.d840
    public final Object a() {
        n640.T(this.d, "native_ad_view_delegate");
        return new tu50();
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.J1(new ngn(this.b), new ngn(this.c));
    }

    @Override // defpackage.d840
    public final Object c() {
        IInterface rd40Var;
        Context context = this.d;
        xa40.a(context);
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.oa)).booleanValue();
        FrameLayout frameLayout = this.c;
        lll lllVar = this.b;
        n640 n640Var = this.e;
        if (!zBooleanValue) {
            me40 me40Var = (me40) n640Var.e;
            try {
                ngn ngnVar = new ngn(context);
                ngn ngnVar2 = new ngn(lllVar);
                ngn ngnVar3 = new ngn(frameLayout);
                rd40 rd40Var2 = (rd40) ((td40) me40Var.l(context));
                Parcel parcelL0 = rd40Var2.l0();
                m540.e(parcelL0, ngnVar);
                m540.e(parcelL0, ngnVar2);
                m540.e(parcelL0, ngnVar3);
                parcelL0.writeInt(250505300);
                Parcel parcelI1 = rd40Var2.i1(1, parcelL0);
                IBinder strongBinder = parcelI1.readStrongBinder();
                parcelI1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return iInterfaceQueryLocalInterface instanceof qd40 ? (qd40) iInterfaceQueryLocalInterface : new od40(strongBinder);
            } catch (RemoteException e) {
                e = e;
                zvz.X("Could not create remote NativeAdViewDelegate.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e2) {
                e = e2;
                zvz.X("Could not create remote NativeAdViewDelegate.", e);
                return null;
            }
        }
        try {
            ngn ngnVar4 = new ngn(context);
            ngn ngnVar5 = new ngn(lllVar);
            ngn ngnVar6 = new ngn(frameLayout);
            try {
                IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl");
                int i = sd40.b;
                if (iBinderB == null) {
                    rd40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                    rd40Var = iInterfaceQueryLocalInterface2 instanceof td40 ? (td40) iInterfaceQueryLocalInterface2 : new rd40(iBinderB);
                }
                rd40 rd40Var3 = (rd40) rd40Var;
                Parcel parcelL1 = rd40Var3.l0();
                m540.e(parcelL1, ngnVar4);
                m540.e(parcelL1, ngnVar5);
                m540.e(parcelL1, ngnVar6);
                parcelL1.writeInt(250505300);
                Parcel parcelI2 = rd40Var3.i1(1, parcelL1);
                IBinder strongBinder2 = parcelI2.readStrongBinder();
                parcelI2.recycle();
                int i2 = pd40.b;
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return iInterfaceQueryLocalInterface3 instanceof qd40 ? (qd40) iInterfaceQueryLocalInterface3 : new od40(strongBinder2);
            } catch (Exception e3) {
                throw new zzr(e3);
            }
        } catch (RemoteException | zzr | NullPointerException e4) {
            wl40 wl40VarE = vl40.e(context);
            n640Var.getClass();
            wl40VarE.c("ClientApiBroker.createNativeAdViewDelegate", e4);
            return null;
        }
    }
}
