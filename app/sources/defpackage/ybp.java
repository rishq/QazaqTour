package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ybp {
    public final wvh a;
    public final dc8 b;
    public final icp c;
    public final ne20 d;
    public final skd e;
    public final xme f;
    public final io6 g;
    public final ofy h;
    public final ti00 i;
    public final kv8 j;
    public final mq50 k;
    public final yif l;

    public ybp(wvh wvhVar, dc8 dc8Var, icp icpVar, ne20 ne20Var, skd skdVar, xme xmeVar, io6 io6Var, ofy ofyVar, ti00 ti00Var, kv8 kv8Var, mq50 mq50Var, yif yifVar) {
        wvhVar.getClass();
        dc8Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        ti00Var.getClass();
        kv8Var.getClass();
        yifVar.getClass();
        this.a = wvhVar;
        this.b = dc8Var;
        this.c = icpVar;
        this.d = ne20Var;
        this.e = skdVar;
        this.f = xmeVar;
        this.g = io6Var;
        this.h = ofyVar;
        this.i = ti00Var;
        this.j = kv8Var;
        this.k = mq50Var;
        this.l = yifVar;
    }

    public final Object a(long j, lwx lwxVar) {
        return ln1.K0(this.g, new mbp(this, j, null, (byte) 0), lwxVar);
    }

    public final Object b(long j, lwx lwxVar) {
        Object objK0 = ln1.K0(this.g, new mbp(this, j, null, (byte) 1), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public final ycd c() {
        return p45.G(ut3.g0(this.d.j(), mwr.F(this.b.a, false, new String[]{"table_park"}, new tt7((byte) 25)), ((zif) this.l).a(ffe.b), new nbp(this, null)), this.g);
    }

    public final Object d(long j, yk6 yk6Var) {
        return ln1.K0(this.g, new z32((Object) this, j, (Continuation) null, (byte) 5), yk6Var);
    }

    public final ycd e() {
        return p45.G(j740.v(ut3.g0(mwr.F(this.b.a, false, new String[]{"table_park"}, new tt7((byte) 25)), this.d.j(), ((zif) this.l).a(ffe.b), new obp(this, null))), this.g);
    }

    public final nfd f() {
        return new nfd(c(), mwr.F(this.b.a, false, new String[]{"table_join_park_to_trail"}, new tt7((byte) 21)), new e6m(3, (Continuation) null, (byte) 11));
    }

    public final ycd g(long j) {
        ne20 ne20Var = this.d;
        y830 y830Var = (y830) ((wvh) ne20Var.c).get();
        return p45.G(ut3.g0(new f930(s9j.D(y830Var.c.E(), x9j.W(j)), ne20Var, (byte) 0), mwr.F(this.b.a, false, new String[]{"table_park"}, new ub8(j, (byte) 4)), ((zif) this.l).a(ffe.b), new pbp(this, j, null)), this.g);
    }

    public final ycd h(long j) {
        d1o d1oVar = new d1o(new rj4(mwr.F(this.b.a, false, new String[]{"table_join_park_to_trail"}, new ub8(j, (byte) 6)), this, j, (byte) 4), this, (byte) 10);
        int i = ued.a;
        return p45.G(new w8b(d1oVar, (byte) 2), this.g);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (r0 == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(long r13, defpackage.yk6 r15) {
        /*
            r12 = this;
            boolean r1 = r15 instanceof defpackage.vbp
            if (r1 == 0) goto L14
            r1 = r15
            vbp r1 = (defpackage.vbp) r1
            int r5 = r1.k
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L14
            int r5 = r5 - r6
            r1.k = r5
        L12:
            r6 = r1
            goto L1a
        L14:
            vbp r1 = new vbp
            r1.<init>(r12, r15)
            goto L12
        L1a:
            java.lang.Object r0 = r6.i
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r6.k
            r8 = 0
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L39
            if (r1 == r10) goto L33
            if (r1 != r9) goto L2d
            defpackage.hzg.W(r0)
            goto L76
        L2d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r8
        L33:
            long r3 = r6.h
            defpackage.hzg.W(r0)
            goto L65
        L39:
            defpackage.hzg.W(r0)
            dc8 r0 = r12.b
            bvt r0 = r0.a
            java.lang.String r1 = "table_join_park_to_trail"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            ub8 r5 = new ub8
            r11 = 6
            r5.<init>(r13, r11)
            r11 = 0
            dgd r1 = defpackage.mwr.F(r0, r11, r1, r5)
            rj4 r0 = new rj4
            r5 = 4
            r2 = r12
            r3 = r13
            r0.<init>(r1, r2, r3, r5)
            r6.h = r13
            r6.k = r10
            java.lang.Object r0 = defpackage.cn3.O(r0, r6)
            if (r0 != r7) goto L64
            goto L75
        L64:
            r3 = r13
        L65:
            q6p r0 = (defpackage.q6p) r0
            if (r0 == 0) goto L79
            long r0 = r0.a
            r6.h = r3
            r6.k = r9
            java.lang.Object r0 = r12.d(r0, r6)
            if (r0 != r7) goto L76
        L75:
            return r7
        L76:
            e60 r0 = (defpackage.e60) r0
            return r0
        L79:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybp.i(long, yk6):java.lang.Object");
    }

    public final Object j(php phpVar, lwx lwxVar) {
        Object objK0 = ln1.K0(this.g, new rhm(this, phpVar, null, (byte) 25), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
