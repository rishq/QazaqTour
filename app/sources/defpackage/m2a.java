package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m2a implements hhm, eum {
    public final x7s b;
    public final lng c;
    public final ofy d;
    public final yif e;
    public final swf f;
    public final e6x g;
    public final g1s h;
    public final e6x i;
    public final e6x j;
    public final e6x k;
    public n3l l;
    public i90 m;
    public final m4w n;

    public m2a(x7s x7sVar, lng lngVar, ofy ofyVar, yif yifVar, io6 io6Var, mr4 mr4Var, swf swfVar) {
        x7sVar.getClass();
        ofyVar.getClass();
        yifVar.getClass();
        io6Var.getClass();
        this.b = x7sVar;
        this.c = lngVar;
        this.d = ofyVar;
        this.e = yifVar;
        this.f = swfVar;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.i = al6.O(aaaVar);
        jaa jaaVar = jaa.b;
        this.j = al6.O(jaaVar);
        this.k = al6.O(jaaVar);
        this.n = cn1.b(1, 1, im3.DROP_OLDEST);
        ln1.f0(mr4Var, io6Var, null, new c2a(this, continuation, (byte) 0), 2);
        ln1.f0(mr4Var, io6Var, null, new c2a(this, continuation, (byte) 1), 2);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar instanceof b2a) {
            b2a b2aVar = (b2a) fhmVar;
            if (b2aVar instanceof g68) {
                this.n.a(((g68) fhmVar).b);
            } else {
                if (!(b2aVar instanceof a2a)) {
                    k530.a();
                    return;
                }
                String str = ((a2a) fhmVar).b;
                do {
                    e6xVar = this.k;
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, nuv.g(new pq4(str), (Set) value)));
            }
        }
    }

    @Override // defpackage.eum
    public final bum a(bum bumVar, Object obj) {
        return bum.a(bumVar, null, (qq4) obj, null, false, null, 29);
    }

    @Override // defpackage.eum
    public final ycd b() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x030f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0301  */
    /* JADX WARN: Code duplicated, block: B:90:0x0333  */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x035e, code lost:
    
        if (r0.f.H(r1, r3) == r4) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27, types: [e6x, qq4, y1a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.d2a r48, kotlin.coroutines.Continuation r49) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2a.c(d2a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
