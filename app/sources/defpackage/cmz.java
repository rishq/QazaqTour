package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cmz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cmz(w820 w820Var, Function1 function1, Function0 function0, Function0 function2, int i) {
        this.b = (byte) 8;
        this.d = w820Var;
        this.c = function1;
        this.e = function0;
        this.f = function2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v12 java.lang.Object, still in use, count: 2, list:
          (r2v12 java.lang.Object) from 0x016f: PHI (r2 I:??) = (r2v10 java.lang.Object), (r2v12 java.lang.Object) binds: [B:36:0x016e, B:48:0x016f] A[DONT_GENERATE, DONT_INLINE]
          (r2v12 java.lang.Object) from 0x0165: CHECK_CAST (gf00) (r2v12 java.lang.Object)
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
    public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmz.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ cmz(mvz mvzVar, jvz jvzVar, Function0 function0, o7l o7lVar, int i) {
        this.b = (byte) 2;
        this.d = mvzVar;
        this.f = jvzVar;
        this.e = function0;
        this.c = o7lVar;
    }

    public /* synthetic */ cmz(su00 su00Var, tfg tfgVar, ofy ofyVar, uhl uhlVar) {
        this.b = (byte) 3;
        this.d = su00Var;
        this.e = tfgVar;
        this.f = ofyVar;
        this.c = uhlVar;
    }

    public /* synthetic */ cmz(i1r i1rVar, ujx ujxVar, Function1 function1, Function0 function0, int i) {
        this.b = (byte) 7;
        this.d = i1rVar;
        this.f = ujxVar;
        this.c = function1;
        this.e = function0;
    }

    public /* synthetic */ cmz(zx20 zx20Var, uv9 uv9Var, o7l o7lVar, gh5 gh5Var) {
        this.b = (byte) 10;
        this.d = zx20Var;
        this.e = uv9Var;
        this.c = o7lVar;
        this.f = gh5Var;
    }

    public /* synthetic */ cmz(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = obj4;
    }
}
