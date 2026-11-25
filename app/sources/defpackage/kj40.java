package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kj40 extends l540 implements ak40 {
    public kj40() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zzm zzmVar = (zzm) m540.a(parcel, zzm.CREATOR);
            m540.b(parcel);
            q2(zzmVar);
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            String strC = c();
            parcel2.writeNoException();
            parcel2.writeString(strC);
            return true;
        }
        if (i == 3) {
            boolean zE = e();
            parcel2.writeNoException();
            ClassLoader classLoader = m540.a;
            parcel2.writeInt(zE ? 1 : 0);
            return true;
        }
        if (i == 4) {
            String strD = d();
            parcel2.writeNoException();
            parcel2.writeString(strD);
            return true;
        }
        if (i != 5) {
            return false;
        }
        zzm zzmVar2 = (zzm) m540.a(parcel, zzm.CREATOR);
        int i2 = parcel.readInt();
        m540.b(parcel);
        n2(zzmVar2, i2);
        parcel2.writeNoException();
        return true;
    }
}
