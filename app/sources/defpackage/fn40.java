package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fn40 extends wm30 implements gn40 {
    public fn40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem", (byte) 3);
    }

    @Override // defpackage.gn40
    public final int c() {
        Parcel parcelI1 = i1(2, l0());
        int i = parcelI1.readInt();
        parcelI1.recycle();
        return i;
    }

    @Override // defpackage.gn40
    public final String d() {
        Parcel parcelI1 = i1(1, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }
}
