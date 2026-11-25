package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xa50 extends wm30 implements ac50 {
    public xa50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester", (byte) 3);
    }

    @Override // defpackage.ac50
    public final void b1(String str, h7g h7gVar, h7g h7gVar2) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, h7gVar2);
        E1(1, parcelL0);
    }
}
