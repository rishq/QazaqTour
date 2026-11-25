package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r2n {
    public final k2n a;
    public final io6 b;
    public final ofy c;

    public r2n(k2n k2nVar, io6 io6Var, ofy ofyVar) {
        this.a = k2nVar;
        this.b = io6Var;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bf, code lost:
    
        if (r5.emit(r2, r7) == r8) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.add r15, defpackage.o2n r16, java.lang.String r17, kotlin.jvm.functions.Function2 r18, kotlin.jvm.functions.Function1 r19, defpackage.yk6 r20) {
        /*
            r14 = this;
            r0 = r20
            boolean r1 = r0 instanceof defpackage.q2n
            if (r1 == 0) goto L16
            r1 = r0
            q2n r1 = (defpackage.q2n) r1
            int r2 = r1.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r4
            if (r5 == 0) goto L16
            int r2 = r2 - r4
            r1.n = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            q2n r1 = new q2n
            r1.<init>(r14, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.l
            vo6 r8 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r7.n
            r9 = 2
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L42
            if (r1 == r10) goto L36
            if (r1 != r9) goto L30
            defpackage.hzg.W(r0)
            goto Lc2
        L30:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r11
        L36:
            kotlin.jvm.functions.Function1 r1 = r7.k
            java.lang.String r2 = r7.j
            o2n r4 = r7.i
            add r5 = r7.h
            defpackage.hzg.W(r0)
            goto L6b
        L42:
            defpackage.hzg.W(r0)
            long r12 = r16.m576getTimeoutUwyO8pc()
            x61 r0 = new x61
            r6 = 0
            r3 = r14
            r5 = r15
            r4 = r16
            r2 = r17
            r1 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.h = r15
            r7.i = r4
            r7.j = r2
            r1 = r19
            r7.k = r1
            r7.n = r10
            java.lang.Object r0 = defpackage.isi.a0(r12, r0, r7)
            if (r0 != r8) goto L6a
            goto Lc1
        L6a:
            r5 = r15
        L6b:
            n2n r0 = (defpackage.n2n) r0
            if (r0 != 0) goto L9f
            java.lang.String r6 = r4.name()
            long r12 = r4.m576getTimeoutUwyO8pc()
            java.lang.String r4 = defpackage.wu9.r(r12)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r6)
            java.lang.String r6 = " timed out after "
            r10.append(r6)
            r10.append(r4)
            java.lang.String r4 = "ms (taskId="
            r10.append(r4)
            r10.append(r2)
            java.lang.String r2 = ")"
            r10.append(r2)
            java.lang.String r2 = r10.toString()
            r14.b(r2)
        L9f:
            k3n r2 = new k3n
            if (r0 != 0) goto Laa
            m2n r0 = new m2n
            a2n r3 = defpackage.a2n.a
            r0.<init>(r3)
        Laa:
            java.lang.Object r0 = r1.invoke(r0)
            r2.<init>(r0)
            r7.h = r11
            r7.i = r11
            r7.j = r11
            r7.k = r11
            r7.n = r9
            java.lang.Object r0 = r5.emit(r2, r7)
            if (r0 != r8) goto Lc2
        Lc1:
            return r8
        Lc2:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r2n.a(add, o2n, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, yk6):java.lang.Object");
    }

    public final void b(String str) {
        t2n t2nVar = t2n.b;
        ofy ofyVar = this.c;
        ofyVar.f(t2nVar);
        try {
            tfj.k(new laz(ofyVar, t2nVar).d, "NigelRouteAssistantService", str, null, null, null, 28);
            ofyVar.c(t2nVar);
        } catch (Exception e) {
            ofyVar.e(t2nVar);
            throw e;
        }
    }
}
