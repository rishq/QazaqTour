package defpackage;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gd40 extends wm30 implements hd40 {
    public gd40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage", (byte) 3);
    }

    @Override // defpackage.hd40
    public final Uri c() {
        Parcel parcelI1 = i1(2, l0());
        Uri uri = (Uri) m540.a(parcelI1, Uri.CREATOR);
        parcelI1.recycle();
        return uri;
    }

    @Override // defpackage.hd40
    public final h7g d() {
        return n830.d(i1(1, l0()));
    }

    @Override // defpackage.hd40
    public final double g() {
        Parcel parcelI1 = i1(3, l0());
        double d = parcelI1.readDouble();
        parcelI1.recycle();
        return d;
    }

    @Override // defpackage.hd40
    public final int i() {
        Parcel parcelI1 = i1(5, l0());
        int i = parcelI1.readInt();
        parcelI1.recycle();
        return i;
    }

    @Override // defpackage.hd40
    public final int k() {
        Parcel parcelI1 = i1(4, l0());
        int i = parcelI1.readInt();
        parcelI1.recycle();
        return i;
    }
}
