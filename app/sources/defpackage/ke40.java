package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ke40 extends wm30 implements le40 {
    @Override // defpackage.le40
    public final String A() {
        Parcel parcelI1 = i1(10, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.le40
    public final List I() {
        Parcel parcelI1 = i1(23, l0());
        ArrayList arrayList = parcelI1.readArrayList(m540.a);
        parcelI1.recycle();
        return arrayList;
    }

    @Override // defpackage.le40
    public final String J() {
        Parcel parcelI1 = i1(9, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.le40
    public final void R2(Bundle bundle) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, bundle);
        E1(33, parcelL0);
    }

    @Override // defpackage.le40
    public final hd40 a() {
        hd40 gd40Var;
        Parcel parcelI1 = i1(5, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            gd40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            gd40Var = iInterfaceQueryLocalInterface instanceof hd40 ? (hd40) iInterfaceQueryLocalInterface : new gd40(strongBinder);
        }
        parcelI1.recycle();
        return gd40Var;
    }

    @Override // defpackage.le40
    public final double c() {
        Parcel parcelI1 = i1(8, l0());
        double d = parcelI1.readDouble();
        parcelI1.recycle();
        return d;
    }

    @Override // defpackage.le40
    public final dd40 e() {
        dd40 bd40Var;
        Parcel parcelI1 = i1(14, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            bd40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            bd40Var = iInterfaceQueryLocalInterface instanceof dd40 ? (dd40) iInterfaceQueryLocalInterface : new bd40(strongBinder);
        }
        parcelI1.recycle();
        return bd40Var;
    }

    @Override // defpackage.le40
    public final vd50 f() {
        Parcel parcelI1 = i1(31, l0());
        vd50 vd50VarB4 = r050.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return vd50VarB4;
    }

    @Override // defpackage.le40
    public final List f0() {
        Parcel parcelI1 = i1(3, l0());
        ArrayList arrayList = parcelI1.readArrayList(m540.a);
        parcelI1.recycle();
        return arrayList;
    }

    @Override // defpackage.le40
    public final zf50 h() {
        Parcel parcelI1 = i1(11, l0());
        zf50 zf50VarB4 = ye50.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return zf50VarB4;
    }

    @Override // defpackage.le40
    public final h7g m() {
        return n830.d(i1(19, l0()));
    }

    @Override // defpackage.le40
    public final h7g o() {
        return n830.d(i1(18, l0()));
    }

    @Override // defpackage.le40
    public final String q() {
        Parcel parcelI1 = i1(2, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.le40
    public final String r() {
        Parcel parcelI1 = i1(7, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.le40
    public final String s() {
        Parcel parcelI1 = i1(6, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.le40
    public final String u() {
        Parcel parcelI1 = i1(4, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }
}
