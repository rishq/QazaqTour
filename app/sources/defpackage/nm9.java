package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nm9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm9(byte b) {
        super(2, null);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                nm9 nm9Var = new nm9(2, continuation, (byte) 0);
                nm9Var.i = obj;
                return nm9Var;
            case 1:
                nm9 nm9Var2 = new nm9(2, continuation, (byte) 1);
                nm9Var2.i = obj;
                return nm9Var2;
            case 2:
                nm9 nm9Var3 = new nm9(2, continuation, (byte) 2);
                nm9Var3.i = obj;
                return nm9Var3;
            case 3:
                nm9 nm9Var4 = new nm9(2, continuation, (byte) 3);
                nm9Var4.i = obj;
                return nm9Var4;
            case 4:
                nm9 nm9Var5 = new nm9(2, continuation, (byte) 4);
                nm9Var5.i = obj;
                return nm9Var5;
            case 5:
                nm9 nm9Var6 = new nm9(2, continuation, (byte) 5);
                nm9Var6.i = obj;
                return nm9Var6;
            case 6:
                nm9 nm9Var7 = new nm9(2, continuation, (byte) 6);
                nm9Var7.i = obj;
                return nm9Var7;
            case 7:
                nm9 nm9Var8 = new nm9(2, continuation, (byte) 7);
                nm9Var8.i = obj;
                return nm9Var8;
            case 8:
                nm9 nm9Var9 = new nm9(2, continuation, (byte) 8);
                nm9Var9.i = obj;
                return nm9Var9;
            case 9:
                nm9 nm9Var10 = new nm9(2, continuation, (byte) 9);
                nm9Var10.i = obj;
                return nm9Var10;
            case 10:
                nm9 nm9Var11 = new nm9(2, continuation, (byte) 10);
                nm9Var11.i = obj;
                return nm9Var11;
            case 11:
                nm9 nm9Var12 = new nm9(2, continuation, (byte) 11);
                nm9Var12.i = obj;
                return nm9Var12;
            case 12:
                nm9 nm9Var13 = new nm9(2, continuation, (byte) 12);
                nm9Var13.i = obj;
                return nm9Var13;
            case 13:
                nm9 nm9Var14 = new nm9(2, continuation, HttpConstants.CR);
                nm9Var14.i = obj;
                return nm9Var14;
            case 14:
                nm9 nm9Var15 = new nm9(2, continuation, (byte) 14);
                nm9Var15.i = obj;
                return nm9Var15;
            case 15:
                nm9 nm9Var16 = new nm9(2, continuation, (byte) 15);
                nm9Var16.i = obj;
                return nm9Var16;
            case 16:
                nm9 nm9Var17 = new nm9(2, continuation, (byte) 16);
                nm9Var17.i = obj;
                return nm9Var17;
            case 17:
                nm9 nm9Var18 = new nm9(2, continuation, (byte) 17);
                nm9Var18.i = obj;
                return nm9Var18;
            case 18:
                nm9 nm9Var19 = new nm9(2, continuation, (byte) 18);
                nm9Var19.i = obj;
                return nm9Var19;
            case 19:
                nm9 nm9Var20 = new nm9(2, continuation, (byte) 19);
                nm9Var20.i = obj;
                return nm9Var20;
            case 20:
                nm9 nm9Var21 = new nm9(2, continuation, (byte) 20);
                nm9Var21.i = obj;
                return nm9Var21;
            case 21:
                nm9 nm9Var22 = new nm9(2, continuation, (byte) 21);
                nm9Var22.i = obj;
                return nm9Var22;
            case 22:
                nm9 nm9Var23 = new nm9(2, continuation, (byte) 22);
                nm9Var23.i = obj;
                return nm9Var23;
            case 23:
                nm9 nm9Var24 = new nm9(2, continuation, (byte) 23);
                nm9Var24.i = obj;
                return nm9Var24;
            case 24:
                nm9 nm9Var25 = new nm9(2, continuation, (byte) 24);
                nm9Var25.i = obj;
                return nm9Var25;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                nm9 nm9Var26 = new nm9(2, continuation, (byte) 25);
                nm9Var26.i = obj;
                return nm9Var26;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                nm9 nm9Var27 = new nm9(2, continuation, (byte) 26);
                nm9Var27.i = obj;
                return nm9Var27;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nm9 nm9Var28 = new nm9(2, continuation, (byte) 27);
                nm9Var28.i = obj;
                return nm9Var28;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                nm9 nm9Var29 = new nm9(2, continuation, (byte) 28);
                nm9Var29.i = obj;
                return nm9Var29;
            default:
                nm9 nm9Var30 = new nm9(2, continuation, (byte) 29);
                nm9Var30.i = obj;
                return nm9Var30;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((nm9) create((nsy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((nm9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((nm9) create((qd3) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((nm9) create((lcu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((nm9) create((ifa) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((nm9) create((vla) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((nm9) create((rma) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((nm9) create((q320) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((nm9) create((gef) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((nm9) create((a9f) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((nm9) create((fb00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((nm9) create((ze4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((nm9) create((ze4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((nm9) create((c0h) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((nm9) create((m1h) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((nm9) create((f7w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((nm9) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((nm9) create((Double) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((nm9) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((nm9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((nm9) create((b2q) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((nm9) create((xi1) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((nm9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((nm9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((nm9) create((awn) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:404:0x088c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v44 java.lang.Object, still in use, count: 2, list:
          (r1v44 java.lang.Object) from 0x087f: PHI (r1 I:??) = (r1v41 java.lang.Object), (r1v44 java.lang.Object) binds: [B:397:0x087e, B:568:0x087f] A[DONT_GENERATE, DONT_INLINE]
          (r1v44 java.lang.Object) from 0x0873: CHECK_CAST (a8v) (r1v44 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r49) {
        /*
            Method dump skipped, instruction units count: 2938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm9(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
