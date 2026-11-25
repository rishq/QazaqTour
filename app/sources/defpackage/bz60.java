package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bz60 extends gq30 {
    public bz60(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 0);
    }

    public final h7g E3(ngn ngnVar, String str, int i) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(i);
        return n830.d(l0(2, parcelE1));
    }

    public final int a4(ngn ngnVar, String str, boolean z) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(z ? 1 : 0);
        Parcel parcelL0 = l0(3, parcelE1);
        int i = parcelL0.readInt();
        parcelL0.recycle();
        return i;
    }

    public final h7g b4(ngn ngnVar, String str, int i) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(i);
        return n830.d(l0(4, parcelE1));
    }

    public final int c4(ngn ngnVar, String str, boolean z) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(z ? 1 : 0);
        Parcel parcelL0 = l0(5, parcelE1);
        int i = parcelL0.readInt();
        parcelL0.recycle();
        return i;
    }

    public final int d4() {
        Parcel parcelL0 = l0(6, E1());
        int i = parcelL0.readInt();
        parcelL0.recycle();
        return i;
    }

    public final h7g e4(ngn ngnVar, String str, boolean z, long j) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(z ? 1 : 0);
        parcelE1.writeLong(j);
        return n830.d(l0(7, parcelE1));
    }

    public final h7g f4(ngn ngnVar, String str, int i, ngn ngnVar2) {
        Parcel parcelE1 = E1();
        pq40.b(parcelE1, ngnVar);
        parcelE1.writeString(str);
        parcelE1.writeInt(i);
        pq40.b(parcelE1, ngnVar2);
        return n830.d(l0(8, parcelE1));
    }
}
