package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yi40 extends l540 implements zi40 {
    public yi40() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zi40 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zi40 ? (zi40) iInterfaceQueryLocalInterface : new xi40(iBinder);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        gn40 fn40Var;
        switch (i) {
            case 1:
                c();
                break;
            case 2:
                d();
                break;
            case 3:
                int i2 = parcel.readInt();
                m540.b(parcel);
                y(i2);
                break;
            case 4:
                d0();
                break;
            case 5:
                h3();
                break;
            case 6:
                B();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                m540.b(parcel);
                break;
            case 8:
                e0();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                m540.b(parcel);
                t3(string, string2);
                break;
            case 10:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                }
                parcel.readString();
                m540.b(parcel);
                break;
            case 11:
                D();
                break;
            case 12:
                parcel.readString();
                m540.b(parcel);
                break;
            case 13:
                M();
                break;
            case 14:
                zzbvb zzbvbVar = (zzbvb) m540.a(parcel, zzbvb.CREATOR);
                m540.b(parcel);
                O0(zzbvbVar);
                break;
            case 15:
                x();
                break;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    fn40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    fn40Var = iInterfaceQueryLocalInterface instanceof gn40 ? (gn40) iInterfaceQueryLocalInterface : new fn40(strongBinder3);
                }
                m540.b(parcel);
                w2(fn40Var);
                break;
            case 17:
                int i3 = parcel.readInt();
                m540.b(parcel);
                I1(i3);
                break;
            case 18:
                X();
                break;
            case 19:
                m540.b(parcel);
                break;
            case 20:
                x0();
                break;
            case 21:
                String string3 = parcel.readString();
                m540.b(parcel);
                y0(string3);
                break;
            case 22:
                int i4 = parcel.readInt();
                String string4 = parcel.readString();
                m540.b(parcel);
                B0(i4, string4);
                break;
            case 23:
                zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
                m540.b(parcel);
                E0(zzeVar);
                break;
            case 24:
                zze zzeVar2 = (zze) m540.a(parcel, zze.CREATOR);
                m540.b(parcel);
                r1(zzeVar2);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                C();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
