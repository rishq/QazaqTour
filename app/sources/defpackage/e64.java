package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e64 implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e64(lf7 lf7Var, lj7 lj7Var, uhl uhlVar) {
        this.b = (byte) 7;
        this.c = lf7Var;
        this.e = lj7Var;
        this.d = uhlVar;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0369  */
    /* JADX WARN: Code duplicated, block: B:127:0x036c  */
    /* JADX WARN: Code duplicated, block: B:129:0x036f  */
    /* JADX WARN: Code duplicated, block: B:130:0x037b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0394  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v11 java.lang.Object, still in use, count: 2, list:
          (r1v11 java.lang.Object) from 0x0365: PHI (r1 I:??) = (r1v3 java.lang.Object), (r1v11 java.lang.Object) binds: [B:123:0x0364, B:146:0x0365] A[DONT_GENERATE, DONT_INLINE]
          (r1v11 java.lang.Object) from 0x035d: CHECK_CAST (rn5) (r1v11 java.lang.Object)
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
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e64.invoke():java.lang.Object");
    }

    public /* synthetic */ e64(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
