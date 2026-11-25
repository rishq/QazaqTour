package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class pd40 extends l540 implements qd40 {
    public static final /* synthetic */ int b = 0;

    public pd40() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        fd40 ed40Var;
        switch (i) {
            case 1:
                String string = parcel.readString();
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                A1(string, h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 2:
                String string2 = parcel.readString();
                m540.b(parcel);
                h7g h7gVarZ = z(string2);
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarZ);
                return true;
            case 3:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Z1(h7gVarN4);
                parcel2.writeNoException();
                return true;
            case 4:
                p();
                parcel2.writeNoException();
                return true;
            case 5:
                ngn.n3(parcel.readStrongBinder());
                parcel.readInt();
                m540.b(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                L0(h7gVarN5);
                parcel2.writeNoException();
                return true;
            case 7:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                l2(h7gVarN6);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    ed40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    ed40Var = iInterfaceQueryLocalInterface instanceof fd40 ? (fd40) iInterfaceQueryLocalInterface : new ed40(strongBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent", (byte) 3);
                }
                m540.b(parcel);
                u0(ed40Var);
                parcel2.writeNoException();
                return true;
            case 9:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                w0(h7gVarN7);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
