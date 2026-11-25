package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class la50 extends gq30 implements q950 {
    public la50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", (byte) 3);
    }

    @Override // defpackage.q950
    public final void j0(Bundle bundle) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, bundle);
        U2(1, parcelG0);
    }
}
