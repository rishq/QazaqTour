package defpackage;

import android.app.Activity;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$ShowWaypointContent;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8l extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8l(ycd ycdVar, Continuation continuation, Object obj, byte b) {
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
                return new w8l((ycd) this.j, continuation, obj2, (byte) 0);
            case 1:
                return new w8l(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new w8l(this.j, obj2, continuation, (byte) 2);
            case 3:
                w8l w8lVar = new w8l((hal) obj2, continuation, (byte) 3);
                w8lVar.j = obj;
                return w8lVar;
            case 4:
                return new w8l(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new w8l(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new w8l(this.j, obj2, continuation, (byte) 6);
            case 7:
                w8l w8lVar2 = new w8l((u2m) obj2, continuation, (byte) 7);
                w8lVar2.j = obj;
                return w8lVar2;
            case 8:
                w8l w8lVar3 = new w8l(continuation, (s6m) obj2);
                w8lVar3.j = obj;
                return w8lVar3;
            case 9:
                return new w8l((ycd) this.j, continuation, obj2, (byte) 9);
            case 10:
                return new w8l((ycd) this.j, continuation, obj2, (byte) 10);
            case 11:
                return new w8l(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new w8l((ycd) this.j, continuation, obj2, (byte) 12);
            case 13:
                return new w8l((NavigatorComposeFragment) this.j, (MapDisplayFragment) obj2, continuation, HttpConstants.CR);
            case 14:
                return new w8l(this.j, obj2, continuation, (byte) 14);
            case 15:
                w8l w8lVar4 = new w8l((zam) obj2, continuation, (byte) 15);
                w8lVar4.j = obj;
                return w8lVar4;
            case 16:
                return new w8l(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new w8l(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new w8l(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new w8l(this.j, obj2, continuation, (byte) 19);
            case 20:
                w8l w8lVar5 = new w8l((a) obj2, continuation, (byte) 20);
                w8lVar5.j = obj;
                return w8lVar5;
            case 21:
                return new w8l(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new w8l(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new w8l(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new w8l(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new w8l(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                w8l w8lVar6 = new w8l(this.j, obj2, continuation, (byte) 26);
                w8lVar6.i = ((Boolean) obj).booleanValue();
                return w8lVar6;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new w8l((a) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new w8l(this.j, obj2, continuation, (byte) 28);
            default:
                return new w8l(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((w8l) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((w8l) create((s2m) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((w8l) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((w8l) create((b40) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((w8l) create((tz00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((w8l) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((w8l) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x041e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v64 */
    /* JADX WARN: Type inference failed for: r10v66 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object value;
        Object objB;
        Object objB2;
        Unit unit;
        Object objK0;
        Object objK1;
        Object objO;
        List<zq20> waypoints;
        Object objM;
        a aVar;
        Object objF;
        byte b = this.h;
        byte b2 = 11;
        byte b3 = 2;
        byte b4 = 3;
        boolean zBooleanValue = false;
        Object obj2 = this.k;
        byte b5 = 1;
        zq20 zq20Var = 0;
        Object obj3 = null;
        zq20Var = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    ofb ofbVar = new ofb((ModularUpsellFragment) obj2, (byte) 21);
                    this.i = true;
                    if (ycdVar.collect(ofbVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                s9l s9lVar = (s9l) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    objC = s9lVar.e.C(s9lVar.U4(), (y20) obj2, this);
                    if (objC == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = obj;
                }
                tp10 tp10Var = (tp10) objC;
                s9lVar.getClass();
                b6x b6xVar = s9lVar.c;
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, tp10Var));
                return Unit.a;
            case 2:
                cn10 cn10Var = (cn10) obj2;
                s9l s9lVar2 = (s9l) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ymx ymxVar = s9lVar2.h;
                    List listI6 = s9l.I6(cn10Var);
                    l9l l9lVar = new l9l(s9lVar2, cn10Var, null, (byte) 1);
                    this.i = true;
                    if (((hnx) ymxVar).h(listI6, l9lVar, this) == vo6Var3) {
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
                hal halVar = (hal) obj2;
                sm2 sm2Var = (sm2) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    tfj.i(halVar.l.a(), "UserDataUpdater", d6e.p("authUpdate: ", sm2Var.c), null, 12);
                    this.j = null;
                    this.i = true;
                    if (halVar.a(this) == vo6Var4) {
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
                    c6x c6xVar = (c6x) this.j;
                    ofb ofbVar2 = new ofb((abl) obj2, (byte) 22);
                    this.i = true;
                    if (c6xVar.collect(ofbVar2, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    c6x c6xVar2 = (c6x) this.j;
                    ofb ofbVar3 = new ofb((zt9) obj2, (byte) 23);
                    this.i = true;
                    if (c6xVar2.collect(ofbVar3, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    c6x c6xVar3 = (c6x) this.j;
                    ofb ofbVar4 = new ofb((ch10) obj2, (byte) 24);
                    this.i = true;
                    Object objCollect = c6xVar3.collect(new m1j(ofbVar4, (byte) 28), this);
                    if (objCollect != vo6Var7) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                s2m s2mVar = (s2m) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    boolean z9 = s2mVar.a;
                    f3r f3rVar = s2mVar.b;
                    maw mawVar = s2mVar.c;
                    if (z9) {
                        return q2m.a;
                    }
                    this.j = null;
                    this.i = true;
                    objB = ((u2m) obj2).b(f3rVar, mawVar, this);
                    if (objB == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                return (r2m) objB;
            case 8:
                s6m s6mVar = (s6m) obj2;
                Object obj4 = this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    ((Boolean) obj4).getClass();
                    tfj.i(s6mVar.y.a(), "NavigatorBehaviorDelegate", "Map controllers integrated, check for action to handle", null, 12);
                    this.j = null;
                    this.i = true;
                    objB2 = s6mVar.b(this);
                    if (objB2 == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB2 = obj;
                }
                qlo qloVar = (qlo) objB2;
                if (qloVar != null) {
                    s6mVar.h.E6(new p6k(qloVar, MapPageContext.Navigator, v6k.UiHostAutoTrigger));
                }
                a aVar2 = s6mVar.e;
                dgh[] dghVarArr = a.q2;
                aVar2.O6(false);
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    w8b w8bVar = (w8b) this.j;
                    w8l w8lVar = new w8l(null, (s6m) obj2);
                    this.i = true;
                    if (uq50.r(w8bVar, w8lVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ged gedVar = (ged) this.j;
                    u5m u5mVar = new u5m(zq20Var, (s6m) obj2, b4);
                    this.i = true;
                    if (uq50.r(gedVar, u5mVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    zum zumVarU0 = ((NavigatorComposeFragment) this.j).u0();
                    ubk ubkVar = new ubk((c6x) obj2, (byte) 11);
                    this.i = true;
                    Object objCollect2 = ubkVar.collect(new vkm(zumVarU0, b4), this);
                    if (objCollect2 != vo6Var12) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    e1s e1sVar = (e1s) this.j;
                    e8m e8mVar = new e8m(zBooleanValue ? (byte) 1 : (byte) 0, (NavigatorComposeFragment) obj2, zq20Var);
                    this.i = true;
                    if (uq50.r(e1sVar, e8mVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                MapDisplayFragment mapDisplayFragment = (MapDisplayFragment) obj2;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    zum zumVarU1 = ((NavigatorComposeFragment) this.j).u0();
                    ycd mapBoundsChangeFlow = mapDisplayFragment.getMapBoundsChangeFlow();
                    c6x isFlyingToFlow = mapDisplayFragment.getIsFlyingToFlow();
                    this.i = true;
                    Object objK2 = ln1.K0(zumVarU1.m, new qcm((Object) zumVarU1, (Object) mapBoundsChangeFlow, (Object) isFlyingToFlow, (Continuation) null, (byte) 8), this);
                    Object obj5 = objK2;
                    if (objK2 != vo6Var14) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    nd10 nd10Var = (nd10) this.j;
                    y50 y50Var = ((r5k) obj2).a;
                    this.i = true;
                    ArrayList arrayList = nd10Var.d;
                    Iterator it = arrayList.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (((r5k) it.next()).a != y50Var) {
                            i++;
                        }
                    }
                    boolean zF = Intrinsics.f(arrayList.get(i), nd10Var.c.b.getValue());
                    y50 y50Var2 = ((r5k) arrayList.get(i)).a;
                    y50Var2.getClass();
                    r5k r5kVar = new r5k(y50Var2, false);
                    arrayList.set(i, r5kVar);
                    if (zF) {
                        nd10Var.b.m(null, r5kVar);
                        unit = Unit.a;
                        if (unit != vo6.COROUTINE_SUSPENDED) {
                            unit = Unit.a;
                        }
                    } else {
                        unit = Unit.a;
                    }
                    if (unit == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                zam zamVar = (zam) obj2;
                b40 b40Var = (b40) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    long remoteId = b40Var.getRemoteId();
                    skd skdVar = zamVar.c;
                    this.j = null;
                    this.i = true;
                    objK0 = ln1.K0((io6) skdVar.e, new wc1(skdVar, remoteId, null, (byte) 8), this);
                    if (objK0 == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                p0u p0uVar = (p0u) objK0;
                zamVar.d.invoke(p0uVar != null ? new d68(p0uVar) : c68.GenericError);
                return Unit.a;
            case 16:
                g1s g1sVar = (g1s) obj2;
                kbm kbmVar = (kbm) this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    byte b6 = 10;
                    oh4 oh4VarC = ued.c(j740.w(new w8b(kbmVar.l, (byte) 3), new i1m(b6), j740.g), new jz(zq20Var, kbmVar, g1sVar, b2));
                    ybk ybkVar = new ybk(kbmVar, g1sVar, b6);
                    this.i = true;
                    if (oh4VarC.collect(ybkVar, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    w8b w8bVar2 = new w8b(((ugm) this.j).Y(), (byte) 1);
                    ybm ybmVar = new ybm((t6m) obj2, b5);
                    this.i = true;
                    if (w8bVar2.collect(ybmVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                aum aumVar = (aum) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    oed oedVar = new oed((nfd) aumVar.o.f, new gs(b3, zq20Var, (byte) 6), (byte) 0);
                    rcm rcmVar = new rcm(aumVar, (Activity) obj2);
                    this.i = true;
                    if (oedVar.collect(rcmVar, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ycd ycdVarM = ((ugm) this.j).M();
                    scm scmVar = new scm((aum) obj2, zBooleanValue ? (byte) 1 : (byte) 0);
                    this.i = true;
                    if (ycdVarM.collect(scmVar, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                tz00 tz00Var = (tz00) this.j;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    v30 v30Var = (v30) tz00Var.b;
                    f40 f40Var = (f40) tz00Var.c;
                    boolean zBooleanValue2 = ((Boolean) tz00Var.d).booleanValue();
                    if (f40Var != null) {
                        unm unmVar = ((a) obj2).z1;
                        this.j = null;
                        this.i = true;
                        objK1 = ln1.K0((io6) unmVar.d, new mtv(zBooleanValue2, unmVar, v30Var, (Continuation) null), this);
                        if (objK1 == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
                if (!z22) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objK1 = obj;
                zBooleanValue = ((Boolean) objK1).booleanValue();
                return Boolean.valueOf(zBooleanValue);
            case 21:
                NavigatorAction$ShowWaypointContent navigatorAction$ShowWaypointContent = (NavigatorAction$ShowWaypointContent) obj2;
                a aVar3 = (a) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    nw3 nw3VarI = cn1.i(((jtj) aVar3.F).a());
                    this.i = true;
                    objO = cn3.O(nw3VarI, this);
                    if (objO == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                b40 b40Var2 = (b40) objO;
                if (b40Var2 != null && (waypoints = b40Var2.getWaypoints()) != null) {
                    for (Object obj6 : waypoints) {
                        if (((zq20) obj6).getRemoteId() == navigatorAction$ShowWaypointContent.c) {
                            obj3 = obj6;
                            zq20Var = (zq20) obj3;
                        }
                    }
                    zq20Var = (zq20) obj3;
                }
                if (zq20Var != 0) {
                    aVar3.B6(new byl(new vak(navigatorAction$ShowWaypointContent.b, zq20Var, String.valueOf(zq20Var.getOrder()))));
                    aVar3.J6();
                } else {
                    tfj.h(aVar3.W.a(), "NavigatorFragmentViewModel", d6e.i(navigatorAction$ShowWaypointContent.c, "Unable to find waypoint "), null, null, null, 28);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    this.i = true;
                    if (((a) this.j).N1.send((n73) obj2, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    i3m i3mVar = ((a) this.j).b2;
                    boolean z26 = ((uzl) ((v13) obj2)).b;
                    this.i = true;
                    if (i3mVar.e(z26, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    i3m i3mVar2 = ((a) this.j).b2;
                    this.i = true;
                    i3mVar2.c.b(new bjm((cm0) obj2));
                    if (Unit.a == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                a aVar4 = (a) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    w8b w8bVar3 = new w8b(aVar4.Z1, (byte) 3);
                    this.i = true;
                    objM = cn3.M(w8bVar3, this);
                    if (objM == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                v6u v6uVar = (v6u) objM;
                hz0 hz0Var = aVar4.u;
                String strValueOf = String.valueOf(v6uVar.a);
                ol0 ol0Var = v6uVar.b;
                hz0Var.b(new rpm(((spm) obj2).getAnalyticsReason(), strValueOf, ol0Var, Boolean.valueOf(ol0Var != null)));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                boolean z29 = this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lp3 lp3Var = ((a) this.j).i;
                List listL0 = gfj.l0(lp3Var.R3(), (qlo) obj2, z29);
                listL0.getClass();
                lp3Var.v(listL0);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    aVar = (a) obj2;
                    gvi gviVar = aVar.J;
                    this.j = aVar;
                    this.i = true;
                    objF = gviVar.f(this);
                    if (objF == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a aVar5 = (a) this.j;
                    hzg.W(obj);
                    aVar = aVar5;
                    objF = obj;
                }
                atm atmVar = new atm(objF != null);
                dgh[] dghVarArr2 = a.q2;
                aVar.L6(atmVar);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    a aVar6 = (a) this.j;
                    ArrayList arrayListF = a5i.f((b40) obj2);
                    this.i = true;
                    if (aVar6.h.j(arrayListF, this) == vo6Var29) {
                        return vo6Var29;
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
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    ycd ycdVarB = ((fbi) this.j).b();
                    ybm ybmVar2 = new ybm((t6m) obj2, b3);
                    this.i = true;
                    if (ycdVarB.collect(ybmVar2, this) == vo6Var30) {
                        return vo6Var30;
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
    public /* synthetic */ w8l(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8l(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8l(Continuation continuation, s6m s6mVar) {
        super(2, continuation);
        this.h = (byte) 8;
        this.k = s6mVar;
    }
}
