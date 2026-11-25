package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v4b extends bl20 {
    public final o6b c;
    public final thc d;
    public final bic e;
    public final osp f;
    public final io6 g;
    public final z340 h;
    public final nv5 i;
    public final e6x j;
    public final g1s k;
    public final x3b l;
    public final boolean m;
    public final t9h n;

    public v4b(o6b o6bVar, thc thcVar, bic bicVar, osp ospVar, io6 io6Var) {
        Continuation continuation;
        Object next;
        m5b m5bVar;
        o6bVar.getClass();
        thcVar.getClass();
        bicVar.getClass();
        ospVar.getClass();
        io6Var.getClass();
        this.c = o6bVar;
        this.d = thcVar;
        this.e = bicVar;
        this.f = ospVar;
        this.g = io6Var;
        this.h = new z340((byte) 29);
        this.i = new nv5();
        e6x e6xVarO = al6.O(m4b.a);
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
        Iterator it = f5b.a.iterator();
        do {
            continuation = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((x3b) next).a.equals(this.c.a));
        x3b x3bVar = (x3b) next;
        this.l = x3bVar;
        boolean z = x3bVar instanceof isp;
        this.m = z;
        this.n = al6.L(u8h.d, new b7a((byte) 11));
        if (x3bVar == null) {
            e6x e6xVar = this.j;
            k4b k4bVar = new k4b(rr4.l("Experiment not found: ", this.c.a));
            e6xVar.getClass();
            e6xVar.m(null, k4bVar);
            return;
        }
        df1 df1Var = x3bVar.e;
        String str = (String) df1Var.c;
        n5b n5bVar = df1Var instanceof n5b ? (n5b) df1Var : null;
        String strName = (n5bVar == null || (m5bVar = n5bVar.d) == null) ? null : m5bVar.name();
        this.i.getClass();
        j4b j4bVar = new j4b(nv5.p(x3bVar), x3bVar.a, str, strName, x3bVar.c.getKey(), null, false);
        e6x e6xVar2 = this.j;
        l4b l4bVar = new l4b(j4bVar, null, true, new p4b(y9a.b), null);
        e6xVar2.getClass();
        e6xVar2.m(null, l4bVar);
        ln1.f0(a930.G(this), null, null, new s4b(this, x3bVar, continuation, (byte) 2), 3);
        ln1.f0(a930.G(this), null, null, new s4b(this, x3bVar, continuation, (byte) 1), 3);
        if (z) {
            ln1.f0(a930.G(this), null, null, new gw(this, (isp) x3bVar, continuation, (byte) 26), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r7 == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        if (r7 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(defpackage.x3b r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.r4b
            if (r0 == 0) goto L13
            r0 = r7
            r4b r0 = (defpackage.r4b) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            r4b r0 = new r4b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r7)
            goto L59
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r7)
            goto L49
        L35:
            defpackage.hzg.W(r7)
            boolean r7 = r6 instanceof defpackage.isp
            bic r5 = r5.e
            if (r7 == 0) goto L50
            isp r6 = (defpackage.isp) r6
            r0.j = r4
            java.lang.Object r7 = r5.e(r6, r0)
            if (r7 != r1) goto L49
            goto L58
        L49:
            cd20 r7 = (defpackage.cd20) r7
            java.lang.String r5 = r7.getKey()
            return r5
        L50:
            r0.j = r3
            java.lang.Object r7 = r5.c(r6, r0)
            if (r7 != r1) goto L59
        L58:
            return r1
        L59:
            cd20 r7 = (defpackage.cd20) r7
            java.lang.String r5 = r7.getKey()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.B6(x3b, yk6):java.lang.Object");
    }
}
