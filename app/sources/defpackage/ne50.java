package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ne50 extends wm30 implements zf50 {
    public ne50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController", (byte) 3);
    }

    @Override // defpackage.zf50
    public final void Y0(kg50 kg50Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, kg50Var);
        E1(8, parcelL0);
    }

    @Override // defpackage.zf50
    public final float c() {
        throw null;
    }

    @Override // defpackage.zf50
    public final float d() {
        throw null;
    }

    @Override // defpackage.zf50
    public final kg50 e() {
        kg50 kg50Var;
        Parcel parcelI1 = i1(11, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            kg50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            kg50Var = iInterfaceQueryLocalInterface instanceof kg50 ? (kg50) iInterfaceQueryLocalInterface : new kg50(strongBinder);
        }
        parcelI1.recycle();
        return kg50Var;
    }

    @Override // defpackage.zf50
    public final float f() {
        throw null;
    }
}
