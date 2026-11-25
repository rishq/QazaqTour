package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hhb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q3c c;

    public /* synthetic */ hhb(q3c q3cVar, byte b) {
        this.b = b;
        this.c = q3cVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 java.lang.Object, still in use, count: 2, list:
          (r0v4 java.lang.Object) from 0x0080: PHI (r0 I:??) = (r0v2 java.lang.Object), (r0v4 java.lang.Object) binds: [B:26:0x007f, B:33:0x0080] A[DONT_GENERATE, DONT_INLINE]
          (r0v4 java.lang.Object) from 0x0076: CHECK_CAST (ijp) (r0v4 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            byte r0 = r4.b
            r1 = 1
            r2 = 0
            q3c r4 = r4.c
            switch(r0) {
                case 0: goto L43;
                case 1: goto L33;
                case 2: goto L2d;
                case 3: goto L27;
                case 4: goto Lf;
                default: goto L9;
            }
        L9:
            defpackage.q3c.d7(r4, r1)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        Lf:
            v2y r4 = r4.P1
            java.lang.Object r4 = r4.getValue()
            a4y r4 = (defpackage.a4y) r4
            v93 r4 = r4.h
            r4.getClass()
            vf3 r0 = new vf3
            r1 = 5
            r0.<init>(r4, r1)
            nhn r4 = defpackage.xc5.b(r0)
            return r4
        L27:
            r4.e7(r1)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L2d:
            r4.e7(r2)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L33:
            r4.getClass()
            n0c r0 = new n0c
            r0.<init>(r4, r2, r2)
            b6x r4 = r4.d
            r4.I4(r0)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L43:
            lgb r4 = r4.H1
            g1s r4 = r4.f
            c6x r4 = r4.b
            java.lang.Object r4 = r4.getValue()
            bgb r4 = (defpackage.bgb) r4
            r4.getClass()
            agb r4 = defpackage.ta20.v(r4)
            if (r4 == 0) goto L5f
            zfb r4 = r4.a
            if (r4 == 0) goto L5f
            tfg r4 = r4.c
            goto L65
        L5f:
            x8k[] r4 = new defpackage.x8k[r2]
            tfg r4 = defpackage.isg.H(r4)
        L65:
            java.util.List r4 = r4.b
            java.util.Iterator r4 = r4.iterator()
        L6b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r4.next()
            r3 = r0
            ijp r3 = (defpackage.ijp) r3
            boolean r3 = r3.e()
            if (r3 == 0) goto L6b
            goto L80
        L7f:
            r0 = 0
        L80:
            if (r0 == 0) goto L83
            goto L84
        L83:
            r1 = r2
        L84:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhb.invoke():java.lang.Object");
    }
}
