package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zy50 extends l540 {
    public final iq60 b;
    public final /* synthetic */ az50 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy50(az50 az50Var, iq60 iq60Var) {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
        this.c = az50Var;
        this.b = iq60Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        cf7 cf7Var;
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
        m540.b(parcel);
        int i2 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        if (string == null) {
            string = null;
        }
        this.b.a(new ay50(i2, string));
        if (i2 == 8157 && (cf7Var = this.c.a) != null) {
            az50.c.d("unbind LMD display overlay service", new Object[0]);
            cf7Var.q(new kd50((Object) cf7Var, (byte) 16));
        }
        return true;
    }
}
