package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class pn40 extends l540 implements qn40 {
    public pn40() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            f();
        } else if (i == 2) {
            int i2 = parcel.readInt();
            m540.b(parcel);
            v(i2);
        } else {
            if (i != 3) {
                return false;
            }
            zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
            m540.b(parcel);
            l(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
