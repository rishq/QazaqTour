package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ur40 extends dn30 {
    public final wy60 c;

    public ur40(wy60 wy60Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", (byte) 1);
        this.c = wy60Var;
    }

    @Override // defpackage.dn30
    public final boolean U2(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        int i2 = parcel.readInt();
        u140.b(parcel);
        this.c.a(Integer.valueOf(i2));
        return true;
    }
}
