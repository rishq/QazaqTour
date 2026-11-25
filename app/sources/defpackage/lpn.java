package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lpn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lpn(byte b) {
        super(2, null);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                lpn lpnVar = new lpn(2, continuation, (byte) 0);
                lpnVar.i = obj;
                return lpnVar;
            case 1:
                lpn lpnVar2 = new lpn(2, continuation, (byte) 1);
                lpnVar2.i = obj;
                return lpnVar2;
            case 2:
                lpn lpnVar3 = new lpn(2, continuation, (byte) 2);
                lpnVar3.i = obj;
                return lpnVar3;
            case 3:
                lpn lpnVar4 = new lpn(2, continuation, (byte) 3);
                lpnVar4.i = obj;
                return lpnVar4;
            case 4:
                lpn lpnVar5 = new lpn(2, continuation, (byte) 4);
                lpnVar5.i = obj;
                return lpnVar5;
            case 5:
                lpn lpnVar6 = new lpn(2, continuation, (byte) 5);
                lpnVar6.i = obj;
                return lpnVar6;
            case 6:
                lpn lpnVar7 = new lpn(2, continuation, (byte) 6);
                lpnVar7.i = obj;
                return lpnVar7;
            case 7:
                lpn lpnVar8 = new lpn(2, continuation, (byte) 7);
                lpnVar8.i = obj;
                return lpnVar8;
            case 8:
                lpn lpnVar9 = new lpn(2, continuation, (byte) 8);
                lpnVar9.i = obj;
                return lpnVar9;
            case 9:
                lpn lpnVar10 = new lpn(2, continuation, (byte) 9);
                lpnVar10.i = obj;
                return lpnVar10;
            case 10:
                lpn lpnVar11 = new lpn(2, continuation, (byte) 10);
                lpnVar11.i = obj;
                return lpnVar11;
            case 11:
                lpn lpnVar12 = new lpn(2, continuation, (byte) 11);
                lpnVar12.i = obj;
                return lpnVar12;
            case 12:
                lpn lpnVar13 = new lpn(2, continuation, (byte) 12);
                lpnVar13.i = obj;
                return lpnVar13;
            case 13:
                lpn lpnVar14 = new lpn(2, continuation, HttpConstants.CR);
                lpnVar14.i = obj;
                return lpnVar14;
            case 14:
                lpn lpnVar15 = new lpn(2, continuation, (byte) 14);
                lpnVar15.i = obj;
                return lpnVar15;
            case 15:
                lpn lpnVar16 = new lpn(2, continuation, (byte) 15);
                lpnVar16.i = obj;
                return lpnVar16;
            case 16:
                lpn lpnVar17 = new lpn(2, continuation, (byte) 16);
                lpnVar17.i = obj;
                return lpnVar17;
            case 17:
                lpn lpnVar18 = new lpn(2, continuation, (byte) 17);
                lpnVar18.i = obj;
                return lpnVar18;
            case 18:
                lpn lpnVar19 = new lpn(2, continuation, (byte) 18);
                lpnVar19.i = obj;
                return lpnVar19;
            case 19:
                lpn lpnVar20 = new lpn(2, continuation, (byte) 19);
                lpnVar20.i = obj;
                return lpnVar20;
            case 20:
                lpn lpnVar21 = new lpn(2, continuation, (byte) 20);
                lpnVar21.i = obj;
                return lpnVar21;
            case 21:
                lpn lpnVar22 = new lpn(2, continuation, (byte) 21);
                lpnVar22.i = obj;
                return lpnVar22;
            case 22:
                lpn lpnVar23 = new lpn(2, continuation, (byte) 22);
                lpnVar23.i = obj;
                return lpnVar23;
            case 23:
                lpn lpnVar24 = new lpn(2, continuation, (byte) 23);
                lpnVar24.i = obj;
                return lpnVar24;
            case 24:
                lpn lpnVar25 = new lpn(2, continuation, (byte) 24);
                lpnVar25.i = obj;
                return lpnVar25;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                lpn lpnVar26 = new lpn(2, continuation, (byte) 25);
                lpnVar26.i = obj;
                return lpnVar26;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                lpn lpnVar27 = new lpn(2, continuation, (byte) 26);
                lpnVar27.i = obj;
                return lpnVar27;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                lpn lpnVar28 = new lpn(2, continuation, (byte) 27);
                lpnVar28.i = obj;
                return lpnVar28;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                lpn lpnVar29 = new lpn(2, continuation, (byte) 28);
                lpnVar29.i = obj;
                return lpnVar29;
            default:
                lpn lpnVar30 = new lpn(2, continuation, (byte) 29);
                lpnVar30.i = obj;
                return lpnVar30;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lpn) create((tyo) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lpn) create((p06) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lpn) create((sso) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((lpn) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((lpn) create((ell) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((lpn) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((lpn) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((lpn) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((lpn) create((wy9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((lpn) create((az9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((lpn) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((lpn) create((n5s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((lpn) create((y3w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((lpn) create((dmc) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((lpn) create((er9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((lpn) create((lvx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((lpn) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((lpn) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((lpn) create((eez) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((lpn) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((lpn) create((ec00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((lpn) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((lpn) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((lpn) create((ng20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((lpn) create((bb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((lpn) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((lpn) create((bn00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((lpn) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((lpn) create((vea) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lpn) create((u830) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:235:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v69, types: [fct] */
    /* JADX WARN: Type inference failed for: r1v72, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v73, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v18 java.lang.Object, still in use, count: 2, list:
          (r6v18 java.lang.Object) from 0x0217: PHI (r6 I:??) = (r6v16 java.lang.Object), (r6v18 java.lang.Object) binds: [B:106:0x0216, B:318:0x0217] A[DONT_GENERATE, DONT_INLINE]
          (r6v18 java.lang.Object) from 0x0209: CHECK_CAST (r900) (r6v18 java.lang.Object)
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
            Method dump skipped, instruction units count: 1782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lpn(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
