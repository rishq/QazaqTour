package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ln40 extends l540 implements mn40 {
    public ln40() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        gn40 fn40Var;
        switch (i) {
            case 1:
                j();
                break;
            case 2:
                f();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    fn40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    fn40Var = iInterfaceQueryLocalInterface instanceof gn40 ? (gn40) iInterfaceQueryLocalInterface : new fn40(strongBinder);
                }
                m540.b(parcel);
                J0(fn40Var);
                break;
            case 4:
                int i2 = parcel.readInt();
                m540.b(parcel);
                V(i2);
                break;
            case 5:
                zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
                m540.b(parcel);
                R1(zzeVar);
                break;
            case 6:
                d();
                break;
            case 7:
                c();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
