package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class egn implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ egn(n0p n0pVar, xyu xyuVar) {
        this.b = (byte) 11;
        this.c = n0pVar;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v17, types: [nnx] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v7 java.lang.Object, still in use, count: 2, list:
          (r10v7 java.lang.Object) from 0x0181: PHI (r10 I:??) = (r10v4 java.lang.Object), (r10v7 java.lang.Object) binds: [B:72:0x0180, B:199:0x0181] A[DONT_GENERATE, DONT_INLINE]
          (r10v7 java.lang.Object) from 0x0171: CHECK_CAST (java.lang.Enum) (r10v7 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 2030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.egn.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ egn(i3r i3rVar, ji8 ji8Var) {
        this.b = (byte) 26;
        this.c = ji8Var;
    }

    public /* synthetic */ egn(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
