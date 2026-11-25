package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bd40 extends wm30 implements dd40 {
    public bd40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo", (byte) 3);
    }

    @Override // defpackage.dd40
    public final String f() {
        Parcel parcelI1 = i1(2, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.dd40
    public final ArrayList h() {
        Parcel parcelI1 = i1(3, l0());
        ArrayList arrayList = parcelI1.readArrayList(m540.a);
        parcelI1.recycle();
        return arrayList;
    }
}
