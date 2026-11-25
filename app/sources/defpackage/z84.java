package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z84 implements y84 {
    public final c410 b;
    public s0n c;

    public z84(c410 c410Var) {
        c410Var.getClass();
        this.b = c410Var;
        c410Var.a();
        sc20 sc20Var = sc20.INVARIANT;
    }

    @Override // defpackage.y210
    public final do4 C() {
        return null;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return false;
    }

    public final s0n a() {
        return this.c;
    }

    public final void b(s0n s0nVar) {
        this.c = s0nVar;
    }

    @Override // defpackage.y210
    public final Collection c() {
        c410 c410Var = this.b;
        vmh vmhVarB = c410Var.a() == sc20.OUT_VARIANCE ? c410Var.b() : d().p();
        vmhVarB.getClass();
        return a.c(vmhVarB);
    }

    @Override // defpackage.y210
    public final zkh d() {
        zkh zkhVarD = this.b.b().c0().d();
        zkhVarD.getClass();
        return zkhVarD;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return y9a.b;
    }

    @Override // defpackage.y84
    public final c410 n() {
        return this.b;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
