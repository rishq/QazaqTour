package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vo40 extends wm30 implements wo40 {
    @Override // defpackage.wo40
    public final void M0(String str, String str2, Bundle bundle) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, bundle);
        E1(3, parcelL0);
    }

    @Override // defpackage.wo40
    public final void z(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        E1(2, parcelL0);
    }
}
