package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import com.alltrails.alltrails.ui.trail.MapAlreadyDownloadedDialog;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.infra.video.upload.android.worker.VideoUploadWorker;
import com.alltrails.model.MapIdentifier;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.time.Month;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lhy extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhy(ycd ycdVar, Continuation continuation, w7f w7fVar, TrailDetailsRecordingListFragment trailDetailsRecordingListFragment) {
        super(2, continuation);
        this.h = (byte) 9;
        this.j = ycdVar;
        this.k = w7fVar;
        this.l = trailDetailsRecordingListFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new lhy((vhl) this.j, (String) this.k, (MapboxMap) obj2, continuation, (byte) 0);
            case 1:
                return new lhy((c39) this.j, (Function0) this.k, (Function0) obj2, continuation, (byte) 1);
            case 2:
                return new lhy((pcz) this.j, (abz) this.k, (b40) obj2, continuation, (byte) 2);
            case 3:
                lhy lhyVar = new lhy(this.k, obj2, continuation, (byte) 3);
                lhyVar.j = obj;
                return lhyVar;
            case 4:
                return new lhy((zgz) this.j, (SaveToListItem) this.k, (y60) obj2, continuation, (byte) 4);
            case 5:
                return new lhy(this.k, obj2, continuation, (byte) 5);
            case 6:
                lhy lhyVar2 = new lhy((fvz) obj2, (String) this.k, continuation);
                lhyVar2.j = obj;
                return lhyVar2;
            case 7:
                return new lhy((e1i) this.j, (uhl) this.k, (h000) obj2, continuation, (byte) 7);
            case 8:
                return new lhy((n500) this.j, (v30) obj2, (String) this.k, continuation);
            case 9:
                return new lhy((ycd) this.j, continuation, (w7f) this.k, (TrailDetailsRecordingListFragment) obj2);
            case 10:
                return new lhy(obj2, continuation, (byte) 10);
            case 11:
                return new lhy((m700) this.j, (lvw) this.k, (ec00) obj2, continuation, (byte) 11);
            case 12:
                return new lhy((ozu) this.j, (sqw) this.k, continuation, (l9z) obj2);
            case 13:
                return new lhy((h0p) this.j, (Function1) this.k, (uhl) obj2, continuation, HttpConstants.CR);
            case 14:
                return new lhy((h0p) this.j, (l9z) this.k, (kif) obj2, continuation, (byte) 14);
            case 15:
                lhy lhyVar3 = new lhy(obj2, continuation, (byte) 15);
                lhyVar3.k = obj;
                return lhyVar3;
            case 16:
                lhy lhyVar4 = new lhy((vok) this.k, (nha) obj2, this.i, continuation);
                lhyVar4.j = obj;
                return lhyVar4;
            case 17:
                lhy lhyVar5 = new lhy(this.k, obj2, continuation, (byte) 17);
                lhyVar5.j = obj;
                return lhyVar5;
            case 18:
                return new lhy(obj2, continuation, (byte) 18);
            case 19:
                return new lhy((euy) this.j, (e1i) this.k, (List) obj2, continuation, (byte) 19);
            case 20:
                return new lhy((uw00) this.j, (pu00) this.k, (qu00) obj2, continuation, (byte) 20);
            case 21:
                return new lhy((h0p) this.j, (Function2) this.k, (List) obj2, continuation, (byte) 21);
            case 22:
                return new lhy((kp10) this.j, (Function1) this.k, (Function1) obj2, continuation, (byte) 22);
            case 23:
                lhy lhyVar6 = new lhy(this.k, obj2, continuation, (byte) 23);
                lhyVar6.j = obj;
                return lhyVar6;
            case 24:
                return new lhy(obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new lhy((VideoUploadWorker) this.j, (wi20) this.k, (hh20) obj2, continuation, (byte) 25);
            default:
                return new lhy((tg30) this.j, (View) this.k, (Point) obj2, continuation, (byte) 26);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((lhy) create((dez) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((lhy) create((qgo) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lhy) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [lfo] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [ub10] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [rz20] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [gfo] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [jy20] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [ub10] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [gfo] */
    /* JADX WARN: Type inference failed for: r34v2 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object fctVar;
        Object objC;
        ys00 ys00Var;
        Object objA;
        MapIdentifier mapIdentifier;
        Object objA2;
        cl20 cl20Var;
        Object objA3;
        n300 n300Var;
        boolean z;
        cgu cguVarN0;
        Object fctVar2;
        Object objM;
        k3l k3lVar;
        Throwable th;
        hfo hfoVar;
        ?? rz20Var;
        pfo mfoVar;
        qz20 qz20Var;
        oil oilVar;
        Month month;
        Object fctVar3;
        Object connectionStatusesForUserByIds;
        ky10 ky10Var;
        oil oilVar2;
        byte b = this.h;
        byte b2 = 4;
        byte b3 = 15;
        int i = 2;
        byte b4 = 10;
        Object obj2 = this.l;
        int i2 = 1;
        Throwable th2 = null;
        boolean z2 = false;
        Object obj3 = null;
        Object obj4 = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        hzg.W(obj);
                    }
                    return null;
                }
                hzg.W(obj);
                vhl vhlVar = (vhl) this.j;
                zjp zjpVar = new zjp((String) this.k, (MapboxMap) obj2, (byte) 27);
                this.i = true;
                if (((e6x) vhlVar).collect(zjpVar, this) == vo6Var) {
                    return vo6Var;
                }
                lr6.f();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    c39 c39Var = (c39) this.j;
                    if (c39Var != c39.INDEFINITE) {
                        long durationMillis = c39Var.getDurationMillis() * ((long) (((Function0) this.k) != null ? 2 : 1));
                        this.i = true;
                        if (cn1.I(durationMillis, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                    return Unit.a;
                }
                if (!z4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((Function0) obj2).invoke();
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    pcz pczVar = (pcz) this.j;
                    this.i = true;
                    Object objK0 = ln1.K0(pczVar.y, new ncz((Object) pczVar, this.k, obj2, (Continuation) null, (byte) 0), this);
                    Object obj5 = objK0;
                    if (objK0 != vo6Var3) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                sez sezVar = (sez) obj2;
                dez dezVar = (dez) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                try {
                    if (!z6) {
                        hzg.W(obj);
                        ect ectVar = gct.c;
                        this.j = null;
                        this.i = true;
                        if (sezVar.e(dezVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
                    } else {
                        if (!z6) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th3) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th3);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    y.b("TrackRecorderWatcher", "onTrackRecordingError", thB);
                }
                return Unit.a;
            case 4:
                zgz zgzVar = (zgz) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    jiu jiuVar = zgzVar.h;
                    SaveToListItem saveToListItem = (SaveToListItem) this.k;
                    to6 to6Var = zgzVar.d;
                    this.i = true;
                    objC = jiuVar.c(saveToListItem, to6Var, this);
                    if (objC == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                if (((Boolean) objC).booleanValue()) {
                    long j = ((y60) obj2).b;
                    Activity activity = zgzVar.b;
                    if (activity != null && (ys00Var = zgzVar.m) != null) {
                        ys00Var.a(j, activity, zgzVar.e, new olw(mnw.SavedTrail));
                    }
                }
                return Unit.a;
            case 5:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) obj2;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    MapIdentifier mapIdentifier2 = ((thf) ((uhf) this.k)).a;
                    dpe dpeVar = trailDetailsFragment.O1;
                    if (dpeVar == null) {
                        Intrinsics.l("getExistingDownloadsUseCase");
                        throw null;
                    }
                    this.j = mapIdentifier2;
                    this.i = true;
                    objA = dpeVar.a(mapIdentifier2, this);
                    if (objA == vo6Var6) {
                        return vo6Var6;
                    }
                    mapIdentifier = mapIdentifier2;
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mapIdentifier = (MapIdentifier) this.j;
                    hzg.W(obj);
                    objA = obj;
                }
                if (((Collection) objA).isEmpty()) {
                    TrailDetailsFragment.S0(trailDetailsFragment, null, mapIdentifier, null, 5);
                } else {
                    new ftg("MapAlreadyDownloadedDialog", trailDetailsFragment, new hpg((byte) 29), new eej(0, MapAlreadyDownloadedDialog.s, roj.class, "newInstance", "newInstance()Lcom/alltrails/alltrails/ui/trail/MapAlreadyDownloadedDialog;", 0, (byte) 1), new r3j((byte) 12)).q();
                }
                return Unit.a;
            case 6:
                fvz fvzVar = (fvz) obj2;
                to6 to6Var2 = (to6) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    pdf pdfVar = fvzVar.f;
                    String str = (String) this.k;
                    this.j = to6Var2;
                    this.i = true;
                    objA2 = pdfVar.a(str, this);
                    if (objA2 == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA2 = obj;
                }
                u9f u9fVar = (u9f) objA2;
                if (u9fVar != null && al6.t0(to6Var2)) {
                    fvzVar.j = new Long(u9fVar.a);
                    fvzVar.C6();
                }
                return Unit.a;
            case 7:
                uhl uhlVar = (uhl) this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    cgu cguVarN1 = ut3.N0(new hny((e1i) this.j, uhlVar, b3));
                    ddz ddzVar = new ddz(obj2, (Object) uhlVar, (byte) 2);
                    this.i = true;
                    if (cguVarN1.collect(ddzVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    n500 n500Var = (n500) this.j;
                    long j2 = ((v30) obj2).a;
                    String str2 = (String) this.k;
                    this.i = true;
                    if (n500Var.I6(j2, this, str2) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    s1z s1zVar = new s1z(null, (w7f) this.k, (TrailDetailsRecordingListFragment) obj2);
                    this.i = true;
                    if (uq50.r(ycdVar, s1zVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    n500 n500Var2 = (n500) obj2;
                    cl20Var = n500Var2.G;
                    n300 n300Var2 = n500Var2.g;
                    wkq wkqVar = n500Var2.h;
                    this.j = cl20Var;
                    this.k = n300Var2;
                    this.i = true;
                    objA3 = wkqVar.a.a(UpsellTrigger.Behavioral.DrivingDirectionsTapped, this);
                    if (objA3 == vo6Var11) {
                        return vo6Var11;
                    }
                    n300Var = n300Var2;
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n300Var = (n300) this.k;
                    cl20Var = (cl20) this.j;
                    hzg.W(obj);
                    objA3 = obj;
                }
                boolean zBooleanValue = ((Boolean) objA3).booleanValue();
                n300Var.getClass();
                cl20Var.b(new q300(zBooleanValue));
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    f2w f2wVar = ((m700) this.j).e;
                    lvw lvwVar = (lvw) this.k;
                    Set setB = luv.b(new jc00((ec00) obj2, ii00.b));
                    this.i = true;
                    if (f2wVar.G(lvwVar, setB, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (z15) {
                        hzg.W(obj);
                        return Unit.a;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ozu ozuVar = (ozu) this.j;
                if (ozuVar != null) {
                    if (ozuVar instanceof e1i) {
                        cguVarN0 = ut3.N0(new e800(ozuVar, (byte) 0));
                        z = true;
                    } else if (ozuVar instanceof h0p) {
                        z = true;
                        cguVarN0 = ut3.N0(new e800(ozuVar, true ? 1 : 0));
                    }
                    ddz ddzVar2 = new ddz((sqw) this.k, (l9z) obj2, b2);
                    this.i = z;
                    if (cguVarN0.collect(ddzVar2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                    return Unit.a;
                }
                k530.f("Unsupported ScrollableState");
                return null;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    m4w m4wVar = ((h0p) this.j).p.a;
                    s1z s1zVar2 = new s1z((Function1) this.k, (uhl) obj2, null, b2);
                    this.i = true;
                    if (uq50.r(m4wVar, s1zVar2, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                h0p h0pVar = (h0p) this.j;
                l9z l9zVar = (l9z) this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    if (!h0pVar.k.b()) {
                        int i3 = l9zVar.b;
                        this.i = true;
                        if (h0p.t(h0pVar, i3, this) == vo6Var15) {
                            return vo6Var15;
                        }
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (l9zVar.c.c) {
                    ((dfq) ((kif) obj2)).a(0);
                }
                return Unit.a;
            case 15:
                k3l k3lVar2 = (k3l) obj2;
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                try {
                    if (!z18) {
                        hzg.W(obj);
                        ect ectVar4 = gct.c;
                        ycd ycdVarQ = ((k3l) k3lVar2.f).q();
                        this.k = null;
                        this.j = k3lVar2;
                        this.i = true;
                        objM = cn3.M(ycdVarQ, this);
                        if (objM != obj6) {
                            k3lVar = k3lVar2;
                        }
                        return obj6;
                    }
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k3lVar = (k3l) this.j;
                    hzg.W(obj);
                    objM = obj;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((Iterable) objM).iterator();
                    while (it.hasNext()) {
                        long trailId = ((b40) it.next()).getTrailId();
                        k3lVar.getClass();
                        Long lValueOf = trailId > 0 ? Long.valueOf(trailId) : null;
                        if (lValueOf != null) {
                            arrayList.add(lValueOf);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new v30(((Number) it2.next()).longValue()));
                    }
                    ect ectVar5 = gct.c;
                    fctVar2 = arrayList2;
                    break;
                } catch (Throwable th4) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th4);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 == null) {
                    return new nb00((List) fctVar2);
                }
                tfj.h(((ofy) k3lVar2.g).a(), "TrailMarkersRepositoryImpl", "Problem getting trail markers", thB2, null, null, 24);
                obj6 = mb00.a;
                return obj6;
            case 16:
                qgo qgoVar = (qgo) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z19 = ((vok) this.k) == vok.Imperial;
                nha nhaVar = (nha) obj2;
                boolean z20 = this.i;
                upf upfVar = iio.a;
                qgoVar.getClass();
                nhaVar.getClass();
                List list = qgoVar.a;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ago agoVar = (ago) it3.next();
                    xfo xfoVar = agoVar.a;
                    boolean z21 = z20;
                    lcw lcwVar = new lcw(xfoVar.a, xfoVar.b);
                    double d = agoVar.b;
                    g330 g330Var = agoVar.c;
                    ArrayList arrayListC = iio.c(g330Var.a, z19);
                    ArrayList arrayListB = iio.b(g330Var.b);
                    c330 c330Var = g330Var.d;
                    if (c330Var != null) {
                        ZonedDateTime zonedDateTime = ZonedDateTime.parse(c330Var.a);
                        zonedDateTime.getClass();
                        ZonedDateTime zonedDateTime2 = ZonedDateTime.parse(c330Var.b);
                        zonedDateTime2.getClass();
                        switch (hio.b[c330Var.d.ordinal()]) {
                            case 1:
                                qz20Var = qz20.NewMoon;
                                break;
                            case 2:
                                qz20Var = qz20.WaxingCrescent;
                                break;
                            case 3:
                                qz20Var = qz20.FirstQuarter;
                                break;
                            case 4:
                                qz20Var = qz20.WaxingGibbous;
                                break;
                            case 5:
                                qz20Var = qz20.FullMoon;
                                break;
                            case 6:
                                qz20Var = qz20.WaningGibbous;
                                break;
                            case 7:
                                qz20Var = qz20.LastQuarter;
                                break;
                            case 8:
                                qz20Var = qz20.WaningCrescent;
                                break;
                            default:
                                k530.a();
                                return th2;
                        }
                        rz20Var = new rz20(zonedDateTime, zonedDateTime2, qz20Var, c330Var.c, c330Var.e);
                    } else {
                        rz20Var = th2;
                    }
                    Integer num = g330Var.c;
                    ?? gfoVar = num != null ? new gfo(num.intValue()) : th2;
                    List list2 = agoVar.d;
                    ArrayList arrayList4 = new ArrayList(jz4.q(b4, list2));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        pgo pgoVar = (pgo) it4.next();
                        int i4 = pgoVar.a;
                        th = th2;
                        int i5 = pgoVar.b;
                        long jD = iio.d(pgoVar.c);
                        float f = pgoVar.d;
                        Iterator it5 = it3;
                        int i6 = hio.a[nhaVar.ordinal()];
                        if (i6 == i2) {
                            mfoVar = new mfo((int) f);
                        } else if (i6 == i) {
                            double d2 = f;
                            mfoVar = new nfo(z19 ? new xhg(d2) : new uc4(d2));
                        } else {
                            if (i6 != 3) {
                                k530.a();
                                return th;
                            }
                            mfoVar = new ofo(iio.e(f, z19));
                        }
                        pfo pfoVar = mfoVar;
                        Integer num2 = pgoVar.e;
                        ?? jy20Var = num2 != null ? new jy20(num2.intValue()) : th;
                        String str3 = pgoVar.f;
                        Double d3 = pgoVar.g;
                        ?? E = d3 != null ? iio.e(d3.doubleValue(), z19) : th;
                        Integer num3 = pgoVar.h;
                        ?? gfoVar2 = num3 != null ? new gfo(num3.intValue()) : th;
                        List list3 = pgoVar.i;
                        ArrayList arrayList5 = new ArrayList(jz4.q(10, list3));
                        Iterator it6 = list3.iterator();
                        while (it6.hasNext()) {
                            ogo ogoVar = (ogo) it6.next();
                            String str4 = str3;
                            String str5 = ogoVar.a;
                            Iterator it7 = it6;
                            String str6 = ogoVar.b;
                            Iterator it8 = it4;
                            String str7 = ogoVar.c;
                            str7.getClass();
                            arrayList5.add(new qfo(str5, str6, str7, ogoVar.d));
                            it6 = it7;
                            it4 = it8;
                            str3 = str4;
                        }
                        arrayList4.add(new rfo(i4, i5, jD, pfoVar, jy20Var, str3, E, gfoVar2, arrayList5));
                        th2 = th;
                        it3 = it5;
                        i = 2;
                        i2 = 1;
                    }
                    arrayList3.add(new ifo(lcwVar, d, arrayListC, arrayListB, rz20Var, gfoVar, arrayList4));
                    z20 = z21;
                    it3 = it3;
                    i = 2;
                    b4 = 10;
                    i2 = 1;
                }
                th = th2;
                boolean z22 = z20;
                List list4 = qgoVar.b;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list4));
                int i7 = 0;
                for (Object obj7 : list4) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        iz4.p();
                        throw th;
                    }
                    arrayList6.add(iio.a((jgo) obj7, i7));
                    i7 = i8;
                }
                int i9 = hio.a[nhaVar.ordinal()];
                if (i9 == 1) {
                    hfoVar = hfo.Precipitation;
                } else if (i9 == 2) {
                    hfoVar = hfo.SnowDepth;
                } else {
                    if (i9 != 3) {
                        k530.a();
                        return th;
                    }
                    hfoVar = hfo.Temperature;
                }
                hfo hfoVar2 = hfoVar;
                String str8 = qgoVar.c;
                String str9 = qgoVar.d;
                ?? lfoVar = (str8 == null || str9 == null) ? th : new lfo(str8, str9);
                Double d4 = qgoVar.e;
                return new sfo(arrayList3, arrayList6, hfoVar2, z22, lfoVar, d4 != null ? iio.e(d4.doubleValue(), z19) : th, qgoVar.f);
            case 17:
                no00 no00Var = (no00) obj2;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    to6 to6Var3 = (to6) this.j;
                    ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new c1w(no00Var, z2 ? 1 : 0, (byte) 8), 1);
                    wsq wsqVar = (wsq) this.k;
                    m5n m5nVar = new m5n(no00Var, to6Var3, null);
                    this.i = true;
                    if (bb20.j(wsqVar, m5nVar, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                df1 df1Var = (df1) obj2;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    gbv gbvVar = (gbv) df1Var;
                    vqw vqwVar = gbvVar.j;
                    if (vqwVar != null) {
                        vqwVar.d(gbvVar, hzg.g, gbvVar.i);
                    }
                    oilVar = gbvVar.m;
                    this.j = oilVar;
                    this.k = df1Var;
                    this.i = true;
                    if (oilVar.a(this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    df1Var = (df1) this.k;
                    oil oilVar3 = (oil) this.j;
                    hzg.W(obj);
                    oilVar = oilVar3;
                }
                try {
                    ((gbv) df1Var).f = ((nqw) ((gbv) df1Var).d).getValue();
                    d74 d74Var = ((gbv) df1Var).l;
                    if (d74Var != null) {
                        ect ectVar7 = gct.c;
                        d74Var.resumeWith(((nqw) ((gbv) df1Var).d).getValue());
                    }
                    ((gbv) df1Var).l = null;
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar.c(null);
                }
            case 19:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    euy euyVar = (euy) this.j;
                    if (euyVar != null && (month = euyVar.a) != null) {
                        e1i e1iVar = (e1i) this.k;
                        int iIndexOf = ((List) obj2).indexOf(month) - 1;
                        int i10 = iIndexOf < 0 ? 0 : iIndexOf;
                        this.i = true;
                        if (e1i.i(e1iVar, i10, this) == vo6Var19) {
                            return vo6Var19;
                        }
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                uw00 uw00Var = (uw00) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    g830 g830Var = uw00Var.n;
                    yfe yfeVar = yfe.b;
                    Continuation continuation = null;
                    gqp gqpVar = new gqp(uw00Var, (pu00) this.k, (qu00) obj2, continuation, (byte) 1);
                    hp2 hp2Var = new hp2((Object) uw00Var, continuation, (byte) 20);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.i(g830Var, yfeVar, gqpVar, hp2Var, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    ged gedVarQ = eo1.q(ut3.N0(new bg((h0p) this.j, b3)), 1);
                    ddz ddzVar3 = new ddz((Function2) this.k, (List) obj2, b4);
                    this.i = true;
                    if (gedVarQ.collect(ddzVar3, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    e1s e1sVar = ((kp10) this.j).c.e;
                    ddz ddzVar4 = new ddz(this.k, obj2, (byte) 11);
                    this.i = true;
                    if (e1sVar.b.collect(ddzVar4, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 23:
                wr10 wr10Var = (wr10) this.k;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                try {
                    if (!z29) {
                        hzg.W(obj);
                        ArrayList arrayList7 = (ArrayList) obj2;
                        ect ectVar8 = gct.c;
                        p56 p56Var = wr10Var.b;
                        long jP = wr10Var.c.a.k.p();
                        int size = arrayList7.size();
                        this.j = null;
                        this.i = true;
                        connectionStatusesForUserByIds = p56Var.getConnectionStatusesForUserByIds(jP, arrayList7, size, this);
                        if (connectionStatusesForUserByIds == vo6Var23) {
                            return vo6Var23;
                        }
                    } else {
                        if (!z29) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        connectionStatusesForUserByIds = obj;
                    }
                    fctVar3 = (e56) connectionStatusesForUserByIds;
                    ect ectVar9 = gct.c;
                    break;
                } catch (Throwable th5) {
                    ect ectVar10 = gct.c;
                    fctVar3 = new fct(th5);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 == null) {
                    wr10Var.a.b(((e56) fctVar3).getConnections());
                } else {
                    tfj.k(wr10Var.f.a(), "UserConnectionsCacheAdapterImpl", "Problem fetching user connection statuses", thB3, null, null, 24);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    ky10 ky10Var2 = (ky10) obj2;
                    oil oilVar4 = ky10Var2.c;
                    this.j = oilVar4;
                    this.k = ky10Var2;
                    this.i = true;
                    if (oilVar4.a(this) == vo6Var24) {
                        return vo6Var24;
                    }
                    ky10Var = ky10Var2;
                    oilVar2 = oilVar4;
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ky10Var = (ky10) this.k;
                    oilVar2 = (oil) this.j;
                    hzg.W(obj);
                }
                try {
                    ky10Var.b = null;
                    Unit unit2 = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar2.c(null);
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    this.i = true;
                    if (((VideoUploadWorker) this.j).b((wi20) this.k, (hh20) obj2, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    this.i = true;
                    int i11 = tg30.y;
                    if (((tg30) this.j).m((View) this.k, (Point) obj2, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhy(vok vokVar, nha nhaVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 16;
        this.k = vokVar;
        this.l = nhaVar;
        this.i = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhy(ozu ozuVar, sqw sqwVar, Continuation continuation, l9z l9zVar) {
        super(2, continuation);
        this.h = (byte) 12;
        this.j = ozuVar;
        this.k = sqwVar;
        this.l = l9zVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhy(fvz fvzVar, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.l = fvzVar;
        this.k = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhy(n500 n500Var, v30 v30Var, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 8;
        this.j = n500Var;
        this.l = v30Var;
        this.k = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhy(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhy(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhy(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }
}
