package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfc extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfc(ggc ggcVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = ggcVar;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new lfc(this.j, obj2, continuation, (byte) 0);
            case 1:
                lfc lfcVar = new lfc((ggc) obj2, this.i, continuation);
                lfcVar.j = obj;
                return lfcVar;
            case 2:
                return new lfc(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new lfc(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new lfc(this.j, continuation, obj2, (byte) 4);
            case 5:
                return new lfc(this.j, obj2, continuation, (byte) 5);
            case 6:
                lfc lfcVar2 = new lfc(obj2, continuation, (byte) 6);
                lfcVar2.j = obj;
                return lfcVar2;
            case 7:
                return new lfc(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new lfc(this.j, obj2, continuation, (byte) 8);
            case 9:
                lfc lfcVar3 = new lfc(obj2, continuation, (byte) 9);
                lfcVar3.j = obj;
                return lfcVar3;
            case 10:
                lfc lfcVar4 = new lfc(obj2, continuation, (byte) 10);
                lfcVar4.j = obj;
                return lfcVar4;
            case 11:
                return new lfc(this.j, continuation, obj2, (byte) 11);
            case 12:
                return new lfc(this.j, continuation, obj2, (byte) 12);
            case 13:
                return new lfc((skd) this.j, (sy0) obj2, continuation, HttpConstants.CR);
            case 14:
                return new lfc(obj2, continuation, (byte) 14);
            case 15:
                return new lfc(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new lfc(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new lfc(this.j, continuation, obj2, (byte) 17);
            case 18:
                return new lfc(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new lfc(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new lfc(this.j, continuation, obj2, (byte) 20);
            case 21:
                return new lfc(this.j, continuation, obj2, (byte) 21);
            case 22:
                return new lfc(this.j, continuation, obj2, (byte) 22);
            case 23:
                return new lfc(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new lfc(this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                lfc lfcVar5 = new lfc(obj2, continuation, (byte) 25);
                lfcVar5.j = obj;
                return lfcVar5;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new lfc(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new lfc(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new lfc(this.j, obj2, continuation, (byte) 28);
            default:
                lfc lfcVar6 = new lfc(obj2, continuation, (byte) 29);
                lfcVar6.j = obj;
                return lfcVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lfc) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((lfc) create((gri) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((lfc) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((lfc) create((bge) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((lfc) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lfc) create((k98) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:321:0x064f  */
    /* JADX WARN: Code duplicated, block: B:325:0x0661  */
    /* JADX WARN: Code duplicated, block: B:327:0x066e  */
    /* JADX WARN: Code duplicated, block: B:328:0x0673  */
    /* JADX WARN: Code duplicated, block: B:335:0x069e A[LOOP:3: B:333:0x0695->B:335:0x069e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:371:0x067a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x065b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x06c7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [vo6] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v57, types: [java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v15 java.lang.Object, still in use, count: 2, list:
          (r4v15 java.lang.Object) from 0x0647: PHI (r4 I:??) = (r4v4 java.lang.Object), (r4v15 java.lang.Object) binds: [B:318:0x0646, B:368:0x0647] A[DONT_GENERATE, DONT_INLINE]
          (r4v15 java.lang.Object) from 0x0639: CHECK_CAST (ggz) (r4v15 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfc(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfc(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfc(Object obj, Continuation continuation, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
