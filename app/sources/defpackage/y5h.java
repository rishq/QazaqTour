package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class y5h implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public y5h(byh byhVar, rns rnsVar, els elsVar) {
        this.b = (byte) 10;
        this.c = byhVar;
        this.d = elsVar;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x024d  */
    /* JADX WARN: Code duplicated, block: B:92:0x024f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v22 java.lang.Object, still in use, count: 2, list:
          (r3v22 java.lang.Object) from 0x0249: PHI (r3 I:??) = (r3v18 java.lang.Object), (r3v22 java.lang.Object) binds: [B:88:0x0248, B:156:0x0249] A[DONT_GENERATE, DONT_INLINE]
          (r3v22 java.lang.Object) from 0x023b: CHECK_CAST (igh) (r3v22 java.lang.Object)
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
            Method dump skipped, instruction units count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5h.invoke():java.lang.Object");
    }

    public /* synthetic */ y5h(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
