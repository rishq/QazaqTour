package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6b extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6b(boolean z, ekb ekbVar, acb acbVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 14;
        this.i = z;
        this.j = ekbVar;
        this.k = acbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new v6b(obj3, obj2, continuation, (byte) 0);
            case 1:
                return new v6b(obj3, obj2, continuation, (byte) 1);
            case 2:
                return new v6b(obj3, obj2, continuation, (byte) 2);
            case 3:
                return new v6b(obj3, obj2, continuation, (byte) 3);
            case 4:
                return new v6b(obj3, continuation, obj2, (byte) 4);
            case 5:
                return new v6b(obj3, obj2, continuation, (byte) 5);
            case 6:
                return new v6b(obj3, continuation, obj2, (byte) 6);
            case 7:
                return new v6b(obj3, continuation, obj2, (byte) 7);
            case 8:
                return new v6b(obj3, continuation, obj2, (byte) 8);
            case 9:
                return new v6b(obj3, obj2, continuation, (byte) 9);
            case 10:
                return new v6b(obj3, continuation, obj2, (byte) 10);
            case 11:
                return new v6b(obj3, obj2, continuation, (byte) 11);
            case 12:
                return new v6b(obj3, obj2, continuation, (byte) 12);
            case 13:
                return new v6b(obj3, obj2, continuation, HttpConstants.CR);
            case 14:
                return new v6b(this.i, (ekb) obj3, (acb) obj2, continuation);
            case 15:
                return new v6b(obj3, continuation, obj2, (byte) 15);
            case 16:
                return new v6b(obj3, continuation, obj2, (byte) 16);
            case 17:
                return new v6b(obj3, continuation, obj2, (byte) 17);
            case 18:
                return new v6b(obj3, obj2, continuation, (byte) 18);
            case 19:
                v6b v6bVar = new v6b(obj3, obj2, continuation, (byte) 19);
                v6bVar.i = ((Boolean) obj).booleanValue();
                return v6bVar;
            case 20:
                return new v6b(obj3, obj2, continuation, (byte) 20);
            case 21:
                return new v6b(obj3, continuation, obj2, (byte) 21);
            case 22:
                return new v6b(obj3, obj2, continuation, (byte) 22);
            case 23:
                return new v6b(obj3, obj2, continuation, (byte) 23);
            case 24:
                return new v6b(obj3, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new v6b(obj3, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new v6b(obj3, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new v6b(obj3, continuation, obj2, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new v6b(obj3, continuation, obj2, (byte) 28);
            default:
                return new v6b(obj3, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((v6b) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((v6b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:196:0x046e  */
    /* JADX WARN: Code duplicated, block: B:293:0x061f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0622  */
    /* JADX WARN: Code duplicated, block: B:297:0x0653  */
    /* JADX WARN: Code duplicated, block: B:302:0x0669  */
    /* JADX WARN: Code duplicated, block: B:303:0x066c  */
    /* JADX WARN: Code duplicated, block: B:305:0x067c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0664 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:? A[LOOP:3: B:295:0x064d->B:347:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
          (r3v7 java.lang.Object) from 0x061b: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:290:0x061a, B:342:0x061b] A[DONT_GENERATE, DONT_INLINE]
          (r3v7 java.lang.Object) from 0x060f: CHECK_CAST (kw2) (r3v7 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6b(Object obj, Continuation continuation, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6b(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
