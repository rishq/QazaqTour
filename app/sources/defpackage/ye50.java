package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ye50 extends l540 implements zf50 {
    public ye50() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static zf50 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof zf50 ? (zf50) iInterfaceQueryLocalInterface : new ne50(iBinder);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        kg50 kg50Var;
        switch (i) {
            case 1:
                T();
                parcel2.writeNoException();
                return true;
            case 2:
                a();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                F2(zF);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zQ = q();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zQ ? 1 : 0);
                return true;
            case 5:
                int iH = h();
                parcel2.writeNoException();
                parcel2.writeInt(iH);
                return true;
            case 6:
                float f = f();
                parcel2.writeNoException();
                parcel2.writeFloat(f);
                return true;
            case 7:
                float fD = d();
                parcel2.writeNoException();
                parcel2.writeFloat(fD);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    kg50Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    kg50Var = iInterfaceQueryLocalInterface instanceof kg50 ? (kg50) iInterfaceQueryLocalInterface : new kg50(strongBinder);
                }
                m540.b(parcel);
                Y0(kg50Var);
                parcel2.writeNoException();
                return true;
            case 9:
                float fC = c();
                parcel2.writeNoException();
                parcel2.writeFloat(fC);
                return true;
            case 10:
                boolean zS = s();
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(zS ? 1 : 0);
                return true;
            case 11:
                kg50 kg50VarE = e();
                parcel2.writeNoException();
                m540.e(parcel2, kg50VarE);
                return true;
            case 12:
                boolean zU = u();
                parcel2.writeNoException();
                ClassLoader classLoader3 = m540.a;
                parcel2.writeInt(zU ? 1 : 0);
                return true;
            case 13:
                d0();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
