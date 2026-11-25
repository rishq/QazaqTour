package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ud40 extends wm30 implements vd40 {
    public ud40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd", (byte) 3);
    }

    @Override // defpackage.vd40
    public final boolean S(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        Parcel parcelI1 = i1(17, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.vd40
    public final boolean c0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        Parcel parcelI1 = i1(10, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.vd40
    public final String e() {
        Parcel parcelI1 = i1(4, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.vd40
    public final h7g h() {
        return n830.d(i1(9, l0()));
    }
}
