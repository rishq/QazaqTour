package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.widget.Toast;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.settings.contacts.sync.ContactSettingsFragment;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l26 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l26(ycd ycdVar, Continuation continuation, Object obj, byte b) {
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
                return new l26(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new l26(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new l26((ycd) this.j, continuation, obj2, (byte) 2);
            case 3:
                return new l26((ycd) this.j, continuation, obj2, (byte) 3);
            case 4:
                return new l26((ycd) this.j, continuation, obj2, (byte) 4);
            case 5:
                l26 l26Var = new l26((ko40) obj2, continuation, (byte) 5);
                l26Var.j = obj;
                return l26Var;
            case 6:
                return new l26((ycd) this.j, continuation, obj2, (byte) 6);
            case 7:
                return new l26((ycd) this.j, continuation, obj2, (byte) 7);
            case 8:
                return new l26(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new l26(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new l26(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new l26(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new l26(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new l26((ao6) this.j, (List) obj2, continuation, HttpConstants.CR);
            case 14:
                return new l26(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new l26(this.j, obj2, continuation, (byte) 15);
            case 16:
                l26 l26Var2 = new l26((ov9) obj2, continuation, (byte) 16);
                l26Var2.j = obj;
                return l26Var2;
            case 17:
                return new l26(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new l26(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new l26(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new l26(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new l26(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new l26((ka7) obj2, continuation, (byte) 22);
            case 23:
                l26 l26Var3 = new l26((CustomRouteEditorActivity) obj2, continuation, (byte) 23);
                l26Var3.j = obj;
                return l26Var3;
            case 24:
                return new l26((ycd) this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new l26(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new l26(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new l26(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                l26 l26Var4 = new l26((dl) obj2, continuation, (byte) 28);
                l26Var4.j = (ulq) obj;
                return l26Var4;
            default:
                return new l26(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((l26) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((l26) create((y27) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((l26) create((ulq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((l26) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objK0;
        Object value;
        Object obj2;
        Object obj3;
        Object objK;
        ae0 ae0Var;
        Object objU0;
        Object objD;
        e6x e6xVar;
        Object objP;
        Object objF;
        byte b = this.h;
        byte b2 = 7;
        byte b3 = 9;
        byte b4 = 5;
        byte b5 = 23;
        int i = 2;
        byte b6 = 4;
        byte b7 = 10;
        byte b8 = 3;
        byte b9 = 0;
        Object obj4 = this.k;
        byte b10 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objInvoke = ((Function2) this.j).invoke((pvq) obj4, this);
                    return objInvoke == vo6Var ? vo6Var : objInvoke;
                }
                if (z) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                Function2 function2 = (Function2) this.j;
                Object obj5 = ((els) obj4).b;
                this.i = true;
                Object objInvoke2 = function2.invoke(obj5, this);
                return objInvoke2 == vo6Var2 ? vo6Var2 : objInvoke2;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    qx5 qx5Var = new qx5(continuation, (ConnectionsFragment) obj4, b8);
                    this.i = true;
                    if (uq50.r(ycdVar, qx5Var, this) == vo6Var3) {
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
                    ycd ycdVar2 = (ycd) this.j;
                    qx5 qx5Var2 = new qx5(continuation, (w56) obj4, b6);
                    this.i = true;
                    if (uq50.r(ycdVar2, qx5Var2, this) == vo6Var4) {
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
                    ycd ycdVar3 = (ycd) this.j;
                    qx5 qx5Var3 = new qx5(continuation, (wuk) obj4, b4);
                    this.i = true;
                    if (uq50.r(ycdVar3, qx5Var3, this) == vo6Var5) {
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
                ko40 ko40Var = (ko40) obj4;
                acr acrVar = (acr) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ((MenuItem) ko40Var.c).setOnActionExpandListener(new o56(acrVar));
                    in3 in3Var = new in3(ko40Var, b5);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, in3Var, this) == vo6Var6) {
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
                    ycd ycdVar4 = (ycd) this.j;
                    qx5 qx5Var4 = new qx5(continuation, (ContactSettingsFragment) obj4, b2);
                    this.i = true;
                    if (uq50.r(ycdVar4, qx5Var4, this) == vo6Var7) {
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
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    nfd nfdVar = (nfd) this.j;
                    qx5 qx5Var5 = new qx5(continuation, (ContentListFragment) obj4, b3);
                    this.i = true;
                    if (uq50.r(nfdVar, qx5Var5, this) == vo6Var8) {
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
                re6 re6Var = (re6) obj4;
                MapIdentifier mapIdentifier = (MapIdentifier) this.j;
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    Long mapLocalId = mapIdentifier.getMapLocalId();
                    if (mapLocalId != null) {
                        long jLongValue = mapLocalId.longValue();
                        tuc tucVar = re6Var.C;
                        this.i = true;
                        Object objK1 = ln1.K0((io6) tucVar.c, new b22((Object) tucVar, jLongValue, (Serializable) ((jp8) tucVar.b).a().getLayerUid(), (Continuation) null, (byte) 8), this);
                        if (objK1 != obj6) {
                            objK1 = Unit.a;
                        }
                        if (objK1 == obj6) {
                            return obj6;
                        }
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                hpr hprVar = re6Var.W;
                n640 n640Var = re6Var.j;
                Long mapLocalId2 = mapIdentifier.getMapLocalId();
                Long mapRemoteId = mapIdentifier.getMapRemoteId();
                qd0 qd0Var = qd0.SavedTab;
                n640Var.getClass();
                qd0Var.getClass();
                hprVar.g(new x5o(mapLocalId2, mapRemoteId, qd0Var));
                return Unit.a;
            case 9:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    w8b w8bVar = new w8b(((pbc) this.j).c, (byte) 1);
                    fe6 fe6Var = new fe6((re6) obj4, b9);
                    this.i = true;
                    if (w8bVar.collect(fe6Var, this) == vo6Var9) {
                        return vo6Var9;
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
                re6 re6Var2 = (re6) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    x46 x46Var = re6Var2.A1;
                    List list = re6Var2.I6().b;
                    this.i = true;
                    objK0 = ln1.K0((io6) x46Var.e, new zc6(x46Var, (ArrayList) obj4, list, null), this);
                    if (objK0 == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                List list2 = (List) objK0;
                e6x e6xVar2 = re6Var2.T;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, lg6.a((lg6) value, null, list2, true, false, false, false, null, null, false, 4089)));
                return Unit.a;
            case 11:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    wsq wsqVar = (wsq) this.j;
                    in6 in6Var = new in6((lly) obj4, b10);
                    this.i = true;
                    if (sdy.e(wsqVar, null, in6Var, this, 7) == vo6Var11) {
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
            case 12:
                ao6 ao6Var = (ao6) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    yza yzaVar = ao6Var.a;
                    g60 g60Var = new g60(ao6Var, (String) obj4, continuation, b3);
                    this.i = true;
                    Object objB = yzaVar.b(g60Var, this);
                    if (objB == vo6Var12) {
                        return vo6Var12;
                    }
                    obj2 = objB;
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(obj2);
                if (thB == null) {
                    return new gct((Unit) obj2);
                }
                tfj.k(ao6Var.d, "CorosDataRepositoryImpl", "an attempt to auth with Coros failed", thB, null, null, 24);
                return new gct(new fct(thB));
            case 13:
                ao6 ao6Var2 = (ao6) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    yza yzaVar2 = ao6Var2.a;
                    g60 g60Var2 = new g60(ao6Var2, (List) obj4, continuation, b7);
                    tr1 tr1Var = new tr1(i, continuation, (byte) 17);
                    this.i = true;
                    Object objA = yzaVar2.a(g60Var2, tr1Var, this);
                    if (objA == vo6Var13) {
                        return vo6Var13;
                    }
                    obj3 = objA;
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj3 = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(obj3);
                if (thB2 == null) {
                    return (gj4) obj3;
                }
                tfj.h(ao6Var2.d, "CorosDataRepositoryImpl", "Error updating Coros user", thB2, null, null, 24);
                return ((thB2 instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB2).b == 403) ? hj4.a : ij4.a;
            case 14:
                ctf ctfVar = (ctf) obj4;
                fs6 fs6Var = (fs6) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    dl dlVar = fs6Var.d;
                    this.i = true;
                    objK = dlVar.k(ctfVar, this);
                    if (objK == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK = obj;
                }
                frf frfVar = (frf) objK;
                if (frfVar == null) {
                    return Unit.a;
                }
                ZoneId zoneId = frfVar.b;
                zoneId.getClass();
                LocalDateTime localDateTimeWithNano = LocalDateTime.now(zoneId).plusHours(1L).withMinute(0).withSecond(0).withNano(0);
                localDateTimeWithNano.getClass();
                e6x e6xVar3 = fs6Var.f;
                msf msfVar = new msf(ctfVar);
                yhz yhzVar = frfVar.a;
                ZoneId zoneId2 = frfVar.b;
                LocalDate localDate = localDateTimeWithNano.toLocalDate();
                localDate.getClass();
                LocalTime localTime = localDateTimeWithNano.toLocalTime();
                localTime.getClass();
                e6xVar3.m(null, new hs6(msfVar, yhzVar, zoneId2, "", localDate, localTime, "", false));
                xme xmeVar = fs6Var.e;
                if (ctfVar instanceof btf) {
                    ae0Var = ae0.TrailDetails;
                } else {
                    if (!(ctfVar instanceof atf)) {
                        k530.a();
                        return null;
                    }
                    ae0Var = ae0.CustomRouteDetails;
                }
                xmeVar.A(new vqf(ae0Var, xme.i(ctfVar), xme.E(ctfVar)));
                return Unit.a;
            case 15:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    this.i = true;
                    Object objJ = ((ux6) this.j).g.j((String) obj4, this);
                    return objJ == vo6Var15 ? vo6Var15 : objJ;
                }
                if (z16) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                ov9 ov9Var = (ov9) obj4;
                y27 y27Var = (y27) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    j920 j920VarB = y27Var.b();
                    tfj.i(((ofy) ov9Var.h).a(), "SubscriptionManagementRepositoryImpl", "Subscription data: " + j920VarB, null, 12);
                    if (j920VarB instanceof z820) {
                        z820 z820Var = (z820) j920VarB;
                        if (z820Var.a.h == smx.Android) {
                            this.j = null;
                            this.i = true;
                            objU0 = ov9Var.u0(z820Var, this);
                            if (objU0 == vo6Var16) {
                                return vo6Var16;
                            }
                        }
                    }
                    return j920VarB;
                }
                if (!z17) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objU0 = obj;
                return (j920) objU0;
            case 17:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    this.i = true;
                    if (((m920) ((ov9) this.j).e).a((j920) obj4, this) == vo6Var17) {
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
            case 18:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    this.i = true;
                    if (((m920) ((ov9) this.j).e).a((e920) obj4, this) == vo6Var18) {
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
            case 19:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    e1s e1sVar = ((f47) this.j).c.e;
                    l37 l37Var = new l37((Context) obj4, b9);
                    this.i = true;
                    if (e1sVar.b.collect(l37Var, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 20:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    pv5 pv5Var = ((f47) this.j).h;
                    this.i = true;
                    pv5Var.getClass();
                    if (Unit.a == vo6Var20) {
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
            case 21:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) this.j;
                    ykg ykgVar = customRouteDetailsActivity.e;
                    if (ykgVar == null) {
                        Intrinsics.l("showNavigatorUseCase");
                        throw null;
                    }
                    n97 n97Var = (n97) obj4;
                    long j = n97Var.a.b;
                    d50 d50Var = n97Var.b;
                    sgm sgmVar = sgm.CUSTOM_ROUTE;
                    b77 b77Var = new b77(customRouteDetailsActivity, (byte) 5);
                    this.i = true;
                    if (ykgVar.L(customRouteDetailsActivity, j, d50Var, b77Var, sgmVar, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ka7 ka7Var = (ka7) obj4;
                    e6x e6xVar4 = ka7Var.J;
                    vu vuVar = ka7Var.A;
                    this.j = e6xVar4;
                    this.i = true;
                    objD = vu.d(vuVar, 5000L, this);
                    if (objD == vo6Var22) {
                        return vo6Var22;
                    }
                    e6xVar = e6xVar4;
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar = (e6x) this.j;
                    hzg.W(obj);
                    objD = obj;
                }
                e6xVar.l(objD);
                return Unit.a;
            case 23:
                CustomRouteEditorActivity customRouteEditorActivity = (CustomRouteEditorActivity) obj4;
                to6 to6Var = (to6) this.j;
                Object obj7 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    ln1.f0(to6Var, null, null, new od7(b9, customRouteEditorActivity, continuation), 3);
                    int i2 = CustomRouteEditorActivity.z;
                    yq7 yq7VarV = customRouteEditorActivity.v();
                    MapPageContext mapPageContext = customRouteEditorActivity.v().u2 instanceof gb7 ? MapPageContext.EditCustomMap : MapPageContext.CreateCustomMap;
                    e6x e6xVar5 = customRouteEditorActivity.u().g.c;
                    g1s g1sVar = (g1s) customRouteEditorActivity.v().i.e;
                    k0 k0Var = new k0(customRouteEditorActivity.u().h.e, (byte) 25);
                    this.j = null;
                    this.i = true;
                    Object objA0 = al6.a0(new fu(g1sVar, yq7VarV, k0Var, e6xVar5, mapPageContext, null, (byte) 2), this);
                    if (objA0 != obj7) {
                        objA0 = Unit.a;
                    }
                    if (objA0 == obj7) {
                        return obj7;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    nw3 nw3Var = (nw3) this.j;
                    rd7 rd7Var = new rd7(b10, (CustomRouteEditorActivity) obj4, continuation);
                    this.i = true;
                    if (uq50.r(nw3Var, rd7Var, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    CustomRouteEditorActivity customRouteEditorActivity2 = (CustomRouteEditorActivity) this.j;
                    int i3 = CustomRouteEditorActivity.z;
                    yq7 yq7VarV2 = customRouteEditorActivity2.v();
                    this.i = true;
                    if (yq7VarV2.m.a((bmo) obj4, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                CustomRouteEditorActivity customRouteEditorActivity3 = (CustomRouteEditorActivity) this.j;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    ymg ymgVar = customRouteEditorActivity3.m;
                    if (ymgVar == null) {
                        Intrinsics.l("setNavigatorRouteToFollow");
                        throw null;
                    }
                    long j2 = ((cm7) obj4).a;
                    this.i = true;
                    objP = ((r7s) ((s7s) ymgVar.c)).p(j2, sgm.CUSTOM_ROUTE, 0L, false, this);
                    if (objP == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objP = obj;
                }
                if (!((Boolean) objP).booleanValue()) {
                    Toast.makeText(customRouteEditorActivity3, R.string.recorder_load_map_failure_text, 0).show();
                }
                customRouteEditorActivity3.finish();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    ycd ycdVarB = ((fbi) this.j).b();
                    w8 w8Var = new w8((lf7) obj4, b5);
                    this.i = true;
                    if (ycdVarB.collect(w8Var, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dl dlVar2 = (dl) obj4;
                ulq ulqVar = (ulq) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    ((e6x) dlVar2.e).m(null, doq.a);
                    if (ulqVar == null) {
                        return Unit.a;
                    }
                    wpq wpqVar = (wpq) dlVar2.c;
                    long j3 = ulqVar.a;
                    this.j = null;
                    this.i = true;
                    objF = ((hmq) wpqVar).f(j3, this);
                    if (objF == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objF = obj;
                }
                tlq tlqVar = (tlq) objF;
                if (tlqVar != null) {
                    if (tlqVar instanceof slq) {
                        e6x e6xVar6 = (e6x) dlVar2.e;
                        ilq ilqVar = ((slq) tlqVar).a;
                        jnq jnqVar = new jnq(ilqVar.b, ilqVar.e);
                        inq inqVar = new inq(ilqVar.a, ilqVar.d, ilqVar.c, false);
                        mnq mnqVar = new mnq(ilqVar.a, ilqVar.j);
                        List list3 = ilqVar.m;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(mri.Z((wzs) it.next()));
                        }
                        e6xVar6.m(null, new eoq(isg.c0(w52.v(new qnq[]{jnqVar, inqVar, mnqVar, new nnq(arrayList)}))));
                    } else if (tlqVar instanceof rlq) {
                        ((e6x) dlVar2.e).m(null, coq.a);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    if (((ll7) ((w5x) this.j).getValue()).f == f7w.Collapsed) {
                        this.i = true;
                        if (((zyu) obj4).h(0, this) == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l26(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l26(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
