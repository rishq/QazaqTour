package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yad extends p3 {
    public final p3 c;
    public final p3 d;
    public final boolean e;

    public yad(p3 p3Var, p3 p3Var2, boolean z, Function0 function0) {
        super(function0);
        this.c = p3Var;
        this.d = p3Var2;
        this.e = z;
    }

    @Override // defpackage.p3
    public final boolean C() {
        return false;
    }

    @Override // defpackage.p3
    public final boolean E() {
        return false;
    }

    @Override // defpackage.p3
    public final boolean H() {
        return this.e;
    }

    @Override // defpackage.p3
    public final boolean I() {
        return false;
    }

    @Override // defpackage.p3
    public final p3 J() {
        return this.c;
    }

    @Override // defpackage.p3
    public final p3 K(boolean z) {
        p3 p3VarK = this.c.K(z);
        p3 p3VarK2 = this.d.K(z);
        p3VarK.getClass();
        p3VarK2.getClass();
        return p3VarK.equals(p3VarK2) ? p3VarK : new yad(p3VarK, p3VarK2, this.e, null);
    }

    @Override // defpackage.p3
    public final p3 L(boolean z) {
        p3 p3VarL = this.c.L(z);
        p3 p3VarL2 = this.d.L(z);
        p3VarL.getClass();
        p3VarL2.getClass();
        return p3VarL.equals(p3VarL2) ? p3VarL : new yad(p3VarL, p3VarL2, this.e, null);
    }

    @Override // defpackage.p3
    public final p3 M() {
        return this.d;
    }

    @Override // defpackage.p3
    public final fgh d() {
        return null;
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return this.c.f();
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        return this.c.getArguments();
    }

    @Override // defpackage.p3
    public final xvh n() {
        return this.c.n();
    }

    @Override // defpackage.fgh
    public final peh o() {
        peh pehVarO = this.c.o();
        if (!(pehVarO instanceof ceh)) {
            return pehVarO;
        }
        return tos.a.b(vbh.F((ceh) pehVarO));
    }

    @Override // defpackage.p3
    public final ceh s() {
        return this.c.s();
    }
}
