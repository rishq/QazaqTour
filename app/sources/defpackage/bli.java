package defpackage;

import android.view.View;
import androidx.fragment.app.q;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bli implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bli(els elsVar, dbr dbrVar, als alsVar, els elsVar2, cbr cbrVar, id20 id20Var) {
        this.b = (byte) 18;
        this.c = elsVar;
        this.d = alsVar;
        this.e = elsVar2;
        this.f = cbrVar;
        this.g = id20Var;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:259:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0bee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean, int] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v25 java.lang.Object, still in use, count: 2, list:
          (r2v25 java.lang.Object) from 0x0b84: PHI (r2 I:??) = (r2v22 java.lang.Object), (r2v25 java.lang.Object) binds: [B:255:0x0b83, B:274:0x0b84] A[DONT_GENERATE, DONT_INLINE]
          (r2v25 java.lang.Object) from 0x0b78: CHECK_CAST (b40) (r2v25 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r52, java.lang.Object r53) {
        /*
            Method dump skipped, instruction units count: 3138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bli.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ bli(uvv uvvVar, q qVar, dki dkiVar, View view, uhl uhlVar) {
        this.b = (byte) 26;
        this.c = uvvVar;
        this.d = qVar;
        this.e = dkiVar;
        this.g = view;
        this.f = uhlVar;
    }

    public /* synthetic */ bli(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public /* synthetic */ bli(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }
}
