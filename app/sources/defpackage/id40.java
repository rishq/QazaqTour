package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class id40 {
    public final hd40 a;
    public final Drawable b;
    public final Uri c;
    public final double d;
    public final int e;
    public final int f;

    public id40(hd40 hd40Var) {
        Drawable drawable;
        double dG;
        int iK;
        this.a = hd40Var;
        Uri uriC = null;
        try {
            h7g h7gVarD = hd40Var.d();
            drawable = h7gVarD != null ? (Drawable) ngn.E3(h7gVarD) : null;
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        this.b = drawable;
        try {
            uriC = this.a.c();
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
        this.c = uriC;
        try {
            dG = this.a.g();
        } catch (RemoteException e3) {
            zvz.U("", e3);
            dG = 1.0d;
        }
        this.d = dG;
        int i = -1;
        try {
            iK = this.a.k();
        } catch (RemoteException e4) {
            zvz.U("", e4);
            iK = -1;
        }
        this.e = iK;
        try {
            i = this.a.i();
        } catch (RemoteException e5) {
            zvz.U("", e5);
        }
        this.f = i;
    }
}
