package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wj5 extends o7 {
    public final to6 c;
    public Function2 d;
    public sm3 e;
    public y1x f;
    public boolean g;

    public wj5(to6 to6Var, xyq xyqVar) {
        super((dvl) xyqVar);
        this.c = to6Var;
        byte b = 2;
        this.d = new x91(b, null, b);
    }

    @Override // defpackage.o7
    public final void r() {
        sm3 sm3Var = this.e;
        if (sm3Var != null) {
            sm3Var.c(new CancellationException("onBack cancelled"), true);
        }
        y1x y1xVar = this.f;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // defpackage.o7
    public final void s() {
        if (this.e != null && !this.g) {
            r();
        }
        Continuation continuation = null;
        if (this.e == null) {
            this.g = false;
            this.e = ut3.I(-2, im3.SUSPEND, null, 4);
            this.f = ln1.f0(this.c, null, null, new le3(this, continuation, (byte) 19), 3);
        }
        sm3 sm3Var = this.e;
        if (sm3Var != null) {
            sm3Var.close(null);
        }
        this.g = false;
    }

    @Override // defpackage.o7
    public final void t(ox2 ox2Var) {
        sm3 sm3Var = this.e;
        if (sm3Var != null) {
            sm3Var.mo44trySendJP2dKIU(ox2Var);
        }
    }

    @Override // defpackage.o7
    public final void u() {
        r();
        if (super.q()) {
            this.g = true;
            this.e = ut3.I(-2, im3.SUSPEND, null, 4);
            this.f = ln1.f0(this.c, null, null, new le3(this, null, (byte) 19), 3);
        }
    }

    @Override // defpackage.o7
    public final void x(boolean z) {
        y1x y1xVar;
        if (!z && super.q() && (y1xVar = this.f) != null && !y1xVar.isActive()) {
            r();
        }
        super.x(z);
    }
}
