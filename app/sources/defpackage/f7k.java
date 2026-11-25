package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f7k extends bl20 {
    public final g830 c;
    public final g830 d;
    public final ofy e;
    public final cl20 f;
    public final eh4 g;
    public final m4w h;
    public final e1s i;
    public final e6x j;
    public final g1s k;
    public final e6x l;
    public final vge m;
    public final t6k n;

    public f7k(g830 g830Var, g830 g830Var2, ofy ofyVar) {
        g830Var.getClass();
        g830Var2.getClass();
        ofyVar.getClass();
        this.c = g830Var;
        this.d = g830Var2;
        this.e = ofyVar;
        cl20 cl20Var = new cl20(this);
        this.f = cl20Var;
        this.g = j740.S(cl20Var.c);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.h = m4wVarC;
        this.i = oo3.r(m4wVarC);
        e6x e6xVarO = al6.O(null);
        this.j = e6xVarO;
        ced cedVar = new ced(new ku5(e6xVarO, (byte) 28), new wdj((Object) this, (Continuation) null, (byte) 2), (byte) 2);
        mr4 mr4VarG = a930.G(this);
        Boolean bool = Boolean.FALSE;
        this.k = oo3.U(cedVar, mr4VarG, i5w.a, bool);
        this.l = al6.O(bool);
        vge vgeVar = new vge(this);
        this.m = vgeVar;
        this.n = (t6k) vgeVar.e;
    }

    @Override // defpackage.bl20
    public final void A6() {
        vge vgeVar = this.m;
        vgeVar.getClass();
        var.j.g.c((r6k) vgeVar.d);
    }

    public final Object B6(qlo qloVar, aho ahoVar, v6k v6kVar, yk6 yk6Var) {
        if (ahoVar != null) {
            Continuation continuation = null;
            if (ahoVar instanceof zgo) {
                pee feature = ((zgo) ahoVar).getFeature();
                x6k x6kVar = new x6k(this, qloVar, v6kVar, continuation, (byte) 0);
                y6k y6kVar = new y6k(this, ahoVar, qloVar, null);
                mc2 mc2Var = new mc2(this, qloVar, ahoVar, v6kVar, null, (byte) 6);
                g830 g830Var = this.c;
                g830Var.getClass();
                Object objG = g830.g(g830Var, feature, x6kVar, y6kVar, mc2Var, yk6Var);
                return objG == vo6.COROUTINE_SUSPENDED ? objG : Unit.a;
            }
            if (ahoVar instanceof ygo) {
                sfe feature2 = ((ygo) ahoVar).getFeature();
                x6k x6kVar2 = new x6k(this, qloVar, v6kVar, continuation, (byte) 1);
                z6k z6kVar = new z6k(this, ahoVar, qloVar, null);
                g830 g830Var2 = this.d;
                g830Var2.getClass();
                Object objI = g830.i(g830Var2, feature2, x6kVar2, z6kVar, yk6Var);
                return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
            }
        }
        k530.a();
        return null;
    }

    public final Object C6(qlo qloVar, yk6 yk6Var) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.j;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, null));
        qlo.Companion.getClass();
        this.f.b(new eho(qlo.e.contains(qloVar) ? qlo.e : a.c(qloVar)));
        Object objEmit = this.h.emit(new lpo(qloVar), yk6Var);
        return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if (F6(r8, r11, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (B6(r8, r9, r11, r0) == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(defpackage.qlo r8, defpackage.aho r9, defpackage.sd r10, defpackage.v6k r11, defpackage.yk6 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.c7k
            if (r0 == 0) goto L13
            r0 = r12
            c7k r0 = (defpackage.c7k) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            c7k r0 = new c7k
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L45
            if (r2 == r5) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r12)
            goto L89
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L34:
            v6k r11 = r0.j
            java.lang.Enum r8 = r0.i
            r9 = r8
            aho r9 = (defpackage.aho) r9
            qlo r8 = r0.h
            defpackage.hzg.W(r12)
            goto L7a
        L41:
            defpackage.hzg.W(r12)
            goto L63
        L45:
            defpackage.hzg.W(r12)
            zgo r12 = r10.b
            z2r r12 = r12.getPremiumOverlayType()
            z2r r2 = r9.getPremiumOverlayType()
            if (r12 != r2) goto L66
            r0.h = r6
            r0.i = r6
            r0.j = r6
            r0.m = r5
            java.lang.Object r7 = r7.F6(r8, r11, r0)
            if (r7 != r1) goto L63
            goto L88
        L63:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L66:
            qlo r10 = r10.a
            r0.h = r8
            r12 = r9
            java.lang.Enum r12 = (java.lang.Enum) r12
            r0.i = r12
            r0.j = r11
            r0.m = r4
            java.lang.Object r10 = r7.C6(r10, r0)
            if (r10 != r1) goto L7a
            goto L88
        L7a:
            r0.h = r6
            r0.i = r6
            r0.j = r6
            r0.m = r3
            java.lang.Object r7 = r7.B6(r8, r9, r11, r0)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7k.D6(qlo, aho, sd, v6k, yk6):java.lang.Object");
    }

    public final void E6(q6k q6kVar) {
        e6x e6xVar;
        Object value;
        tfj.i(this.e.a(), "MapOverlayEntitlementSharedViewModel", "onAction called with action=" + q6kVar, null, 12);
        if (q6kVar instanceof p6k) {
            p6k p6kVar = (p6k) q6kVar;
            ln1.f0(a930.G(this), null, null, new yz0(p6kVar.a, this, p6kVar.c, p6kVar.b, null, (byte) 12), 3);
            return;
        }
        if (q6kVar instanceof n6k) {
            n6k n6kVar = (n6k) q6kVar;
            ln1.f0(a930.G(this), null, null, new yz0(n6kVar.b, n6kVar.c, n6kVar.a, this, null, (byte) 11), 3);
            return;
        }
        if (!(q6kVar instanceof o6k)) {
            k530.a();
            return;
        }
        ArrayList arrayList = ((o6k) q6kVar).a;
        qlo.Companion.getClass();
        if (CollectionsKt.Y(arrayList, CollectionsKt.Q0(qlo.f)).isEmpty()) {
            do {
                e6xVar = this.j;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, null));
        }
    }

    public final Object F6(qlo qloVar, v6k v6kVar, yk6 yk6Var) throws Throwable {
        int i = w6k.a[v6kVar.ordinal()];
        if (i == 1) {
            Object objEmit = this.h.emit(new mpo(qloVar), yk6Var);
            return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
        }
        if (i == 2) {
            this.f.b(new fho(qloVar));
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
