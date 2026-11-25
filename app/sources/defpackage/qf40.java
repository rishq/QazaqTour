package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qf40 extends l540 implements eg40 {
    public qf40() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                k();
                break;
            case 2:
                int i2 = parcel.readInt();
                m540.b(parcel);
                v(i2);
                break;
            case 3:
                break;
            case 4:
                e();
                break;
            case 5:
                j();
                break;
            case 6:
                p();
                break;
            case 7:
                f();
                break;
            case 8:
                zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
                m540.b(parcel);
                l(zzeVar);
                break;
            case 9:
                a();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
