package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ha0 implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ ha0(Map map, Function1 function1) {
        this.c = map;
        this.d = function1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 java.lang.Object, still in use, count: 2, list:
          (r0v6 java.lang.Object) from 0x002e: PHI (r0 I:??) = (r0v3 java.lang.Object), (r0v6 java.lang.Object) binds: [B:10:0x002d, B:27:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r0v6 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r0v6 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r4) {
        /*
            r3 = this;
            byte r0 = r3.b
            kotlin.jvm.functions.Function1 r1 = r3.d
            java.util.Map r3 = r3.c
            switch(r0) {
                case 0: goto L45;
                default: goto L9;
            }
        L9:
            jl4 r4 = (defpackage.jl4) r4
            java.util.Set r3 = r3.entrySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r3.next()
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r2, r4)
            if (r2 == 0) goto L15
            goto L2e
        L2d:
            r0 = 0
        L2e:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L42
            java.lang.Object r3 = r0.getKey()
            to5 r3 = (defpackage.to5) r3
            if (r3 == 0) goto L42
            n4t r4 = new n4t
            r4.<init>(r3)
            r1.invoke(r4)
        L42:
            kotlin.Unit r3 = kotlin.Unit.a
            return r3
        L45:
            java.util.List r4 = (java.util.List) r4
            r4.getClass()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L55:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L6d
            java.lang.Object r2 = r4.next()
            jl4 r2 = (defpackage.jl4) r2
            java.lang.Object r2 = r3.get(r2)
            u90 r2 = (defpackage.u90) r2
            if (r2 == 0) goto L55
            r0.add(r2)
            goto L55
        L6d:
            bgg r3 = defpackage.isg.d0(r0)
            r1.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha0.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ ha0(Function1 function1, Map map) {
        this.d = function1;
        this.c = map;
    }
}
