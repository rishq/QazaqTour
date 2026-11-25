package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ekb extends bl20 implements a6x, pjb {
    public final /* synthetic */ b6x c;
    public final pw5 d;
    public final m45 e;
    public final anc f;
    public final yif g;
    public final hz0 h;
    public final dg10 i;
    public final s9 j;
    public final ype k;
    public final kx50 l;
    public final anc m;
    public final zd8 n;
    public final ofy o;
    public final zct p;
    public final aa9 q;
    public final v2y r;
    public final c6x s;
    public y1x t;
    public final caz u;

    public ekb(pw5 pw5Var, m45 m45Var, anc ancVar, yif yifVar, hz0 hz0Var, dg10 dg10Var, s9 s9Var, ype ypeVar, kx50 kx50Var, anc ancVar2, zd8 zd8Var, ofy ofyVar, zct zctVar, aa9 aa9Var) {
        yifVar.getClass();
        hz0Var.getClass();
        s9Var.getClass();
        ypeVar.getClass();
        zd8Var.getClass();
        ofyVar.getClass();
        zctVar.getClass();
        this.c = new b6x(gkb.b);
        this.d = pw5Var;
        this.e = m45Var;
        this.f = ancVar;
        this.g = yifVar;
        this.h = hz0Var;
        this.i = dg10Var;
        this.j = s9Var;
        this.k = ypeVar;
        this.l = kx50Var;
        this.m = ancVar2;
        this.n = zd8Var;
        this.o = ofyVar;
        this.p = zctVar;
        this.q = aa9Var;
        this.r = myh.b(new p37(this, (byte) 26));
        this.s = zctVar.offlineRetryStateFlow(a930.G(this));
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u, e3o.t};
        dazVar.getClass();
        this.u = new caz("ExploreOfflineSheetViewModel", nfyVarArr);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r12 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b6, code lost:
    
        if (r9 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(defpackage.laz r10, boolean r11, defpackage.yk6 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.ckb
            if (r0 == 0) goto L13
            r0 = r12
            ckb r0 = (defpackage.ckb) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ckb r0 = new ckb
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r12)
            goto Lb9
        L2c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r5
        L32:
            boolean r11 = r0.i
            laz r10 = r0.h
            defpackage.hzg.W(r12)
            goto L4e
        L3a:
            defpackage.hzg.W(r12)
            if (r11 == 0) goto L51
            r0.h = r10
            r0.i = r11
            r0.l = r4
            anc r12 = r9.f
            java.lang.Object r12 = r12.t(r0)
            if (r12 != r1) goto L4e
            goto Lb8
        L4e:
            vie r12 = (defpackage.vie) r12
            goto L52
        L51:
            r12 = r5
        L52:
            m45 r2 = r9.e
            java.lang.Object r6 = r2.b
            ya30 r6 = (defpackage.ya30) r6
            qty r6 = (defpackage.qty) r6
            dgd r6 = r6.c()
            qm r7 = new qm
            r8 = 9
            r7.<init>(r6, r12, r2, r8)
            java.lang.Object r12 = r2.i
            io6 r12 = (defpackage.io6) r12
            ycd r12 = defpackage.p45.G(r7, r12)
            v8 r2 = new v8
            r6 = 20
            r2.<init>(r10, r5, r6)
            xdd r6 = new xdd
            r6.<init>(r12, r2, r4)
            v8 r12 = new v8
            r2 = 19
            r12.<init>(r5, r9, r2)
            oh4 r12 = defpackage.ued.c(r6, r12)
            kx50 r2 = r9.l
            p2d r2 = r2.l()
            ycd r2 = defpackage.j740.v(r2)
            dkb r6 = defpackage.dkb.b
            tcb r7 = new tcb
            r8 = 3
            r7.<init>(r10, r9, r8)
            r0.h = r5
            r0.i = r11
            r0.l = r3
            ycd[] r9 = new defpackage.ycd[r3]
            r10 = 0
            r9[r10] = r12
            r9[r4] = r2
            va6 r10 = defpackage.va6.e
            ted r11 = new ted
            r12 = 4
            r11.<init>(r6, r5, r12)
            java.lang.Object r9 = defpackage.ln1.H(r7, r11, r0, r10, r9)
            vo6 r10 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r9 != r10) goto Lb4
            goto Lb6
        Lb4:
            kotlin.Unit r9 = kotlin.Unit.a
        Lb6:
            if (r9 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ekb.B6(laz, boolean, yk6):java.lang.Object");
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (ikb) this.c.U4();
    }
}
