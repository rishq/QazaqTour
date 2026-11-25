package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ct40 extends fq40 {
    public final mr40 d;
    public dt40 e;
    public iq40 f;
    public boolean g;
    public byte h;

    public ct40(Context context, mr40 mr40Var) {
        super(context);
        this.h = (byte) 1;
        this.g = false;
        this.d = mr40Var;
        mr40Var.a(this);
    }

    public final boolean D() {
        byte b = this.h;
        return (b == 1 || b == 2 || this.e == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(int i) {
        nr40 nr40Var = this.c;
        mr40 mr40Var = this.d;
        if (i == 4) {
            mr40Var.b();
            nr40Var.d = true;
            nr40Var.a();
        } else if (this.h == 4) {
            mr40Var.m = false;
            nr40Var.d = false;
            nr40Var.a();
        }
        this.h = i;
    }

    @Override // defpackage.fq40
    public final int j() {
        return D() ? 0 : -1;
    }

    @Override // defpackage.fq40
    public final int k() {
        return D() ? 0 : -1;
    }

    @Override // defpackage.fq40
    public final long n() {
        return 0L;
    }

    @Override // defpackage.fq40
    public final void r() {
        if (this.e != null) {
            this.c.getClass();
        }
    }

    @Override // defpackage.fq40
    public final void s() {
        zvz.N("AdImmersivePlayerView pause");
        if (D() && this.e.b.get()) {
            this.e.b.set(false);
            E(5);
            m170.l.post(new bt40(this, (byte) 2));
        }
    }

    @Override // defpackage.fq40
    public final void t() {
        zvz.N("AdImmersivePlayerView play");
        if (D()) {
            this.e.b.set(true);
            E(4);
            this.b.c = true;
            m170.l.post(new bt40(this, (byte) 1));
        }
    }

    @Override // android.view.View
    public final String toString() {
        return d6e.B(ct40.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    @Override // defpackage.fq40
    public final void v(iq40 iq40Var) {
        this.f = iq40Var;
    }

    @Override // defpackage.fq40
    public final void w(String str) {
        if (str != null) {
            Uri.parse(str).toString();
            this.e = new dt40();
            E(3);
            m170.l.post(new bt40(this, (byte) 0));
        }
    }

    @Override // defpackage.fq40
    public final void x() {
        zvz.N("AdImmersivePlayerView stop");
        dt40 dt40Var = this.e;
        if (dt40Var != null) {
            dt40Var.b.set(false);
            this.e = null;
            E(1);
        }
        this.d.c();
    }
}
