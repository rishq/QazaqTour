package defpackage;

import android.os.Parcel;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class db40 extends l540 {
    public final n560 b;
    public final String c;
    public final String d;

    public db40(n560 n560Var, String str, String str2) {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
        this.b = n560Var;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.c);
            return true;
        }
        if (i == 2) {
            parcel2.writeNoException();
            parcel2.writeString(this.d);
            return true;
        }
        n560 n560Var = this.b;
        if (i == 3) {
            h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            if (h7gVarN3 != null) {
                n560Var.f((View) ngn.E3(h7gVarN3));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            n560Var.g();
            parcel2.writeNoException();
            return true;
        }
        if (i != 5) {
            return false;
        }
        n560Var.i();
        parcel2.writeNoException();
        return true;
    }
}
