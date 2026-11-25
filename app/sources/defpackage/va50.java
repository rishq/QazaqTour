package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class va50 extends gq30 implements w950 {
    public va50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", (byte) 3);
    }

    @Override // defpackage.w950
    public final void K1(long j, Bundle bundle, String str, String str2) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.c(parcelG0, bundle);
        parcelG0.writeLong(j);
        U2(1, parcelG0);
    }

    @Override // defpackage.w950
    public final int b() {
        Parcel parcelD2 = d2(2, g0());
        int i = parcelD2.readInt();
        parcelD2.recycle();
        return i;
    }
}
