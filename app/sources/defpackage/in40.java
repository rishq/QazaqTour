package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.zzbvw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class in40 extends l540 implements jn40 {
    public static final /* synthetic */ int b = 0;

    public in40() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        qn40 on40Var = null;
        qn40 on40Var2 = null;
        l850 l850Var = null;
        rn40 rn40Var = null;
        mn40 kn40Var = null;
        switch (i) {
            case 1:
                zzm zzmVar = (zzm) m540.a(parcel, zzm.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    on40Var = iInterfaceQueryLocalInterface instanceof qn40 ? (qn40) iInterfaceQueryLocalInterface : new on40(strongBinder);
                }
                m540.b(parcel);
                V3(zzmVar, on40Var);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    kn40Var = iInterfaceQueryLocalInterface2 instanceof mn40 ? (mn40) iInterfaceQueryLocalInterface2 : new kn40(strongBinder2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback", (byte) 3);
                }
                m540.b(parcel);
                X2(kn40Var);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zU = u();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zU ? 1 : 0);
                return true;
            case 4:
                String strC = c();
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 5:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                q0(h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    rn40Var = iInterfaceQueryLocalInterface3 instanceof rn40 ? (rn40) iInterfaceQueryLocalInterface3 : new rn40(strongBinder3, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener", (byte) 3);
                }
                m540.b(parcel);
                W0(rn40Var);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbvw zzbvwVar = (zzbvw) m540.a(parcel, zzbvw.CREATOR);
                m540.b(parcel);
                x1(zzbvwVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    l850Var = iInterfaceQueryLocalInterface4 instanceof l850 ? (l850) iInterfaceQueryLocalInterface4 : new l850(strongBinder4, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener", (byte) 3);
                }
                m540.b(parcel);
                H2(l850Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleG = g();
                parcel2.writeNoException();
                m540.d(parcel2, bundleG);
                return true;
            case 10:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                ClassLoader classLoader2 = m540.a;
                boolean z = parcel.readInt() != 0;
                m540.b(parcel);
                I2(h7gVarN4, z);
                parcel2.writeNoException();
                return true;
            case 11:
                gn40 gn40VarK = k();
                parcel2.writeNoException();
                m540.e(parcel2, gn40VarK);
                return true;
            case 12:
                vd50 vd50VarI = i();
                parcel2.writeNoException();
                m540.e(parcel2, vd50VarI);
                return true;
            case 13:
                na50 na50VarB4 = ix50.b4(parcel.readStrongBinder());
                m540.b(parcel);
                v1(na50VarB4);
                parcel2.writeNoException();
                return true;
            case 14:
                zzm zzmVar2 = (zzm) m540.a(parcel, zzm.CREATOR);
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    on40Var2 = iInterfaceQueryLocalInterface5 instanceof qn40 ? (qn40) iInterfaceQueryLocalInterface5 : new on40(strongBinder5);
                }
                m540.b(parcel);
                r2(zzmVar2, on40Var2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                t1(zF);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
