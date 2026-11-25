package defpackage;

import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContent;
import com.qazaqtour.greylock.infra.environment.a;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e6m extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6m(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.j = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                e6m e6mVar = new e6m((int) b, (Continuation) obj3, (byte) 0);
                e6mVar.i = (tz00) obj;
                e6mVar.j = (Boolean) obj2;
                return e6mVar.invokeSuspend(Unit.a);
            case 1:
                e6m e6mVar2 = new e6m((int) b, (Continuation) obj3, (byte) 1);
                e6mVar2.i = (t1m) obj;
                e6mVar2.j = (SimpleRecorderContent) obj2;
                return e6mVar2.invokeSuspend(Unit.a);
            case 2:
                e6m e6mVar3 = new e6m((int) b, (Continuation) obj3, (byte) 2);
                e6mVar3.i = (d7s) obj;
                e6mVar3.j = (t1m) obj2;
                return e6mVar3.invokeSuspend(Unit.a);
            case 3:
                e6m e6mVar4 = new e6m(b, (Continuation) obj3, b);
                e6mVar4.i = (n2f) obj;
                e6mVar4.j = (eez) obj2;
                return e6mVar4.invokeSuspend(Unit.a);
            case 4:
                e6m e6mVar5 = new e6m((int) b, (Continuation) obj3, (byte) 4);
                e6mVar5.i = (Pair) obj;
                e6mVar5.j = (ypm) obj2;
                return e6mVar5.invokeSuspend(Unit.a);
            case 5:
                e6m e6mVar6 = new e6m((int) b, (Continuation) obj3, (byte) 5);
                e6mVar6.i = (bum) obj;
                e6mVar6.j = (Function1) obj2;
                return e6mVar6.invokeSuspend(Unit.a);
            case 6:
                e6m e6mVar7 = new e6m((int) b, (Continuation) obj3, (byte) 6);
                e6mVar7.i = (String) obj;
                e6mVar7.j = (a) obj2;
                return e6mVar7.invokeSuspend(Unit.a);
            case 7:
                e6m e6mVar8 = new e6m((int) b, (Continuation) obj3, (byte) 7);
                e6mVar8.i = (Pair) obj;
                e6mVar8.j = (lxm) obj2;
                return e6mVar8.invokeSuspend(Unit.a);
            case 8:
                e6m e6mVar9 = new e6m((int) b, (Continuation) obj3, (byte) 8);
                e6mVar9.i = (gz20) obj;
                e6mVar9.j = (jhy) obj2;
                return e6mVar9.invokeSuspend(Unit.a);
            case 9:
                e6m e6mVar10 = new e6m((int) b, (Continuation) obj3, (byte) 9);
                e6mVar10.i = (p0p) obj;
                e6mVar10.j = (List) obj2;
                return e6mVar10.invokeSuspend(Unit.a);
            case 10:
                e6m e6mVar11 = new e6m((int) b, (Continuation) obj3, (byte) 10);
                e6mVar11.i = (Pair) obj;
                e6mVar11.j = obj2;
                return e6mVar11.invokeSuspend(Unit.a);
            case 11:
                e6m e6mVar12 = new e6m((int) b, (Continuation) obj3, (byte) 11);
                e6mVar12.i = (Set) obj;
                e6mVar12.j = (List) obj2;
                return e6mVar12.invokeSuspend(Unit.a);
            case 12:
                e6m e6mVar13 = new e6m((int) b, (Continuation) obj3, (byte) 12);
                e6mVar13.i = (Map) obj;
                e6mVar13.j = (Set) obj2;
                return e6mVar13.invokeSuspend(Unit.a);
            case 13:
                e6m e6mVar14 = new e6m(b, (Continuation) obj3, HttpConstants.CR);
                e6mVar14.i = (qnd) obj;
                e6mVar14.j = (Integer) obj2;
                return e6mVar14.invokeSuspend(Unit.a);
            case 14:
                e6m e6mVar15 = new e6m((int) b, (Continuation) obj3, (byte) 14);
                e6mVar15.i = (m0q) obj;
                e6mVar15.j = (u0q) obj2;
                return e6mVar15.invokeSuspend(Unit.a);
            case 15:
                e6m e6mVar16 = new e6m((int) b, (Continuation) obj3, (byte) 15);
                e6mVar16.i = (pxp) obj;
                e6mVar16.j = (izp) obj2;
                return e6mVar16.invokeSuspend(Unit.a);
            case 16:
                e6m e6mVar17 = new e6m(this.j, (Continuation) obj3, (byte) 16);
                e6mVar17.i = (Throwable) obj2;
                return e6mVar17.invokeSuspend(Unit.a);
            case 17:
                e6m e6mVar18 = new e6m((int) b, (Continuation) obj3, (byte) 17);
                e6mVar18.i = (uo9) obj;
                e6mVar18.j = (wo9) obj2;
                return e6mVar18.invokeSuspend(Unit.a);
            case 18:
                e6m e6mVar19 = new e6m((int) b, (Continuation) obj3, (byte) 18);
                e6mVar19.i = (b40) obj;
                e6mVar19.j = (List) obj2;
                return e6mVar19.invokeSuspend(Unit.a);
            case 19:
                e6m e6mVar20 = new e6m((int) b, (Continuation) obj3, (byte) 19);
                e6mVar20.i = (List) obj;
                e6mVar20.j = (String) obj2;
                return e6mVar20.invokeSuspend(Unit.a);
            case 20:
                e6m e6mVar21 = new e6m(this.j, (Continuation) obj3, (byte) 20);
                e6mVar21.i = (Throwable) obj2;
                return e6mVar21.invokeSuspend(Unit.a);
            case 21:
                e6m e6mVar22 = new e6m(this.j, (Continuation) obj3, (byte) 21);
                e6mVar22.i = (Throwable) obj2;
                return e6mVar22.invokeSuspend(Unit.a);
            case 22:
                e6m e6mVar23 = new e6m((int) b, (Continuation) obj3, (byte) 22);
                e6mVar23.i = (t60) obj;
                e6mVar23.j = (Set) obj2;
                return e6mVar23.invokeSuspend(Unit.a);
            case 23:
                e6m e6mVar24 = new e6m((int) b, (Continuation) obj3, (byte) 23);
                e6mVar24.i = (le8) obj;
                e6mVar24.j = (ao5) obj2;
                return e6mVar24.invokeSuspend(Unit.a);
            case 24:
                e6m e6mVar25 = new e6m((int) b, (Continuation) obj3, (byte) 24);
                e6mVar25.i = (Pair) obj;
                e6mVar25.j = (List) obj2;
                return e6mVar25.invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                e6m e6mVar26 = new e6m(this.j, (Continuation) obj3, (byte) 25);
                e6mVar26.i = (Throwable) obj2;
                return e6mVar26.invokeSuspend(Unit.a);
            default:
                e6m e6mVar27 = new e6m(this.j, (Continuation) obj3, (byte) 26);
                e6mVar27.i = (Throwable) obj2;
                return e6mVar27.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0412  */
    /* JADX WARN: Code duplicated, block: B:144:0x042d A[LOOP:8: B:142:0x0427->B:144:0x042d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0444  */
    /* JADX WARN: Code duplicated, block: B:234:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v49, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v5 java.lang.Object, still in use, count: 2, list:
          (r6v5 java.lang.Object) from 0x040e: PHI (r6 I:??) = (r6v2 java.lang.Object), (r6v5 java.lang.Object) binds: [B:138:0x040d, B:245:0x040e] A[DONT_GENERATE, DONT_INLINE]
          (r6v5 java.lang.Object) from 0x0404: CHECK_CAST (i9p) (r6v5 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6m.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6m(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
