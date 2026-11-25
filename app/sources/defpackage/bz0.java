package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bz0 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bz0(long j, Object obj, byte b) {
        this.b = b;
        this.c = j;
        this.d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v40 java.lang.Object, still in use, count: 2, list:
          (r2v40 java.lang.Object) from 0x0152: PHI (r2 I:??) = (r2v36 java.lang.Object), (r2v40 java.lang.Object) binds: [B:43:0x0151, B:212:0x0152] A[DONT_GENERATE, DONT_INLINE]
          (r2v40 java.lang.Object) from 0x0148: CHECK_CAST (qz1) (r2v40 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r28) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ bz0(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }

    public /* synthetic */ bz0(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj2;
        this.c = j;
    }
}
