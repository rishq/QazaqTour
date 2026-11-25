package defpackage;

import android.os.Parcel;
import com.google.android.gms.internal.location.zzk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vy60 extends dn30 implements b070 {
    public vy60() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 3);
    }

    @Override // defpackage.dn30
    public final boolean d2(int i, Parcel parcel) {
        if (i == 1) {
            zzk zzkVar = (zzk) rq40.a(parcel, zzk.CREATOR);
            rq40.c(parcel);
            d1(zzkVar);
            return true;
        }
        if (i != 2) {
            return false;
        }
        rq40.c(parcel);
        c();
        return true;
    }
}
