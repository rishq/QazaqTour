package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.qazaqtour.ui.settings.notifications.NotificationSettingsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.Optional;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tim extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tim(ycd ycdVar, Continuation continuation, Fragment fragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = fragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new tim(this.j, obj2, continuation, (byte) 0);
            case 1:
                tim timVar = new tim((bnm) obj2, continuation, (byte) 1);
                timVar.j = obj;
                return timVar;
            case 2:
                return new tim(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new tim(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new tim(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new tim(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new tim(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new tim(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new tim(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new tim(this.j, obj2, continuation, (byte) 9);
            case 10:
                tim timVar2 = new tim((sm3) obj2, continuation, (byte) 10);
                timVar2.j = obj;
                return timVar2;
            case 11:
                return new tim((ycd) this.j, continuation, (Fragment) obj2, (byte) 11);
            case 12:
                return new tim((ycd) this.j, continuation, (Fragment) obj2, (byte) 12);
            case 13:
                return new tim((emn) this.j, (uvp) obj2, continuation, HttpConstants.CR);
            case 14:
                tim timVar3 = new tim((emn) obj2, continuation, (byte) 14);
                timVar3.j = obj;
                return timVar3;
            case 15:
                return new tim(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new tim(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new tim(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new tim(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new tim(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new tim(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new tim(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new tim(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new tim(this.j, obj2, continuation, (byte) 23);
            case 24:
                tim timVar4 = new tim((phm) obj2, continuation, (byte) 24);
                timVar4.j = obj;
                return timVar4;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new tim(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new tim(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new tim(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new tim((ycd) this.j, continuation, (Fragment) obj2, (byte) 28);
            default:
                return new tim(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tim) create((g68) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((tim) create((zjn) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((tim) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tim) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v136 */
    /* JADX WARN: Type inference failed for: r1v137 */
    /* JADX WARN: Type inference failed for: r1v44, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v45, types: [m7h] */
    /* JADX WARN: Type inference failed for: r1v49, types: [m7h] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        Object objReceive;
        Unit unitN;
        String str;
        Object objL;
        File file;
        Object value;
        Object objB2;
        Long l;
        Object value2;
        Object objA;
        Object objK0;
        Object value3;
        Object objA2;
        Object value4;
        Object objA3;
        Object value5;
        Object objA4;
        byte b = this.h;
        byte b2 = 7;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 0;
        byte b6 = 2;
        Object obj2 = this.k;
        byte b7 = 1;
        ?? r10 = 0;
        iqa iqaVar = null;
        file = null;
        File file2 = null;
        switch (b) {
            case 0:
                vim vimVar = (vim) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                byte b8 = 1;
                if (!z) {
                    hzg.W(obj);
                    c6x c6xVarOfflineRetryStateFlow = vimVar.c.offlineRetryStateFlow((mr4) obj2);
                    rim rimVar = new rim(vimVar, b8);
                    this.i = true;
                    if (c6xVarOfflineRetryStateFlow.collect(rimVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 1:
                g68 g68Var = (g68) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    swf swfVar = (swf) ((bnm) obj2).e;
                    this.j = null;
                    this.i = true;
                    if (swfVar.H(g68Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    k98 k98Var = ((drm) this.j).c;
                    rhm rhmVar = new rhm((brm) obj2, (Continuation) r10, b3);
                    this.i = true;
                    if (jq6.x(k98Var, rhmVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) this.j;
                    k7i k7iVar = k7i.RESUMED;
                    vrm vrmVar = new vrm((dsm) obj2, r10, b5);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, vrmVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    lzv lzvVar = ((dsm) this.j).t;
                    this.i = true;
                    if (((ozv) lzvVar).a((h40) obj2, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                aum aumVar = (aum) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    dk9 dk9VarW = j740.w(cn1.i(((jtj) aumVar.F).a()), new i1m((byte) 19), j740.g);
                    m4w m4wVar = aumVar.L;
                    m4wVar.getClass();
                    vu9 vu9Var = wu9.c;
                    long jN0 = cn1.n0(bb20.G0(30, cv9.SECONDS));
                    if (jN0 <= 0) {
                        k530.l("Sample period should be positive");
                        return null;
                    }
                    ycd[] ycdVarArr = {dk9VarW, new gv6(new sdd(jN0, m4wVar, null), (byte) 1)};
                    int i = ued.a;
                    hh4 hh4VarB = ued.b(w52.r(ycdVarArr));
                    rhm rhmVar2 = new rhm((Object) aumVar, (Continuation) r10, (byte) 6);
                    this.i = true;
                    if (uq50.r(hh4VarB, rhmVar2, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ti00 ti00Var = ((qum) this.j).b;
                    yh00 yh00Var = new yh00(((isb) obj2).a, oxe.GetNearbyTrailsLoad, null, null, 28);
                    this.i = true;
                    objB = ti00Var.b(yh00Var, this);
                    if (objB == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                t60 t60VarO = aij.O((xkz) objB);
                if (t60VarO != null) {
                    return new qg6(t60VarO);
                }
                return null;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    m4w m4wVar2 = ((zum) this.j).s;
                    uum uumVar = new uum(((gf00) obj2).b());
                    this.i = true;
                    if (m4wVar2.emit(uumVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    e1s e1sVar = ((k0n) this.j).c.e;
                    hol holVar = new hol(b4);
                    this.i = true;
                    if (e1sVar.b.collect(holVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    this.i = true;
                    if (((l5n) this.j).a.f(fil.UserInput, (Function2) obj2, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                ?? r1 = this.i;
                try {
                    if (r1 == 0) {
                        hzg.W(obj);
                        y1x y1xVarF0 = ln1.f0((to6) this.j, null, null, new cb9(b6, r10, (byte) 21), 3);
                        this.j = y1xVarF0;
                        this.i = true;
                        objReceive = ((sm3) obj2).receive(this);
                        r1 = y1xVarF0;
                        if (objReceive == vo6Var11) {
                            return vo6Var11;
                        }
                    } else {
                        if (r1 != 1) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m7h m7hVar = (m7h) this.j;
                        hzg.W(obj);
                        objReceive = obj;
                        r1 = m7hVar;
                    }
                    r1.a(null);
                    r10 = objReceive;
                    return r10;
                } catch (Throwable th) {
                    r1.a(r10);
                    throw th;
                }
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    g1s g1sVar = (g1s) this.j;
                    rhm rhmVar3 = new rhm((Continuation) r10, (NotificationSettingsFragment) obj2, b2);
                    this.i = true;
                    if (uq50.r(g1sVar, rhmVar3, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    rhm rhmVar4 = new rhm((Continuation) r10, (Fragment) obj2, (byte) 10);
                    this.i = true;
                    if (uq50.r(ycdVar, rhmVar4, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    wvp wvpVar = ((emn) this.j).r;
                    this.i = true;
                    wvpVar.getClass();
                    if (!Intrinsics.f(((uvp) obj2).getPermissionString(), "android.permission.CAMERA") || (unitN = wvpVar.d.n()) != vo6Var14) {
                        unitN = Unit.a;
                    }
                    if (unitN == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                emn emnVar = (emn) obj2;
                e6x e6xVar = emnVar.C;
                zjn zjnVar = (zjn) this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    if (!((fmn) e6xVar.getValue()).b) {
                        if (zjnVar != null && (str = zjnVar.c) != null) {
                            mq50 mq50Var = emnVar.c;
                            this.j = null;
                            this.i = true;
                            objL = mq50Var.l(str, this);
                            if (objL == vo6Var15) {
                                return vo6Var15;
                            }
                        }
                        file = file2;
                        do {
                            value = e6xVar.getValue();
                        } while (!e6xVar.k(value, fmn.a((fmn) value, file, false, null, null, false, false, false, false, null, 8190)));
                    }
                    return Unit.a;
                }
                if (!z14) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objL = obj;
                file2 = (File) objL;
                file = file2;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, fmn.a((fmn) value, file, false, null, null, false, false, false, false, null, 8190)));
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (z15) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                gmn gmnVar = (gmn) this.j;
                String name = gmnVar.a.getName();
                name.getClass();
                String name2 = gmnVar.b.getName();
                Long l2 = gmnVar.f;
                mqa mqaVar = l2 != null ? new mqa(l2.longValue(), "", null, 0, 0.0d) : null;
                vie vieVar = gmnVar.c;
                if (vieVar != null) {
                    double d = vieVar.b;
                    double d2 = vieVar.c;
                    n3l n3lVar = vieVar.d;
                    iqaVar = new iqa(d, d2, n3lVar != null ? Double.valueOf(n3lVar.a) : null);
                }
                long j = gmnVar.e;
                nqa nqaVar = new nqa(0L, null, null, name, name2, new jqa(mqaVar, iqaVar, j), new kqa(j, lqa.ACTIVE), 3);
                dc8 dc8Var = ((jnn) obj2).c;
                this.i = true;
                Object objT = dc8Var.T(nqaVar, this);
                return objT == vo6Var16 ? vo6Var16 : objT;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (z16) {
                    if (z16) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                jnn jnnVar = (jnn) this.j;
                long j2 = ((zjn) obj2).a;
                this.i = true;
                Object objK1 = ln1.K0(jnnVar.d, new q1(jnnVar, j2, null, (byte) 8), this);
                return objK1 == vo6Var17 ? vo6Var17 : objK1;
            case 17:
                vnn vnnVar = (vnn) obj2;
                jnn jnnVar2 = (jnn) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    yza yzaVar = jnnVar2.b;
                    f4k f4kVar = new f4k(jnnVar2, vnnVar, (Continuation) r10, b2);
                    this.i = true;
                    objB2 = yzaVar.b(f4kVar, this);
                    if (objB2 == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(objB2);
                if (thB == null) {
                } else {
                    tfj.h(jnnVar2.g.a(), "ObservationDataRepository", "Failed to submit observation feedback " + vnnVar, thB, null, null, 24);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    this.i = true;
                    if (((wpn) this.j).i.e((LogbookEntryPoint) obj2, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    e1s e1sVar2 = ((jrn) this.j).h;
                    ly9 ly9Var = new ly9((Function0) obj2, (byte) 3);
                    this.i = true;
                    if (e1sVar2.b.collect(ly9Var, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 20:
                htn htnVar = (htn) this.j;
                e6x e6xVar2 = htnVar.w;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    Object value6 = e6xVar2.getValue();
                    Continuation continuation = null;
                    ytn ytnVar = value6 instanceof ytn ? (ytn) value6 : null;
                    if (ytnVar != null && ytnVar.g) {
                        tfj.i(htnVar.g.a(), "ObservationPageViewModel", "Delete observation already in progress, ignoring request", null, 12);
                        return Unit.a;
                    }
                    ztn ztnVar = (ztn) e6xVar2.getValue();
                    if (ztnVar != null) {
                        if (ztnVar instanceof vtn) {
                            l = new Long(((vtn) ztnVar).a);
                        } else if (ztnVar instanceof wtn) {
                            l = null;
                        } else if (ztnVar instanceof ytn) {
                            l = new Long(((ytn) ztnVar).a);
                        }
                        if (l == null) {
                            return Unit.a;
                        }
                        long jLongValue = l.longValue();
                        do {
                            value2 = e6xVar2.getValue();
                            objA = (ztn) value2;
                            if (objA instanceof ytn) {
                                objA = ytn.a((ytn) objA, null, null, false, true, false, 959);
                            }
                        } while (!e6xVar2.k(value2, objA));
                        dsn dsnVar = htnVar.j;
                        this.i = true;
                        jnn jnnVar3 = (jnn) dsnVar;
                        objK0 = ln1.K0(jnnVar3.d, new q1(jnnVar3, jLongValue, continuation, (byte) 8), this);
                        if (objK0 == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (!z20) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objK0 = obj;
                urn urnVar = (urn) objK0;
                if (urnVar != null) {
                    if (urnVar instanceof trn) {
                        do {
                            value5 = e6xVar2.getValue();
                            objA4 = (ztn) value5;
                            if (objA4 instanceof ytn) {
                                objA4 = ytn.a((ytn) objA4, null, null, false, false, false, 927);
                            }
                        } while (!e6xVar2.k(value5, objA4));
                        ((Function0) obj2).invoke();
                    } else if (urnVar instanceof rrn) {
                        do {
                            value4 = e6xVar2.getValue();
                            objA3 = (ztn) value4;
                            if (objA3 instanceof ytn) {
                                objA3 = ytn.a((ytn) objA3, null, xtn.GENERIC, false, false, false, 943);
                            }
                        } while (!e6xVar2.k(value4, objA3));
                    } else if (urnVar instanceof srn) {
                        do {
                            value3 = e6xVar2.getValue();
                            objA2 = (ztn) value3;
                            if (objA2 instanceof ytn) {
                                objA2 = ytn.a((ytn) objA2, null, xtn.OFFLINE, false, false, false, 943);
                            }
                        } while (!e6xVar2.k(value3, objA2));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    Long l3 = (Long) this.j;
                    if (l3 == null) {
                        return Unit.a;
                    }
                    htn htnVar2 = (htn) obj2;
                    dvn dvnVar = htnVar2.q;
                    long jLongValue2 = l3.longValue();
                    isn isnVar = new isn(htnVar2, b6);
                    this.i = true;
                    if (dvnVar.a(jLongValue2, isnVar, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    ObservationsActivity observationsActivity = (ObservationsActivity) this.j;
                    har harVar = observationsActivity.s;
                    if (harVar == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    this.i = true;
                    if (harVar.a(observationsActivity, (Long) obj2, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    eh4 eh4Var = ((myn) this.j).q;
                    l37 l37Var = new l37((Context) obj2, b3);
                    this.i = true;
                    if (eh4Var.collect(l37Var, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                phm phmVar = (phm) obj2;
                add addVar = (add) this.j;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    s9 s9Var = (s9) phmVar.d;
                    s9Var.getClass();
                    ycn ycnVar = new ycn(s9Var.a.k.t() ? new tr(new cgu(new tqg((anc) phmVar.c, r10, b6)), (byte) 5) : new gv6(y9a.b, b6), b6);
                    this.j = null;
                    this.i = true;
                    if (uq50.B(addVar, ycnVar, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new rd1((w5x) this.j, (byte) 24));
                    sg7 sg7Var = new sg7((uad) obj2, r10, b7);
                    this.i = true;
                    if (uq50.r(cguVarN0, sg7Var, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    sfk sfkVar = ((e1o) this.j).a;
                    Object obj3 = ((Optional) obj2).get();
                    obj3.getClass();
                    long jLongValue3 = ((Number) obj3).longValue();
                    this.i = true;
                    if (sfkVar.q0(jLongValue3, false, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ContentListFragment contentListFragment = (ContentListFragment) obj2;
                z4o z4oVar = (z4o) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    o38 o38Var = z4oVar.a;
                    kzi kziVar = new kzi(z4oVar.b, true, z4oVar.c, z4oVar.d, 48);
                    q qVarRequireActivity = contentListFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    l8i viewLifecycleOwner = contentListFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    yr0 yr0Var = yr0.OnSavedListsTab;
                    this.i = true;
                    if (o38Var.e(kziVar, qVarRequireActivity, viewLifecycleOwner, yr0Var, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    g1s g1sVar2 = (g1s) this.j;
                    pco pcoVar = new pco(r10, (OtherUserReviewsFragment) obj2, b5);
                    this.i = true;
                    if (uq50.r(g1sVar2, pcoVar, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                h56 h56Var = (h56) obj2;
                long j3 = h56Var.a;
                cdo cdoVar = (cdo) this.j;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    if (cdoVar.c.k.r(j3)) {
                        ((v78) cdoVar.d).W(j3, h56Var.b);
                        x320 x320Var = cdoVar.e;
                        this.i = true;
                        Object objEmit = x320Var.a.emit(new Long(j3), this);
                        if (objEmit != vo6Var30) {
                            objEmit = Unit.a;
                        }
                        if (objEmit == vo6Var30) {
                            return vo6Var30;
                        }
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tim(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tim(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
