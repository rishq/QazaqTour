package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dj40 extends wm30 implements ej40 {
    public dj40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper", (byte) 3);
    }

    @Override // defpackage.ej40
    public final String A() {
        Parcel parcelI1 = i1(2, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final String E() {
        Parcel parcelI1 = i1(6, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final boolean H() {
        Parcel parcelI1 = i1(17, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ej40
    public final List I() {
        Parcel parcelI1 = i1(3, l0());
        ArrayList arrayList = parcelI1.readArrayList(m540.a);
        parcelI1.recycle();
        return arrayList;
    }

    @Override // defpackage.ej40
    public final String J() {
        Parcel parcelI1 = i1(10, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final void M3(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(20, parcelL0);
    }

    @Override // defpackage.ej40
    public final void Z2(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(22, parcelL0);
    }

    @Override // defpackage.ej40
    public final dd40 a() {
        Parcel parcelI1 = i1(12, l0());
        dd40 dd40VarB4 = cd40.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return dd40VarB4;
    }

    @Override // defpackage.ej40
    public final double c() {
        Parcel parcelI1 = i1(8, l0());
        double d = parcelI1.readDouble();
        parcelI1.recycle();
        return d;
    }

    @Override // defpackage.ej40
    public final float d() {
        Parcel parcelI1 = i1(23, l0());
        float f = parcelI1.readFloat();
        parcelI1.recycle();
        return f;
    }

    @Override // defpackage.ej40
    public final Bundle e() {
        Parcel parcelI1 = i1(16, l0());
        Bundle bundle = (Bundle) m540.a(parcelI1, Bundle.CREATOR);
        parcelI1.recycle();
        return bundle;
    }

    @Override // defpackage.ej40
    public final float f() {
        Parcel parcelI1 = i1(25, l0());
        float f = parcelI1.readFloat();
        parcelI1.recycle();
        return f;
    }

    @Override // defpackage.ej40
    public final String f0() {
        Parcel parcelI1 = i1(9, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final float h() {
        Parcel parcelI1 = i1(24, l0());
        float f = parcelI1.readFloat();
        parcelI1.recycle();
        return f;
    }

    @Override // defpackage.ej40
    public final void i2(h7g h7gVar, h7g h7gVar2, h7g h7gVar3) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, h7gVar2);
        m540.e(parcelL0, h7gVar3);
        E1(21, parcelL0);
    }

    @Override // defpackage.ej40
    public final zf50 j() {
        Parcel parcelI1 = i1(11, l0());
        zf50 zf50VarB4 = ye50.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return zf50VarB4;
    }

    @Override // defpackage.ej40
    public final hd40 m() {
        Parcel parcelI1 = i1(5, l0());
        hd40 hd40VarB4 = yc40.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return hd40VarB4;
    }

    @Override // defpackage.ej40
    public final h7g o() {
        return n830.d(i1(13, l0()));
    }

    @Override // defpackage.ej40
    public final boolean o0() {
        Parcel parcelI1 = i1(18, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ej40
    public final String q() {
        Parcel parcelI1 = i1(4, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final h7g r() {
        return n830.d(i1(14, l0()));
    }

    @Override // defpackage.ej40
    public final String s() {
        Parcel parcelI1 = i1(7, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.ej40
    public final h7g u() {
        return n830.d(i1(15, l0()));
    }

    @Override // defpackage.ej40
    public final void x() {
        E1(19, l0());
    }
}
