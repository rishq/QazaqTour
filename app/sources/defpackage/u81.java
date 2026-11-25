package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u81 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ u81(List list, boolean z, Function0 function0, Function1 function1) {
        this.b = (byte) 2;
        this.e = list;
        this.c = z;
        this.d = function0;
        this.f = function1;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:192:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:193:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:194:0x06fc  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v22 java.lang.Object, still in use, count: 2, list:
          (r2v22 java.lang.Object) from 0x06dc: PHI (r2 I:??) = (r2v18 java.lang.Object), (r2v22 java.lang.Object) binds: [B:187:0x06da, B:232:0x06dc] A[DONT_GENERATE, DONT_INLINE]
          (r2v22 java.lang.Object) from 0x06cf: CHECK_CAST (cmc$b) (r2v22 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 1952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.invoke(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ u81(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
        this.f = obj3;
    }

    public /* synthetic */ u81(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ u81(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = z;
    }

    public /* synthetic */ u81(boolean z, Object obj, Object obj2, uhl uhlVar, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
        this.f = uhlVar;
    }
}
