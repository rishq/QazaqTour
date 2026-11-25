package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.qazaqtour.ar.finder.ui.ArFinderPermissionFragment;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.google.android.gms.auth.blockstore.DeleteBytesRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.Task;
import com.mapbox.maps.MapboxMap;
import defpackage.coi;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yu1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu1(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new yu1((ycd) this.j, continuation, obj2, (byte) 0);
            case 1:
                return new yu1(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new yu1(this.j, obj2, continuation, (byte) 2);
            case 3:
                yu1 yu1Var = new yu1((ky1) obj2, continuation, (byte) 3);
                yu1Var.j = obj;
                return yu1Var;
            case 4:
                return new yu1(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new yu1(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new yu1(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new yu1(this.j, obj2, continuation, (byte) 7);
            case 8:
                yu1 yu1Var2 = new yu1((xs4) obj2, continuation, (byte) 8);
                yu1Var2.j = obj;
                return yu1Var2;
            case 9:
                return new yu1(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new yu1(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new yu1(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new yu1(this.j, obj2, continuation, (byte) 12);
            case 13:
                yu1 yu1Var3 = new yu1((n72) obj2, continuation, HttpConstants.CR);
                yu1Var3.j = obj;
                return yu1Var3;
            case 14:
                return new yu1(this.j, obj2, continuation, (byte) 14);
            case 15:
                yu1 yu1Var4 = new yu1((xf2) obj2, continuation, (byte) 15);
                yu1Var4.j = obj;
                return yu1Var4;
            case 16:
                return new yu1(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new yu1(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new yu1(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new yu1(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new yu1(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new yu1(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new yu1(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new yu1(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new yu1(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new yu1(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new yu1(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new yu1(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new yu1(this.j, obj2, continuation, (byte) 28);
            default:
                return new yu1((ycd) this.j, continuation, obj2, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((yu1) create((f3x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((yu1) create((rcg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yu1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r12v26, types: [b2p] */
    /* JADX WARN: Type inference failed for: r12v65 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objK0;
        Object objZ0;
        Object objB;
        Object fctVar;
        Object objK;
        Object objA;
        Object value;
        zyu zyuVar;
        byte b = this.h;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        boolean z = false;
        boolean z2 = false;
        Object obj2 = this.k;
        byte b5 = 1;
        ?? r12 = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    w8 w8Var = new w8((ArFinderPermissionFragment) obj2, (byte) 10);
                    this.i = true;
                    if (ycdVar.collect(w8Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    eh4 eh4Var = ((boq) this.j).p;
                    w8 w8Var2 = new w8((sxn) obj2, (byte) 11);
                    this.i = true;
                    if (eh4Var.collect(w8Var2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    k0 k0Var = new k0(((yy1) this.j).m, (byte) 2);
                    hw1 hw1Var = new hw1((fc3) obj2, (byte) 0);
                    this.i = true;
                    if (k0Var.collect(hw1Var, this) == vo6Var3) {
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
                ky1 ky1Var = (ky1) obj2;
                to6 to6Var = (to6) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(new k0(ky1Var.B, (byte) 6));
                    ia iaVar = new ia(ky1Var, to6Var, (Continuation) null);
                    this.j = null;
                    this.i = true;
                    if (uq50.r(ycdVarV, iaVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                ss1 ss1Var = (ss1) this.j;
                Bitmap bitmap = ss1Var.a;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    y.e("ArFinderSceneViewModel", "MergeImages - Camera captured: " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    e6x e6xVar = ((ky1) obj2).C;
                    Pair pair = new Pair(bitmap, new Integer(ss1Var.b));
                    this.i = true;
                    e6xVar.getClass();
                    e6xVar.m(null, pair);
                    if (Unit.a == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                Bitmap bitmap2 = ((kt1) this.j).a;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    y.e("ArFinderSceneViewModel", "MergeImages - Flags captured: " + bitmap2.getWidth() + "x" + bitmap2.getHeight());
                    e6x e6xVar2 = ((ky1) obj2).E;
                    this.i = true;
                    e6xVar2.l(bitmap2);
                    if (Unit.a == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                st1 st1Var = (st1) this.j;
                Bitmap bitmap3 = st1Var.a;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    y.e("ArFinderSceneViewModel", "MergeImages - Overlay captured: " + bitmap3.getWidth() + "x" + bitmap3.getHeight());
                    e6x e6xVar3 = ((ky1) obj2).F;
                    Pair pair2 = new Pair(bitmap3, st1Var.b);
                    this.i = true;
                    e6xVar3.getClass();
                    e6xVar3.m(null, pair2);
                    if (Unit.a == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                Bitmap bitmap4 = ((wt1) this.j).a;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    y.e("ArFinderSceneViewModel", "MergeImages - Scene captured: " + bitmap4.getWidth() + "x" + bitmap4.getHeight());
                    e6x e6xVar4 = ((ky1) obj2).D;
                    this.i = true;
                    e6xVar4.getClass();
                    e6xVar4.m(null, bitmap4);
                    if (Unit.a == vo6Var8) {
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
                xs4 xs4Var = (xs4) obj2;
                f3x f3xVar = (f3x) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (z11) {
                    if (z11) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((AreaDownloadWorker) xs4Var.g).c();
                this.j = null;
                this.i = true;
                Object objP = xs4Var.p(f3xVar, this);
                return objP == vo6Var9 ? vo6Var9 : objP;
            case 9:
                h02 h02Var = (h02) this.j;
                ofy ofyVar = h02Var.e;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ofyVar.f(s02.TrailDownload);
                    m700 m700Var = h02Var.a;
                    i12 i12Var = (i12) obj2;
                    byte b6 = 5;
                    tb60 tb60Var = new tb60(h02Var, i12Var, z ? 1 : 0, b6);
                    owm owmVar = new owm(h02Var, b6);
                    this.i = true;
                    objK0 = ln1.K0(m700Var.j, new rs(i12Var, tb60Var, m700Var, owmVar, null), this);
                    if (objK0 == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                b700 b700Var = (b700) objK0;
                ofyVar.c(s02.TrailDownload);
                if (!(b700Var instanceof x600)) {
                    if (Intrinsics.f(b700Var, z600.a)) {
                        return b700Var;
                    }
                    k530.a();
                    return null;
                }
                x600 x600Var = (x600) b700Var;
                Throwable th = x600Var.b;
                if (th != null) {
                    throw th;
                }
                final Long l = x600Var.a;
                throw new IllegalStateException(l) { // from class: com.qazaqtour.infra.map.area.download.AreaDownloadOfTrailsUseCase$AreaTrailDownloadException
                    public final Long b;

                    {
                        super("Unknown failure while downloading area: " + l);
                        this.b = l;
                    }

                    public final boolean equals(Object obj3) {
                        if (this == obj3) {
                            return true;
                        }
                        return (obj3 instanceof AreaDownloadOfTrailsUseCase$AreaTrailDownloadException) && Intrinsics.f(this.b, ((AreaDownloadOfTrailsUseCase$AreaTrailDownloadException) obj3).b);
                    }

                    public final int hashCode() {
                        Long l2 = this.b;
                        if (l2 == null) {
                            return 0;
                        }
                        return l2.hashCode();
                    }

                    @Override // java.lang.Throwable
                    public final String toString() {
                        return coi.f(this.b, "AreaTrailDownloadException(areaId=", ")");
                    }
                };
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    x61 x61Var = new x61((AreaDownloadWorker) this.j, (i12) obj2, (Continuation) r12, b5);
                    this.i = true;
                    if (al6.a0(x61Var, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    dc8 dc8Var = (dc8) ((vhi) this.j).c;
                    List list = (List) obj2;
                    this.i = true;
                    dc8Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT DISTINCT _canonicalTrailId FROM table_join_area_to_trail WHERE areaId IN (");
                    p45.l(list.size(), sb);
                    sb.append(")");
                    objZ0 = khg.z0(dc8Var.a, true, false, new u58(sb.toString(), list, b5), this);
                    if (objZ0 == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objZ0 = obj;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = ((Iterable) objZ0).iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(new v30(((Number) it.next()).longValue()));
                }
                return linkedHashSet;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) this.j;
                    har harVar = areaTrailListActivity.s;
                    if (harVar == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    this.i = true;
                    if (harVar.a(areaTrailListActivity, (Long) obj2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                n72 n72Var = (n72) obj2;
                Object i72Var = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    rcg rcgVar = (rcg) this.j;
                    u1s u1sVar = (u1s) ((nqw) n72Var.t).getValue();
                    pcg pcgVarA = rcg.a(rcgVar);
                    pcgVarA.d = new s0f(n72Var, b2);
                    pcgVarA.v = null;
                    pcgVarA.w = null;
                    pcgVarA.x = null;
                    jt8 jt8Var = rcgVar.C;
                    if (jt8Var.a == null) {
                        pcgVarA.t = new xp30(n72Var);
                        pcgVarA.v = null;
                        pcgVarA.w = null;
                        pcgVarA.x = null;
                    }
                    if (jt8Var.b == null) {
                        zh6 zh6Var = n72Var.o;
                        b2s b2sVar = kb20.b;
                        pcgVarA.u = (Intrinsics.f(zh6Var, ofj.h) || Intrinsics.f(zh6Var, ofj.j)) ? xtu.FIT : xtu.FILL;
                    }
                    if (jt8Var.d != cyq.EXACT) {
                        pcgVarA.h = cyq.INEXACT;
                    }
                    rcg rcgVarA = pcgVarA.a();
                    this.j = n72Var;
                    this.i = true;
                    objB = u1sVar.b(rcgVarA, this);
                    if (objB != i72Var) {
                    }
                    return i72Var;
                }
                if (!z16) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n72Var = (n72) this.j;
                hzg.W(obj);
                objB = obj;
                wcg wcgVar = (wcg) objB;
                n72Var.getClass();
                if (wcgVar instanceof rox) {
                    rox roxVar = (rox) wcgVar;
                    return new k72(n72Var.j(roxVar.a), roxVar);
                }
                if (!(wcgVar instanceof eua)) {
                    k530.a();
                    return null;
                }
                eua euaVar = (eua) wcgVar;
                Drawable drawable = euaVar.a;
                i72Var = new i72(drawable != null ? n72Var.j(drawable) : 0, euaVar);
                return i72Var;
            case 14:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    w82 w82Var = (w82) this.j;
                    m4w m4wVar = w82Var.d;
                    z8 z8Var = new z8(w82Var, (MapboxMap) obj2, (byte) 14);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, z8Var, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 15:
                xf2 xf2Var = (xf2) obj2;
                ofy ofyVar2 = xf2Var.b;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                try {
                    if (!z18) {
                        hzg.W(obj);
                        ect ectVar = gct.c;
                        tfj.b(ofyVar2.a(), "AuthBackupRepository", "Deleting user authentication backup...", null, 12);
                        new ArrayList();
                        List listC = a.c("qazaqtour_user_backup_data");
                        cn1.y(listC, "Keys cannot be set to null");
                        DeleteBytesRequest deleteBytesRequest = new DeleteBytesRequest(listC, false);
                        wq30 wq30Var = xf2Var.a;
                        wq30Var.getClass();
                        fey feyVarBuilder = gey.builder();
                        feyVarBuilder.c = new Feature[]{nr30.c};
                        feyVarBuilder.a = new yg20(wq30Var, deleteBytesRequest, (byte) 24);
                        feyVarBuilder.b = false;
                        feyVarBuilder.d = (short) 1669;
                        Task taskDoWrite = wq30Var.doWrite(feyVarBuilder.a());
                        taskDoWrite.getClass();
                        this.j = null;
                        this.i = true;
                        objK = yg8.k(taskDoWrite, this);
                        if (objK == vo6Var15) {
                            return vo6Var15;
                        }
                    } else {
                        if (!z18) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objK = obj;
                    }
                    fctVar = (Boolean) objK;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th2);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.k(ofyVar2.a(), "AuthBackupRepository", "Failed to delete backup data", thB, null, null, 24);
                }
                return new gct(fctVar);
            case 16:
                AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    wvh wvhVar = authBottomSheetFragment.c;
                    if (wvhVar == null) {
                        Intrinsics.l("mediaThirdPartyAuthHandler");
                        throw null;
                    }
                    gsk gskVar = (gsk) wvhVar.get();
                    w1f w1fVar = (w1f) obj2;
                    boolean z20 = ((xsk) ((zpk) authBottomSheetFragment.e.getValue()).d.d.b.getValue()).c;
                    this.i = true;
                    ry7 ry7Var = gskVar.d;
                    Object obj3 = ry7Var.j;
                    if (!(w1fVar instanceof v1f)) {
                        if (w1fVar instanceof s1f) {
                            b4 = 1;
                        } else {
                            b4 = w1fVar instanceof t1f ? (byte) 2 : (byte) -2;
                        }
                    }
                    if (b4 != 0) {
                        if (b4 == 1) {
                            String strZ = s39.z("Sign_Up_Failed");
                            HashMap map = new HashMap();
                            String strK = fbu.k("login_type", map, "GOOGLE", strZ);
                            HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
                            if (map2 == null) {
                                map2 = new HashMap();
                            }
                            map2.put(s39.z("failure_type"), "google_canceled");
                            r01.d(s39.z(strK), map2.isEmpty() ? null : new HashMap(map2));
                        } else {
                            if (b4 != 2) {
                                k530.a();
                                return null;
                            }
                            String str = ((t1f) w1fVar).a;
                            String strZ2 = s39.z("Sign_Up_Failed");
                            HashMap map3 = new HashMap();
                            String strK2 = fbu.k("login_type", map3, "GOOGLE", strZ2);
                            HashMap map4 = !map3.isEmpty() ? new HashMap(map3) : null;
                            if (map4 == null) {
                                map4 = new HashMap();
                            }
                            map4.put(s39.z("failure_type"), "google_failed");
                            String strZ3 = s39.z(strK2);
                            HashMap map5 = map4.isEmpty() ? null : new HashMap(map4);
                            if (map5 == null) {
                                map5 = new HashMap();
                            }
                            map5.put(s39.z("error_text"), str);
                            uq50.e0(new s39(strZ3, map5));
                            AuthBottomSheetFragment authBottomSheetFragment2 = (AuthBottomSheetFragment) ry7Var.f;
                            if (authBottomSheetFragment2.getActivity() != null) {
                                dm2 dm2VarT = authBottomSheetFragment2.T();
                                b6x b6xVar = dm2VarT.c;
                                b6xVar.getClass();
                                e6x e6xVar5 = b6xVar.c;
                                do {
                                    value = e6xVar5.getValue();
                                    ((zl2) b6xVar.U4()).getClass();
                                } while (!e6xVar5.k(value, zl2.c(dm2VarT.U4(), null, false, false, null, new bm2(fos.R(xg2.a)), 15)));
                            }
                        }
                        objA = Unit.a;
                    } else {
                        objA = ry7Var.a(((v1f) w1fVar).a, z20, this);
                        if (objA != vo6Var16) {
                            objA = Unit.a;
                        }
                    }
                    if (objA != vo6Var16) {
                        objA = Unit.a;
                    }
                    if (objA == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    e6x e6xVar6 = ((th2) this.j).d;
                    hh2 hh2Var = new hh2((Throwable) obj2);
                    this.i = true;
                    e6xVar6.m(null, hh2Var);
                    if (Unit.a == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                String message = new gh2().getMessage();
                y.a("AuthLoginWithIdentityServiceUseCase", message != null ? message : "Unknown error");
                return Unit.a;
            case 18:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    e6x e6xVar7 = ((th2) this.j).e;
                    sh2 sh2Var = new sh2((hvp) obj2, z2 ? 1 : 0);
                    this.i = true;
                    if (e6xVar7.collect(sh2Var, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 19:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    e6x e6xVar8 = ((fi2) this.j).d;
                    uh2 uh2Var = new uh2((Throwable) obj2);
                    this.i = true;
                    e6xVar8.m(null, uh2Var);
                    if (Unit.a == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                String message2 = new gh2().getMessage();
                y.a("AuthLoginWithIdentityServiceUseCase", message2 != null ? message2 : "Unknown error");
                return Unit.a;
            case 20:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    e6x e6xVar9 = ((fi2) this.j).e;
                    sh2 sh2Var2 = new sh2((hvp) obj2, b5);
                    this.i = true;
                    if (e6xVar9.collect(sh2Var2, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 21:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    e6x e6xVar10 = ((ri2) this.j).d;
                    gi2 gi2Var = new gi2((Throwable) obj2);
                    this.i = true;
                    e6xVar10.m(null, gi2Var);
                    if (Unit.a == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                String message3 = new gh2().getMessage();
                y.a("AuthLoginWithIdentityServiceUseCase", message3 != null ? message3 : "Unknown error");
                return Unit.a;
            case 22:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    e6x e6xVar11 = ((ri2) this.j).e;
                    sh2 sh2Var3 = new sh2((hvp) obj2, b3);
                    this.i = true;
                    if (e6xVar11.collect(sh2Var3, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 23:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    e6x e6xVar12 = ((ij2) this.j).d;
                    yi2 yi2Var = new yi2((Throwable) obj2);
                    this.i = true;
                    e6xVar12.m(null, yi2Var);
                    if (Unit.a == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                String message4 = new gh2().getMessage();
                y.a("AuthRegisterWithIdentityServiceUseCase", message4 != null ? message4 : "Unknown error");
                return Unit.a;
            case 24:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    e6x e6xVar13 = ((ij2) this.j).e;
                    sh2 sh2Var4 = new sh2((hvp) obj2, (byte) 3);
                    this.i = true;
                    if (e6xVar13.collect(sh2Var4, this) == vo6Var24) {
                        return vo6Var24;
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
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    this.i = true;
                    if (((vk2) this.j).f.emit((pee) obj2, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dm2 dm2Var = (dm2) obj2;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    if (((qm2) ((rm2) this.j)).a) {
                        hjf hjfVar = dm2Var.g;
                        hjfVar.a.setValue(hjfVar, hjf.b[0], Boolean.TRUE);
                    }
                    jj2 jj2Var = dm2Var.f;
                    this.i = true;
                    if (jj2Var.a.a(this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    this.i = true;
                    if (((ir1) ((sk2) this.j).b).c((m6t) obj2, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    f13 f13Var = (f13) this.j;
                    if (f13Var != null && (zyuVar = f13Var.a) != null) {
                        uhl uhlVar = (uhl) obj2;
                        if (zyuVar.f() > 0 && zyuVar.f() < Integer.MAX_VALUE) {
                            a13 a13Var = a13.a;
                            if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                                uhlVar.setValue(Boolean.TRUE);
                                int iF = zyuVar.f();
                                this.i = true;
                                if (zyuVar.h(iF, this) == vo6Var28) {
                                    return vo6Var28;
                                }
                            }
                        }
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z33 = this.i;
                if (!z33) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    fl flVar = new fl((Continuation) r12, (v23) obj2, HttpConstants.CR);
                    this.i = true;
                    if (uq50.r(ycdVar2, flVar, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z33) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
