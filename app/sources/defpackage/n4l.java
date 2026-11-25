package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n4l extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4l(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                n4l n4lVar = new n4l(obj3, obj2, continuation, (byte) 0);
                n4lVar.i = obj;
                return n4lVar;
            case 1:
                return new n4l((tfg) this.i, (Context) obj3, (uhl) obj2, continuation, (byte) 1);
            case 2:
                return new n4l((NavigatorComposeFragment) this.i, (MapIdentifier) obj3, (UpsellTrigger) obj2, continuation, (byte) 2);
            case 3:
                return new n4l((a) this.i, (h50) obj3, (or20) obj2, continuation, (byte) 3);
            case 4:
                n4l n4lVar2 = new n4l(obj3, obj2, continuation, (byte) 4);
                n4lVar2.i = obj;
                return n4lVar2;
            case 5:
                return new n4l((emn) this.i, (fhl) obj3, (uhl) obj2, continuation, (byte) 5);
            case 6:
                return new n4l((geo) this.i, (String) obj3, (String) obj2, continuation, (byte) 6);
            case 7:
                return new n4l((r1w) this.i, (gb4) obj3, (fc3) obj2, continuation, (byte) 7);
            case 8:
                n4l n4lVar3 = new n4l(continuation, obj3, obj2, (byte) 8);
                n4lVar3.i = obj;
                return n4lVar3;
            case 9:
                n4l n4lVar4 = new n4l(continuation, obj3, obj2, (byte) 9);
                n4lVar4.i = obj;
                return n4lVar4;
            case 10:
                n4l n4lVar5 = new n4l(continuation, obj3, obj2, (byte) 10);
                n4lVar5.i = obj;
                return n4lVar5;
            case 11:
                n4l n4lVar6 = new n4l(obj3, obj2, continuation, (byte) 11);
                n4lVar6.i = obj;
                return n4lVar6;
            case 12:
                n4l n4lVar7 = new n4l(obj3, obj2, continuation, (byte) 12);
                n4lVar7.i = obj;
                return n4lVar7;
            case 13:
                return new n4l((joq) this.i, (ValueAnimator) obj3, (xje) obj2, continuation, HttpConstants.CR);
            case 14:
                n4l n4lVar8 = new n4l(continuation, obj3, obj2, (byte) 14);
                n4lVar8.i = obj;
                return n4lVar8;
            case 15:
                n4l n4lVar9 = new n4l(obj3, obj2, continuation, (byte) 15);
                n4lVar9.i = obj;
                return n4lVar9;
            case 16:
                return new n4l((x3s) this.i, (List) obj3, (Context) obj2, continuation, (byte) 16);
            case 17:
                n4l n4lVar10 = new n4l(obj3, obj2, continuation, (byte) 17);
                n4lVar10.i = obj;
                return n4lVar10;
            case 18:
                n4l n4lVar11 = new n4l(obj3, obj2, continuation, (byte) 18);
                n4lVar11.i = obj;
                return n4lVar11;
            case 19:
                n4l n4lVar12 = new n4l(obj3, obj2, continuation, (byte) 19);
                n4lVar12.i = obj;
                return n4lVar12;
            case 20:
                n4l n4lVar13 = new n4l(obj3, obj2, continuation, (byte) 20);
                n4lVar13.i = obj;
                return n4lVar13;
            case 21:
                return new n4l((elj) this.i, (Context) obj3, (String) obj2, continuation, (byte) 21);
            case 22:
                return new n4l((x5t) this.i, (Function0) obj3, (uhl) obj2, continuation, (byte) 22);
            case 23:
                n4l n4lVar14 = new n4l(obj3, obj2, continuation, (byte) 23);
                n4lVar14.i = obj;
                return n4lVar14;
            case 24:
                n4l n4lVar15 = new n4l(obj3, obj2, continuation, (byte) 24);
                n4lVar15.i = obj;
                return n4lVar15;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new n4l((SavedActivity) this.i, (Bundle) obj3, (un8) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                n4l n4lVar16 = new n4l(continuation, obj3, obj2, (byte) 26);
                n4lVar16.i = obj;
                return n4lVar16;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new n4l((Context) this.i, (Intent) obj3, (xiv) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                n4l n4lVar17 = new n4l(obj3, obj2, continuation, (byte) 28);
                n4lVar17.i = obj;
                return n4lVar17;
            default:
                n4l n4lVar18 = new n4l(obj3, obj2, continuation, (byte) 29);
                n4lVar18.i = obj;
                return n4lVar18;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((n4l) create((x20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((n4l) create((qig) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((n4l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((n4l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((n4l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((n4l) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((n4l) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((n4l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((n4l) create((t60) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((n4l) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((n4l) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((n4l) create((wq10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((n4l) create((kot) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((n4l) create((wzs) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((n4l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((n4l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((n4l) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [lr10] */
    /* JADX WARN: Type inference failed for: r9v5, types: [lr10] */
    /* JADX WARN: Type inference failed for: r9v7, types: [lr10] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v66 java.lang.Object, still in use, count: 2, list:
          (r4v66 java.lang.Object) from 0x0136: PHI (r4 I:??) = (r4v63 java.lang.Object), (r4v66 java.lang.Object) binds: [B:33:0x0135, B:416:0x0136] A[DONT_GENERATE, DONT_INLINE]
          (r4v66 java.lang.Object) from 0x0128: CHECK_CAST (nqu) (r4v66 java.lang.Object)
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
            Method dump skipped, instruction units count: 2858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4l.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4l(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4l(Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
