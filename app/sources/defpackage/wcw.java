package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wcw extends vcw {
    public final y210 c;
    public final List d;
    public final boolean e;
    public final kuk f;
    public final Function1 g;

    public wcw(y210 y210Var, List list, boolean z, kuk kukVar, Function1 function1) {
        y210Var.getClass();
        list.getClass();
        kukVar.getClass();
        this.c = y210Var;
        this.d = list;
        this.e = z;
        this.f = kukVar;
        this.g = function1;
        if (!(kukVar instanceof fua) || (kukVar instanceof esy)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + kukVar + '\n' + y210Var);
    }

    @Override // defpackage.vmh
    public final List R() {
        return this.d;
    }

    @Override // defpackage.vmh
    public final t210 a0() {
        t210.c.getClass();
        return t210.d;
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return this.c;
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return this.e;
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        vcw vcwVar = (vcw) this.g.invoke(bnhVar);
        return vcwVar == null ? this : vcwVar;
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: i0 */
    public final od10 f0(bnh bnhVar) {
        vcw vcwVar = (vcw) this.g.invoke(bnhVar);
        return vcwVar == null ? this : vcwVar;
    }

    @Override // defpackage.vcw, defpackage.od10
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        if (z == this.e) {
            return this;
        }
        return z ? new x6n(this, (byte) 1) : new x6n(this, (byte) 0);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return t210Var.isEmpty() ? this : new ycw(this, t210Var);
    }

    @Override // defpackage.vmh
    public final kuk w() {
        return this.f;
    }
}
