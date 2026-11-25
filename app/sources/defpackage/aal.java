package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aal extends fh8 implements z9l {
    public final fcj e;
    public final zkh f;
    public final Map g;
    public final uro h;
    public c9j i;
    public qro j;
    public final boolean k;
    public final ybj l;
    public final v2y m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aal(ckl cklVar, fcj fcjVar, zkh zkhVar, int i) {
        super(ofj.d, cklVar);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.e = fcjVar;
        this.f = zkhVar;
        if (!cklVar.c) {
            i1f.i(cklVar, "Module name must be special: ");
            throw null;
        }
        this.g = aaaVar;
        uro.a.getClass();
        uro uroVar = (uro) q(jy9.D);
        this.h = uroVar == null ? tro.b : uroVar;
        this.k = true;
        this.l = fcjVar.b(new c1(this, (byte) 22));
        this.m = myh.b(new gbh(this, (byte) 1));
    }

    @Override // defpackage.z9l
    public final l1i I(evd evdVar) {
        evdVar.getClass();
        if (this.k) {
            return (l1i) this.l.invoke(evdVar);
        }
        cvt.A(this);
        throw null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.i(this, obj);
    }

    @Override // defpackage.z9l
    public final List W() {
        c9j c9jVar = this.i;
        if (c9jVar != null) {
            return (List) c9jVar.e;
        }
        String str = getName().b;
        str.getClass();
        ktg.q("Dependencies of module ", str, " were not set");
        return null;
    }

    @Override // defpackage.z9l
    public final zkh d() {
        return this.f;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        return null;
    }

    @Override // defpackage.z9l
    public final Collection j(evd evdVar, Function1 function1) {
        evdVar.getClass();
        boolean z = this.k;
        if (!z) {
            cvt.A(this);
            throw null;
        }
        if (z) {
            return ((ll5) this.m.getValue()).j(evdVar, function1);
        }
        cvt.A(this);
        throw null;
    }

    @Override // defpackage.z9l
    public final Object q(pq8 pq8Var) {
        pq8Var.getClass();
        Object obj = this.g.get(pq8Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.z9l
    public final boolean r(z9l z9lVar) {
        z9lVar.getClass();
        if (this == z9lVar) {
            return true;
        }
        c9j c9jVar = this.i;
        c9jVar.getClass();
        return CollectionsKt.O(z9lVar, (jaa) c9jVar.d) || W().contains(z9lVar) || z9lVar.W().contains(this);
    }

    @Override // defpackage.fh8, defpackage.df1
    public final String toString() {
        StringBuilder sb = new StringBuilder(fh8.p0(this));
        if (!this.k) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        qro qroVar = this.j;
        sb.append(qroVar != null ? qroVar.getClass().getSimpleName() : null);
        return sb.toString();
    }
}
