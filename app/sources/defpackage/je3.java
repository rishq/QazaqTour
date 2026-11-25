package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class je3 extends n7l implements suh, zhv {
    public Function1 p;

    public je3(Function1 function1) {
        this.p = function1;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        rwv rwvVar;
        boolean z;
        w4n w4nVarW0 = ln1.w0(this, 2);
        if (w4nVarW0.G) {
            rwvVar = w4nVarW0.E;
            z = w4nVarW0.F;
        } else {
            rdt rdtVar = ln1.h;
            if (rdtVar == null) {
                ln1.h = new rdt();
            } else {
                rdtVar.a();
            }
            rdt rdtVar2 = ln1.h;
            rdtVar2.getClass();
            rdtVar2.t = w4nVarW0.p.z;
            rdtVar2.s = bb20.K0(w4nVarW0.d);
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                this.p.invoke(rdtVar2);
                Unit unit = Unit.a;
                eo1.H(wpwVarV, wpwVarC, function1E);
                rwvVar = rdtVar2.p;
                z = rdtVar2.q;
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        }
        if (z) {
            jiv.m(mivVar, rwvVar);
        }
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new ba1(jdqVarS, this, (byte) 2));
    }

    @Override // defpackage.zhv
    public final boolean h() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.p + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
