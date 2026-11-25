package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w540 extends l540 implements uw40 {
    public static final /* synthetic */ int c = 0;
    public final dn1 b;

    public w540(dn1 dn1Var) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.b = dn1Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        m540.b(parcel);
        y3(string, string2);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.uw40
    public final void y3(String str, String str2) {
        this.b.y(str, str2);
    }
}
