package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w3x extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ b4x l;
    public final /* synthetic */ m22 m;
    public ogk n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3x(Continuation continuation, b4x b4xVar, m22 m22Var) {
        super(3, continuation);
        this.l = b4xVar;
        this.m = m22Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        w3x w3xVar = new w3x((Continuation) obj3, this.l, this.m);
        w3xVar.j = (add) obj;
        w3xVar.k = obj2;
        return w3xVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b1, code lost:
    
        if (defpackage.uq50.B(r8, r1, r19) == r9) goto L23;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            b4x r2 = r0.l
            io6 r7 = r2.g
            add r8 = r0.j
            java.lang.Object r1 = r0.k
            vo6 r9 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r0.i
            r10 = 2
            r4 = 1
            r11 = 0
            if (r3 == 0) goto L2a
            if (r3 == r4) goto L22
            if (r3 != r10) goto L1c
            defpackage.hzg.W(r20)
            goto Lb4
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r11
        L22:
            ogk r1 = r0.n
            add r8 = r0.h
            defpackage.hzg.W(r20)
            goto L78
        L2a:
            defpackage.hzg.W(r20)
            r3 = r1
            s0k r3 = (defpackage.s0k) r3
            if (r3 != 0) goto L35
            w9a r1 = defpackage.w9a.b
            goto La3
        L35:
            ogk r12 = new ogk
            long r13 = r3.b
            long r5 = r3.a
            java.lang.String r1 = r3.c
            njk r18 = defpackage.njk.Zoom0to16
            r17 = r1
            r15 = r5
            r12.<init>(r13, r15, r17, r18)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "search layer bundles for key: "
            r1.<init>(r5)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            java.lang.String r5 = "StartMapDownloadForBounds"
            defpackage.y.e(r5, r1)
            r0.j = r11
            r0.k = r11
            r0.h = r8
            r0.n = r12
            r0.i = r4
            c1w r1 = new c1w
            r6 = 0
            m22 r5 = r0.m
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r1 = defpackage.ln1.K0(r7, r1, r0)
            if (r1 != r9) goto L72
            goto L74
        L72:
            kotlin.Unit r1 = kotlin.Unit.a
        L74:
            if (r1 != r9) goto L77
            goto Lb3
        L77:
            r1 = r12
        L78:
            rgk r2 = r2.a
            m4w r2 = r2.g
            kotlin.coroutines.h r3 = kotlin.coroutines.h.b
            vf3 r2 = defpackage.cn1.j(r2, r3)
            q0b r3 = defpackage.tvu.a
            ehn r2 = r2.w(r3)
            nhn r3 = new nhn
            r4 = 0
            r3.<init>(r2, r4)
            nw3 r2 = defpackage.cn1.i(r3)
            ycd r2 = defpackage.p45.G(r2, r7)
            nrv r3 = new nrv
            r4 = 6
            r3.<init>(r2, r1, r4)
            vpn r1 = new vpn
            r2 = 10
            r1.<init>(r3, r2)
        La3:
            r0.j = r11
            r0.k = r11
            r0.h = r11
            r0.n = r11
            r0.i = r10
            java.lang.Object r0 = defpackage.uq50.B(r8, r1, r0)
            if (r0 != r9) goto Lb4
        Lb3:
            return r9
        Lb4:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
