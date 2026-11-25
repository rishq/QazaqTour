package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w740 extends l540 implements ue40 {
    public final pq30 b;

    public w740(pq30 pq30Var) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.b = pq30Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        n();
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ue40
    public final void n() {
        this.b.f0();
    }
}
