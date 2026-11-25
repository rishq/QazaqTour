package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hj00 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jj00 c;

    public /* synthetic */ hj00(jj00 jj00Var, byte b) {
        this.b = b;
        this.c = jj00Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v7 java.lang.Object, still in use, count: 2, list:
          (r5v7 java.lang.Object) from 0x0055: PHI (r5 I:??) = (r5v3 java.lang.Object), (r5v7 java.lang.Object) binds: [B:15:0x0054, B:22:0x0055] A[DONT_GENERATE, DONT_INLINE]
          (r5v7 java.lang.Object) from 0x004d: CHECK_CAST (v0g) (r5v7 java.lang.Object)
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
    @Override // defpackage.add
    public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
        /*
            r3 = this;
            byte r5 = r3.b
            jj00 r3 = r3.c
            switch(r5) {
                case 0: goto L3a;
                default: goto L7;
            }
        L7:
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.b
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r4.c
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L37
            eit r0 = r3.h
            int r4 = r4.intValue()
            java.lang.Object r4 = r5.get(r4)
            v0g r4 = (defpackage.v0g) r4
            java.lang.String r4 = r4.a
            long r1 = r3.g
            r0.getClass()
            r4.getClass()
            hz0 r3 = r0.a
            mit r5 = new mit
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            r5.<init>(r0, r4)
            r3.b(r5)
        L37:
            kotlin.Unit r3 = kotlin.Unit.a
            return r3
        L3a:
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L42:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.next()
            r0 = r5
            v0g r0 = (defpackage.v0g) r0
            boolean r0 = r0.c
            if (r0 == 0) goto L42
            goto L55
        L54:
            r5 = 0
        L55:
            v0g r5 = (defpackage.v0g) r5
            if (r5 == 0) goto L74
            eit r4 = r3.h
            java.lang.String r5 = r5.a
            long r0 = r3.g
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r0)
            r4.getClass()
            r5.getClass()
            hz0 r4 = r4.a
            cit r0 = new cit
            r0.<init>(r3, r5)
            r4.b(r0)
        L74:
            kotlin.Unit r3 = kotlin.Unit.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj00.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
