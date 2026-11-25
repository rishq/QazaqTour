package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j070 extends gq30 {
    public j070(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 0);
    }

    public final h7g E3(ngn ngnVar, String str, int i, ngn ngnVar2) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(i);
        pq40.b(parcelE1, ngnVar2);
        return n830.d(l0(2, parcelE1));
    }

    public final h7g a4(ngn ngnVar, String str, int i, ngn ngnVar2) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(i);
        pq40.b(parcelE1, ngnVar2);
        return n830.d(l0(3, parcelE1));
    }
}
