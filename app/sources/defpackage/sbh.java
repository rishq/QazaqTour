package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sbh implements qro {
    public final fcj a;
    public final aal b;
    public b79 c;
    public final ccj d;

    public sbh(fcj fcjVar, lns lnsVar, aal aalVar) {
        this.a = fcjVar;
        this.b = aalVar;
        this.d = fcjVar.c(new c1(this, (byte) 1));
    }

    @Override // defpackage.qro
    public final boolean a(evd evdVar) {
        evdVar.getClass();
        ccj ccjVar = this.d;
        Object obj = ccjVar.c.get(evdVar);
        return ((obj == null || obj == dcj.COMPUTING) ? d(evdVar) : (nro) ccjVar.invoke(evdVar)) == null;
    }

    @Override // defpackage.qro
    public final List b(evd evdVar) {
        evdVar.getClass();
        return iz4.k(this.d.invoke(evdVar));
    }

    @Override // defpackage.qro
    public final void c(evd evdVar, ArrayList arrayList) throws Throwable {
        evdVar.getClass();
        Object objInvoke = this.d.invoke(evdVar);
        if (objInvoke != null) {
            arrayList.add(objInvoke);
        }
    }

    public final yo3 d(evd evdVar) {
        InputStream inputStreamA;
        evdVar.getClass();
        ckl cklVar = k2x.j;
        cklVar.getClass();
        if (evdVar.a.h(cklVar)) {
            to3.m.getClass();
            inputStreamA = ap3.a(to3.a(evdVar));
        } else {
            inputStreamA = null;
        }
        if (inputStreamA == null) {
            return null;
        }
        Pair pairR = j740.R(inputStreamA);
        cmr cmrVar = (cmr) pairR.b;
        uo3 uo3Var = (uo3) pairR.c;
        if (cmrVar != null) {
            return new yo3(evdVar, this.a, this.b, cmrVar, uo3Var);
        }
        throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + uo3.f + ", actual " + uo3Var + ". Please update Kotlin");
    }

    @Override // defpackage.qro
    public final Collection j(evd evdVar, Function1 function1) {
        evdVar.getClass();
        return jaa.b;
    }
}
