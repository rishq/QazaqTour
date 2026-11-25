package defpackage;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wm40 extends l540 implements dn40 {
    public wm40() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                g1(h7gVarN3);
                break;
            case 2:
                ngn.n3(parcel.readStrongBinder());
                parcel.readInt();
                m540.b(parcel);
                z2();
                break;
            case 3:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Y2(h7gVarN4);
                break;
            case 4:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                l3(h7gVarN5);
                break;
            case 5:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                b2(h7gVarN6);
                break;
            case 6:
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                L3(h7gVarN7);
                break;
            case 7:
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                zzbvb zzbvbVar = (zzbvb) m540.a(parcel, zzbvb.CREATOR);
                m540.b(parcel);
                B3(h7gVarN8, zzbvbVar);
                break;
            case 8:
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                zze(h7gVarN9);
                break;
            case 9:
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                int i2 = parcel.readInt();
                m540.b(parcel);
                m3(h7gVarN10, i2);
                break;
            case 10:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                s1();
                break;
            case 11:
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                S1(h7gVarN11);
                break;
            case 12:
                m540.b(parcel);
                break;
            case 13:
                h7g h7gVarN12 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                N(h7gVarN12);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
