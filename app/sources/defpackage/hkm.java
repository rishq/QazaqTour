package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hkm implements hhm, ghm, uo6 {
    public final und b;
    public final zt9 c;
    public final io6 d;
    public final e6x e;
    public final e6x f;
    public Function1 g;

    public hkm(und undVar, zt9 zt9Var, io6 io6Var) {
        undVar.getClass();
        io6Var.getClass();
        this.b = undVar;
        this.c = zt9Var;
        this.d = io6Var;
        this.e = al6.O(null);
        this.f = al6.O(Boolean.FALSE);
        this.g = new i1m((byte) 12);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        yjm yjmVar;
        yjm xjmVar;
        fhmVar.getClass();
        boolean z = fhmVar instanceof yjm;
        ujm ujmVar = ujm.b;
        if (z) {
            yjmVar = (yjm) fhmVar;
        } else {
            if (fhmVar instanceof e68) {
                b40 b40Var = ((e68) fhmVar).b;
                xjmVar = new wjm(b40Var.getRoutes().size(), b40Var.getLocalId());
            } else if (fhmVar instanceof inm) {
                xjmVar = new xjm(((inm) fhmVar).b);
            } else {
                yjmVar = fhmVar instanceof hnm ? ujmVar : null;
            }
            yjmVar = xjmVar;
        }
        if (yjmVar != null) {
            boolean z2 = yjmVar instanceof wjm;
            t3u t3uVar = t3u.b;
            e6x e6xVar = this.e;
            if (z2) {
                zjm zjmVar = (zjm) e6xVar.getValue();
                Long lValueOf = zjmVar != null ? Long.valueOf(zjmVar.a) : null;
                wjm wjmVar = (wjm) yjmVar;
                long j = wjmVar.c;
                e6xVar.m(null, new zjm(j, wjmVar.b));
                if (lValueOf == null || lValueOf.longValue() == j) {
                    return;
                }
                this.g.invoke(t3uVar);
                return;
            }
            if (yjmVar.equals(vjm.b)) {
                e6xVar.l(null);
                a();
                this.g.invoke(t3uVar);
                return;
            }
            if (!(yjmVar instanceof xjm)) {
                if (!yjmVar.equals(ujmVar)) {
                    k530.a();
                    return;
                } else {
                    a();
                    this.g.invoke(t3uVar);
                    return;
                }
            }
            zjm zjmVar2 = (zjm) e6xVar.getValue();
            if (zjmVar2 != null) {
                long j2 = zjmVar2.a;
                und undVar = this.b;
                boolean z3 = undVar.a(j2) != null;
                if (((Boolean) this.f.getValue()).booleanValue() && z3) {
                    this.g.invoke(new r3u(j2, ((xjm) yjmVar).b));
                } else {
                    undVar.b(((xjm) yjmVar).b, j2);
                }
            }
        }
    }

    public final void a() {
        ozq ozqVar = this.b.a;
        rnd rndVar = rnd.FocusedSegment;
        t8h t8hVar = u8h.d;
        kzq kzqVar = kzq.Apply;
        try {
            t8hVar.getClass();
            ozqVar.f(rndVar, t8hVar.c(cn3.V(qnd.Companion.serializer()), null), kzqVar);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        dkm dkmVar = new dkm(this, continuation, (byte) 0);
        io6 io6Var = this.d;
        ln1.f0(mr4Var, io6Var, null, dkmVar, 2);
        ln1.f0(mr4Var, io6Var, null, new dkm(this, continuation, (byte) 1), 2);
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.g = ijmVar;
    }
}
