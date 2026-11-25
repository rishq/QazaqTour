package defpackage;

import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vv60 extends mj60 {
    public jq30 e;
    public boolean f;
    public final sk40 g;
    public final kl8 h;
    public final dw60 i;

    public vv60(ln60 ln60Var) {
        super(ln60Var);
        this.f = true;
        this.g = new sk40(this);
        kl8 kl8Var = new kl8();
        kl8Var.e = this;
        ln60 ln60Var2 = (ln60) this.c;
        kl8Var.d = new gw60(kl8Var, ln60Var2, (byte) 0);
        ln60Var2.o.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kl8Var.b = jElapsedRealtime;
        kl8Var.c = jElapsedRealtime;
        this.h = kl8Var;
        this.i = new dw60(this);
    }

    public final void Y0() {
        S1();
        if (this.e == null) {
            this.e = new jq30(Looper.getMainLooper(), (byte) 1);
        }
    }

    @Override // defpackage.mj60
    public final boolean a2() {
        return false;
    }
}
