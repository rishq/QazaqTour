package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import com.alltrails.infra.parks.downloads.worker.ParkDownloadContentWorker;
import com.alltrails.observations.domain.navigation.UploadEntryPoint;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rhm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rhm(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.i = obj2;
    }

    private final Object b(Object obj) throws Throwable {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Object obj2 = ((ybp) this.j).a.get();
        obj2.getClass();
        php phpVar = (php) this.i;
        phpVar.getClass();
        oh9 oh9Var = new oh9(ParkDownloadContentWorker.class);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.CONNECTED;
        l0nVar.getClass();
        ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        HashMap map = new HashMap();
        long j = phpVar.a;
        map.put("Keys.ParkDownloadContentWorker.AreaId", Long.valueOf(j));
        map.put("Keys.ParkDownloadContentWorker.ParkName", phpVar.b);
        map.put("Keys.ParkDownloadContentWorker.EstimatedDownloadSize", Double.valueOf(phpVar.c.a));
        map.put("Keys.ParkDownloadContentWorker.TrailCount", Long.valueOf(phpVar.d));
        map.put("WORKER_CLASS_KEY", "ParkDownloadContentWorker");
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        ((t930) oh9Var.b).e = z58Var;
        oh9Var.i(x9j.W(j));
        Set set = (Set) oh9Var.d;
        set.add("park_id:" + j);
        set.add("ParkDownloadContentWorker");
        ((y830) obj2).c(d6e.i(j, "park_id:"), v1b.REPLACE, oh9Var.b());
        return Unit.a;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new rhm((dhm) this.j, (uhl) obj2, continuation, (byte) 0);
            case 1:
                return new rhm((erq) this.j, (uhl) obj2, continuation, (byte) 1);
            case 2:
                return new rhm((ipo) this.j, (uhl) obj2, continuation, (byte) 2);
            case 3:
                return new rhm((thm) this.j, (iim) obj2, continuation, (byte) 3);
            case 4:
                rhm rhmVar = new rhm(obj2, continuation, (byte) 4);
                rhmVar.j = obj;
                return rhmVar;
            case 5:
                rhm rhmVar2 = new rhm(obj2, continuation, (byte) 5);
                rhmVar2.j = obj;
                return rhmVar2;
            case 6:
                rhm rhmVar3 = new rhm(obj2, continuation, (byte) 6);
                rhmVar3.j = obj;
                return rhmVar3;
            case 7:
                rhm rhmVar4 = new rhm(continuation, (Fragment) obj2, (byte) 7);
                rhmVar4.j = obj;
                return rhmVar4;
            case 8:
                rhm rhmVar5 = new rhm(obj2, continuation, (byte) 8);
                rhmVar5.j = obj;
                return rhmVar5;
            case 9:
                rhm rhmVar6 = new rhm(obj2, continuation, (byte) 9);
                rhmVar6.j = obj;
                return rhmVar6;
            case 10:
                rhm rhmVar7 = new rhm(continuation, (Fragment) obj2, (byte) 10);
                rhmVar7.j = obj;
                return rhmVar7;
            case 11:
                return new rhm((w5x) this.j, (htn) obj2, continuation, (byte) 11);
            case 12:
                return new rhm((ObservationsActivity) this.j, (UploadEntryPoint) obj2, continuation, (byte) 12);
            case 13:
                return new rhm((wpn) this.j, (LogbookEntryPoint) obj2, continuation, HttpConstants.CR);
            case 14:
                return new rhm((jrn) this.j, (uwn) obj2, continuation, (byte) 14);
            case 15:
                return new rhm((fhl) this.j, (Function0) obj2, continuation, (byte) 15);
            case 16:
                return new rhm((a1o) this.j, (Function0) obj2, continuation, (byte) 16);
            case 17:
                return new rhm((OpenSourceAttributionFragment) this.j, (dol) obj2, continuation, (byte) 17);
            case 18:
                return new rhm((String) this.j, (geo) obj2, continuation, (byte) 18);
            case 19:
                return new rhm((lad) this.j, (gko) obj2, continuation, (byte) 19);
            case 20:
                return new rhm((ipo) this.j, (rmo) obj2, continuation, (byte) 20);
            case 21:
                return new rhm((PagedCommunityFeedFragment) this.j, (un8) obj2, continuation, (byte) 21);
            case 22:
                rhm rhmVar8 = new rhm(continuation, (Fragment) obj2, (byte) 22);
                rhmVar8.j = obj;
                return rhmVar8;
            case 23:
                return new rhm((Context) this.j, (v6p) obj2, continuation, (byte) 23);
            case 24:
                return new rhm((zt9) this.j, (php) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new rhm((ybp) this.j, (php) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rhm rhmVar9 = new rhm(obj2, continuation, (byte) 26);
                rhmVar9.j = obj;
                return rhmVar9;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new rhm((Context) this.j, (nhp) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new rhm((e4p) this.j, (w5x) obj2, continuation, (byte) 28);
            default:
                return new rhm((zdk) this.j, (uhl) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((rhm) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((rhm) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((rhm) create((b40) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((rhm) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((rhm) create((dan) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((rhm) create((p0p) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((rhm) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((rhm) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((rhm) create((i9p) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((rhm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0426  */
    /* JADX WARN: Code duplicated, block: B:105:0x0449  */
    /* JADX WARN: Code duplicated, block: B:155:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:157:0x05f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v68 java.lang.Object, still in use, count: 2, list:
          (r2v68 java.lang.Object) from 0x05e5: PHI (r2 I:??) = (r2v64 java.lang.Object), (r2v68 java.lang.Object) binds: [B:152:0x05e4, B:404:0x05e5] A[DONT_GENERATE, DONT_INLINE]
          (r2v68 java.lang.Object) from 0x05dd: CHECK_CAST (utn) (r2v68 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 3382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rhm.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rhm(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rhm(Continuation continuation, Fragment fragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = fragment;
    }
}
