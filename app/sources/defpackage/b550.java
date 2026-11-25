package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b550 extends wm30 implements s550 {
    @Override // defpackage.s550
    public final String c() {
        Parcel parcelI1 = i1(1, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.s550
    public final String d() {
        Parcel parcelI1 = i1(2, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }
}
