package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ijb extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijb(cmd cmdVar) {
        super(0, cmdVar, cmd.class, "invalidateNodes", "invalidateNodes()V", 0);
        this.b = (byte) 27;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0267  */
    /* JADX WARN: Code duplicated, block: B:121:0x0269  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:199:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[LOOP:0: B:13:0x0049->B:23:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0137 A[LOOP:4: B:61:0x0107->B:71:0x0137, LOOP_END] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v7 java.lang.Object, still in use, count: 2, list:
          (r10v7 java.lang.Object) from 0x049b: PHI (r10 I:??) = (r10v2 java.lang.Object), (r10v7 java.lang.Object) binds: [B:170:0x049a, B:230:0x049b] A[DONT_GENERATE, DONT_INLINE]
          (r10v7 java.lang.Object) from 0x048f: CHECK_CAST (h50) (r10v7 java.lang.Object)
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
            Method dump skipped, instruction units count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijb.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ijb(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijb(mnd mndVar) {
        super(0, mndVar, mnd.class, "requestFocus", "requestFocus()Z", 0);
        this.b = (byte) 28;
    }
}
