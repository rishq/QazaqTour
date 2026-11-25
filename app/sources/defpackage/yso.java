package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yso extends lwx implements y3e {
    public final /* synthetic */ byte h = 1;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public /* synthetic */ Object n;
    public /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yso(szs szsVar, eto etoVar, Continuation continuation) {
        super(3, continuation);
        this.o = szsVar;
        this.p = etoVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.p;
        switch (b) {
            case 0:
                yso ysoVar = new yso((szs) this.o, (eto) obj4, (Continuation) obj3);
                ysoVar.n = (uso) obj;
                ysoVar.l = (vso) obj2;
                return ysoVar.invokeSuspend(Unit.a);
            default:
                yso ysoVar2 = new yso((qkz) obj4, (Continuation) obj3);
                ysoVar2.n = (pyi) obj;
                ysoVar2.o = (pyi) obj2;
                return ysoVar2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0283  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4 A[LOOP:2: B:110:0x029e->B:112:0x02a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0387 A[LOOP:0: B:137:0x0381->B:139:0x0387, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:76:0x020b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0228  */
    /* JADX WARN: Code duplicated, block: B:87:0x022c  */
    /* JADX WARN: Code duplicated, block: B:88:0x022f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0232  */
    /* JADX WARN: Code duplicated, block: B:93:0x023e  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v22 java.lang.Object, still in use, count: 2, list:
          (r8v22 java.lang.Object) from 0x027f: PHI (r8 I:??) = (r8v19 java.lang.Object), (r8v22 java.lang.Object) binds: [B:106:0x027e, B:160:0x027f] A[DONT_GENERATE, DONT_INLINE]
          (r8v22 java.lang.Object) from 0x0271: CHECK_CAST (u1p) (r8v22 java.lang.Object)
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
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yso.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yso(qkz qkzVar, Continuation continuation) {
        super(3, continuation);
        this.p = qkzVar;
    }
}
