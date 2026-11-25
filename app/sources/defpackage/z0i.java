package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z0i implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1i c;
    public final /* synthetic */ int d;

    public /* synthetic */ z0i(e1i e1iVar, int i, byte b) {
        this.b = b;
        this.c = e1iVar;
        this.d = i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v6 java.lang.Object, still in use, count: 2, list:
          (r4v6 java.lang.Object) from 0x0036: PHI (r4 I:??) = (r4v1 java.lang.Object), (r4v6 java.lang.Object) binds: [B:10:0x0035, B:31:0x0036] A[DONT_GENERATE, DONT_INLINE]
          (r4v6 java.lang.Object) from 0x002e: CHECK_CAST (t0i) (r4v6 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.b
            r1 = 0
            int r2 = r6.d
            e1i r6 = r6.c
            switch(r0) {
                case 0: goto L87;
                default: goto La;
            }
        La:
            rdt r7 = (defpackage.rdt) r7
            r7.getClass()
            r6.getClass()
            s0i r6 = r6.h()
            r6.getClass()
            int r0 = r6.l
            java.util.List r3 = r6.k
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L23:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L35
            java.lang.Object r4 = r3.next()
            r5 = r4
            t0i r5 = (defpackage.t0i) r5
            int r5 = r5.a
            if (r5 != r2) goto L23
            goto L36
        L35:
            r4 = r1
        L36:
            t0i r4 = (defpackage.t0i) r4
            if (r4 == 0) goto L54
            int r1 = r4.o
            int r1 = r1 - r0
            float r1 = (float) r1
            int r2 = r4.p
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r2 = r2 + r1
            long r4 = r6.f()
            r1 = 32
            long r4 = r4 >> r1
            int r1 = (int) r4
            float r1 = (float) r1
            float r1 = r1 / r3
            float r2 = r2 - r1
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
        L54:
            r2 = 1063339950(0x3f6147ae, float:0.88)
            if (r1 == 0) goto L7e
            float r1 = r1.floatValue()
            float r1 = java.lang.Math.abs(r1)
            int r6 = r6.m
            int r6 = r6 - r0
            float r6 = (float) r6
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            float r0 = r0 * r6
            float r6 = r6 - r0
            float r0 = r6 - r1
            float r0 = java.lang.Math.abs(r0)
            float r0 = r0 / r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r0 = r6 - r0
            r1 = 1039516304(0x3df5c290, float:0.120000005)
            float r0 = r0 * r1
            float r6 = r6 - r0
            float r2 = java.lang.Math.max(r6, r2)
        L7e:
            r7.s(r2)
            r7.v(r2)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L87:
            xzh r7 = (defpackage.xzh) r7
            go8 r6 = r6.a
            wpw r0 = defpackage.eo1.v()
            if (r0 == 0) goto L95
            kotlin.jvm.functions.Function1 r1 = r0.e()
        L95:
            wpw r3 = defpackage.eo1.C(r0)
            defpackage.eo1.H(r0, r3, r1)
            r6.getClass()
            int r6 = r7.a
            r0 = -1
            if (r6 != r0) goto La5
            r6 = 2
        La5:
            r0 = 0
        La6:
            if (r0 >= r6) goto Lb0
            int r1 = r2 + r0
            r7.a(r1)
            int r0 = r0 + 1
            goto La6
        Lb0:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z0i.invoke(java.lang.Object):java.lang.Object");
    }
}
