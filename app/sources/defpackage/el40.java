package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class el40 extends wm30 implements gl40 {
    public el40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay", (byte) 3);
    }

    @Override // defpackage.gl40
    public final void B() {
        E1(5, l0());
    }

    @Override // defpackage.gl40
    public final void C() {
        E1(7, l0());
    }

    @Override // defpackage.gl40
    public final void J2(int i, int i2, Intent intent) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        parcelL0.writeInt(i2);
        m540.c(parcelL0, intent);
        E1(12, parcelL0);
    }

    @Override // defpackage.gl40
    public final void L() {
        E1(4, l0());
    }

    @Override // defpackage.gl40
    public final void P2() {
        E1(2, l0());
    }

    @Override // defpackage.gl40
    public final void Q() {
        E1(3, l0());
    }

    @Override // defpackage.gl40
    public final void R0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(13, parcelL0);
    }

    @Override // defpackage.gl40
    public final boolean T1() {
        Parcel parcelI1 = i1(11, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.gl40
    public final void X() {
        E1(14, l0());
    }

    @Override // defpackage.gl40
    public final void e() {
        E1(10, l0());
    }

    @Override // defpackage.gl40
    public final void e0() {
        E1(8, l0());
    }

    @Override // defpackage.gl40
    public final void f1(int i, String[] strArr, int[] iArr) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        parcelL0.writeStringArray(strArr);
        parcelL0.writeIntArray(iArr);
        E1(15, parcelL0);
    }

    @Override // defpackage.gl40
    public final void j3(Bundle bundle) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, bundle);
        Parcel parcelI1 = i1(6, parcelL0);
        if (parcelI1.readInt() != 0) {
            bundle.readFromParcel(parcelI1);
        }
        parcelI1.recycle();
    }

    @Override // defpackage.gl40
    public final void u1(Bundle bundle) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, bundle);
        E1(1, parcelL0);
    }

    @Override // defpackage.gl40
    public final void x() {
        E1(9, l0());
    }
}
