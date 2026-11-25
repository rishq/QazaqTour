package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class suu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ suu(qsv qsvVar, long j, String str) {
        this.b = (byte) 19;
        this.c = qsvVar;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x025f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0263  */
    /* JADX WARN: Code duplicated, block: B:73:0x0267  */
    /* JADX WARN: Code duplicated, block: B:74:0x0269  */
    /* JADX WARN: Code duplicated, block: B:76:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0275 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0277 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x027b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x027f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0293  */
    /* JADX WARN: Code duplicated, block: B:84:0x0297  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [uhl, w5x] */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.String] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 java.lang.Object, still in use, count: 2, list:
          (r11v16 java.lang.Object) from 0x0259: PHI (r11 I:??) = (r11v9 java.lang.Object), (r11v16 java.lang.Object) binds: [B:66:0x0258, B:170:0x0259] A[DONT_GENERATE, DONT_INLINE]
          (r11v16 java.lang.Object) from 0x024b: CHECK_CAST (hnv) (r11v16 java.lang.Object)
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
            Method dump skipped, instruction units count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.suu.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ suu(qsv qsvVar, lbr lbrVar, long j) {
        this.b = (byte) 18;
        this.c = qsvVar;
        this.d = lbrVar;
    }

    public /* synthetic */ suu(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
