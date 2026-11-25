package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class adb extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ adb(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:170:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:193:0x0575  */
    /* JADX WARN: Code duplicated, block: B:195:0x0582  */
    /* JADX WARN: Code duplicated, block: B:196:0x0587  */
    /* JADX WARN: Code duplicated, block: B:197:0x058a  */
    /* JADX WARN: Code duplicated, block: B:198:0x058d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0590  */
    /* JADX WARN: Code duplicated, block: B:200:0x0593  */
    /* JADX WARN: Code duplicated, block: B:201:0x0596  */
    /* JADX WARN: Code duplicated, block: B:202:0x0599  */
    /* JADX WARN: Code duplicated, block: B:203:0x059c  */
    /* JADX WARN: Code duplicated, block: B:204:0x059f  */
    /* JADX WARN: Code duplicated, block: B:207:0x05ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:213:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:215:0x05db  */
    /* JADX WARN: Code duplicated, block: B:218:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:223:0x0601  */
    /* JADX WARN: Code duplicated, block: B:224:0x0606  */
    /* JADX WARN: Code duplicated, block: B:226:0x0614  */
    /* JADX WARN: Code duplicated, block: B:227:0x0624  */
    /* JADX WARN: Code duplicated, block: B:229:0x0632  */
    /* JADX WARN: Code duplicated, block: B:231:0x0636  */
    /* JADX WARN: Code duplicated, block: B:232:0x0643  */
    /* JADX WARN: Code duplicated, block: B:233:0x0653  */
    /* JADX WARN: Code duplicated, block: B:235:0x0659  */
    /* JADX WARN: Code duplicated, block: B:236:0x065d  */
    /* JADX WARN: Code duplicated, block: B:238:0x066b  */
    /* JADX WARN: Code duplicated, block: B:239:0x066e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0671  */
    /* JADX WARN: Code duplicated, block: B:243:0x067c  */
    /* JADX WARN: Code duplicated, block: B:245:0x067f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0683  */
    /* JADX WARN: Code duplicated, block: B:248:0x0689  */
    /* JADX WARN: Code duplicated, block: B:249:0x068d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v23, types: [bl20, java.lang.Object, q3c] */
    /* JADX WARN: Type inference failed for: r3v19, types: [e6x] */
    /* JADX WARN: Type inference failed for: r4v11, types: [bit] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [ait] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v57 java.lang.Object, still in use, count: 2, list:
          (r1v57 java.lang.Object) from 0x04c9: PHI (r1 I:??) = (r1v51 java.lang.Object), (r1v57 java.lang.Object) binds: [B:167:0x04c8, B:293:0x04c9] A[DONT_GENERATE, DONT_INLINE]
          (r1v57 java.lang.Object) from 0x04bb: CHECK_CAST (h50) (r1v57 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.adb.invoke(java.lang.Object):java.lang.Object");
    }
}
