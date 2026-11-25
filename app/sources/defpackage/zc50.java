package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zc50 extends wm30 implements vd50 {
    public zc50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo", (byte) 3);
    }

    @Override // defpackage.vd50
    public final Bundle c() {
        Parcel parcelI1 = i1(5, l0());
        Bundle bundle = (Bundle) m540.a(parcelI1, Bundle.CREATOR);
        parcelI1.recycle();
        return bundle;
    }

    @Override // defpackage.vd50
    public final zzv d() {
        Parcel parcelI1 = i1(4, l0());
        zzv zzvVar = (zzv) m540.a(parcelI1, zzv.CREATOR);
        parcelI1.recycle();
        return zzvVar;
    }

    @Override // defpackage.vd50
    public final String e() {
        Parcel parcelI1 = i1(2, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.vd50
    public final String f() {
        Parcel parcelI1 = i1(1, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.vd50
    public final String h() {
        Parcel parcelI1 = i1(6, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.vd50
    public final List j() {
        Parcel parcelI1 = i1(3, l0());
        ArrayList arrayListCreateTypedArrayList = parcelI1.createTypedArrayList(zzv.CREATOR);
        parcelI1.recycle();
        return arrayListCreateTypedArrayList;
    }
}
