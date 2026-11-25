package defpackage;

import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ay5 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay5(zks zksVar, Function0 function0, fy5 fy5Var, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 0;
        this.j = zksVar;
        this.k = function0;
        this.l = fy5Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        Object obj5 = this.k;
        switch (b) {
            case 0:
                ay5 ay5Var = new ay5((zks) this.j, (Function0) obj5, (fy5) obj4, (Continuation) obj3);
                ay5Var.i = (Throwable) obj2;
                return ay5Var.invokeSuspend(Unit.a);
            case 1:
                ay5 ay5Var2 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 1);
                ay5Var2.i = (p0p) obj;
                ay5Var2.j = (ld6) obj2;
                return ay5Var2.invokeSuspend(Unit.a);
            case 2:
                ay5 ay5Var3 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 2);
                ay5Var3.i = (HashMap) obj;
                ay5Var3.j = (HashMap) obj2;
                return ay5Var3.invokeSuspend(Unit.a);
            case 3:
                ay5 ay5Var4 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 3);
                ay5Var4.i = (List) obj;
                ay5Var4.j = (List) obj2;
                return ay5Var4.invokeSuspend(Unit.a);
            case 4:
                ay5 ay5Var5 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 4);
                ay5Var5.i = (Boolean) obj;
                ay5Var5.j = (lxm) obj2;
                return ay5Var5.invokeSuspend(Unit.a);
            case 5:
                ay5 ay5Var6 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 5);
                ay5Var6.i = (List) obj;
                ay5Var6.j = (d4y) obj2;
                return ay5Var6.invokeSuspend(Unit.a);
            default:
                ay5 ay5Var7 = new ay5(obj5, obj4, (Continuation) obj3, (byte) 6);
                ay5Var7.i = (ue3) obj;
                ay5Var7.j = (List) obj2;
                return ay5Var7.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x03dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x03de  */
    /* JADX WARN: Code duplicated, block: B:167:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:172:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:177:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:182:0x0405  */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v15 java.lang.Object, still in use, count: 2, list:
          (r11v15 java.lang.Object) from 0x02dc: PHI (r11 I:??) = (r11v12 java.lang.Object), (r11v15 java.lang.Object) binds: [B:117:0x02db, B:217:0x02dc] A[DONT_GENERATE, DONT_INLINE]
          (r11v15 java.lang.Object) from 0x02cc: CHECK_CAST (s0k) (r11v15 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 1204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay5(Object obj, Object obj2, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }
}
