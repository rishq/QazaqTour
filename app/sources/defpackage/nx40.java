package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nx40 extends wm30 implements my40 {
    @Override // defpackage.my40
    public final zo40 A0(h7g h7gVar, ui40 ui40Var, int i) {
        zo40 xo40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(14, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i2 = yo40.b;
        if (strongBinder == null) {
            xo40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            xo40Var = iInterfaceQueryLocalInterface instanceof zo40 ? (zo40) iInterfaceQueryLocalInterface : new xo40(strongBinder);
        }
        parcelI1.recycle();
        return xo40Var;
    }

    @Override // defpackage.my40
    public final mo40 F3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        mo40 xm40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(1, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xm40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            xm40Var = iInterfaceQueryLocalInterface instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface : new xm40(strongBinder);
        }
        parcelI1.recycle();
        return xm40Var;
    }

    @Override // defpackage.my40
    public final qd40 J1(h7g h7gVar, h7g h7gVar2) {
        qd40 od40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, h7gVar2);
        Parcel parcelI1 = i1(5, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i = pd40.b;
        if (strongBinder == null) {
            od40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            od40Var = iInterfaceQueryLocalInterface instanceof qd40 ? (qd40) iInterfaceQueryLocalInterface : new od40(strongBinder);
        }
        parcelI1.recycle();
        return od40Var;
    }

    @Override // defpackage.my40
    public final gl40 N(h7g h7gVar) {
        gl40 el40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        Parcel parcelI1 = i1(8, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i = fl40.b;
        if (strongBinder == null) {
            el40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            el40Var = iInterfaceQueryLocalInterface instanceof gl40 ? (gl40) iInterfaceQueryLocalInterface : new el40(strongBinder);
        }
        parcelI1.recycle();
        return el40Var;
    }

    @Override // defpackage.my40
    public final ac50 O3(h7g h7gVar, ui40 ui40Var, int i) {
        ac50 xa50Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(17, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xa50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            xa50Var = iInterfaceQueryLocalInterface instanceof ac50 ? (ac50) iInterfaceQueryLocalInterface : new xa50(strongBinder);
        }
        parcelI1.recycle();
        return xa50Var;
    }

    @Override // defpackage.my40
    public final ul40 S2(h7g h7gVar, String str, ui40 ui40Var, int i) {
        ul40 kk40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(3, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            kk40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            kk40Var = iInterfaceQueryLocalInterface instanceof ul40 ? (ul40) iInterfaceQueryLocalInterface : new kk40(strongBinder);
        }
        parcelI1.recycle();
        return kk40Var;
    }

    @Override // defpackage.my40
    public final jn40 V1(h7g h7gVar, String str, ui40 ui40Var, int i) {
        jn40 hn40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(12, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i2 = in40.b;
        if (strongBinder == null) {
            hn40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            hn40Var = iInterfaceQueryLocalInterface instanceof jn40 ? (jn40) iInterfaceQueryLocalInterface : new hn40(strongBinder);
        }
        parcelI1.recycle();
        return hn40Var;
    }

    @Override // defpackage.my40
    public final mo40 X0(h7g h7gVar, zzr zzrVar, String str, int i) {
        mo40 xm40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        parcelL0.writeString(str);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(10, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xm40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            xm40Var = iInterfaceQueryLocalInterface instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface : new xm40(strongBinder);
        }
        parcelI1.recycle();
        return xm40Var;
    }

    @Override // defpackage.my40
    public final mo40 Y3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        mo40 xm40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(13, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xm40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            xm40Var = iInterfaceQueryLocalInterface instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface : new xm40(strongBinder);
        }
        parcelI1.recycle();
        return xm40Var;
    }

    @Override // defpackage.my40
    public final vk40 j1(h7g h7gVar, ui40 ui40Var, int i) {
        vk40 uk40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(15, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i2 = cg50.i;
        if (strongBinder == null) {
            uk40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            uk40Var = iInterfaceQueryLocalInterface instanceof vk40 ? (vk40) iInterfaceQueryLocalInterface : new uk40(strongBinder);
        }
        parcelI1.recycle();
        return uk40Var;
    }

    @Override // defpackage.my40
    public final mo40 q3(h7g h7gVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        mo40 xm40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(2, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xm40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            xm40Var = iInterfaceQueryLocalInterface instanceof mo40 ? (mo40) iInterfaceQueryLocalInterface : new xm40(strongBinder);
        }
        parcelI1.recycle();
        return xm40Var;
    }
}
