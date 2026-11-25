package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class fl40 extends l540 implements gl40 {
    public static final /* synthetic */ int b = 0;

    public fl40() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                u1(bundle);
                parcel2.writeNoException();
                return true;
            case 2:
                parcel2.writeNoException();
                return true;
            case 3:
                Q();
                parcel2.writeNoException();
                return true;
            case 4:
                L();
                parcel2.writeNoException();
                return true;
            case 5:
                B();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle2 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                j3(bundle2);
                parcel2.writeNoException();
                m540.d(parcel2, bundle2);
                return true;
            case 7:
                C();
                parcel2.writeNoException();
                return true;
            case 8:
                e0();
                parcel2.writeNoException();
                return true;
            case 9:
                x();
                parcel2.writeNoException();
                return true;
            case 10:
                e();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean zT1 = T1();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zT1 ? 1 : 0);
                return true;
            case 12:
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                Intent intent = (Intent) m540.a(parcel, Intent.CREATOR);
                m540.b(parcel);
                J2(i2, i3, intent);
                parcel2.writeNoException();
                return true;
            case 13:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                R0(h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 14:
                X();
                parcel2.writeNoException();
                return true;
            case 15:
                int i4 = parcel.readInt();
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                m540.b(parcel);
                f1(i4, strArrCreateStringArray, iArrCreateIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
