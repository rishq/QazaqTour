package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.settings.contacts.sync.ContactSettingsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s36 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s36(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 0);
            case 1:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 1);
            case 2:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 2);
            case 3:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 3);
            case 4:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 4);
            case 5:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 5);
            case 6:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 6);
            case 7:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 7);
            case 8:
                s36 s36Var = new s36((z3r) this.k, (y3e) obj3, (vf) obj2, continuation, (byte) 8);
                s36Var.j = obj;
                return s36Var;
            case 9:
                s36 s36Var2 = new s36((els) obj3, (yq9) obj2, continuation);
                s36Var2.k = obj;
                return s36Var2;
            case 10:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 10);
            case 11:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 11);
            case 12:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 12);
            case 13:
                return new s36((un8) this.j, (k7i) this.k, (w8b) obj3, continuation, (ExploreFragment) obj2, HttpConstants.CR);
            case 14:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 14);
            case 15:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 15);
            case 16:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 16);
            case 17:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 17);
            case 18:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 18);
            case 19:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 19);
            case 20:
                return new s36(this.j, this.k, obj3, obj2, continuation, (byte) 20);
            case 21:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 21);
            case 22:
                s36 s36Var3 = new s36((m7i) obj2, (k7i) this.k, (ycd) obj3, continuation);
                s36Var3.j = obj;
                return s36Var3;
            case 23:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 23);
            case 24:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                s36 s36Var4 = new s36((List) this.k, (siv) obj3, (skd) obj2, continuation, (byte) 28);
                s36Var4.j = obj;
                return s36Var4;
            default:
                return new s36((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((s36) create((wsq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((s36) create((Function1) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((s36) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((s36) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:225:0x0586  */
    /* JADX WARN: Code duplicated, block: B:291:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:293:0x06da  */
    /* JADX WARN: Code duplicated, block: B:297:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:388:0x06db A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:238:0x05ad -> B:239:0x05af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:240:0x05b2 -> B:241:0x05b5). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        f7w f7wVar;
        Object objC;
        v57 v57Var;
        di7 ci7Var;
        e6x e6xVar;
        Object value;
        ii7 ii7Var;
        ArrayList arrayList;
        bpy bpyVar;
        Function1 function1;
        Object obj2;
        Function1 function2;
        els elsVar;
        cq9 cq9Var;
        Object objReceive;
        acr acrVar;
        byte b = this.h;
        byte b2 = 7;
        byte b3 = 8;
        byte b4 = 24;
        byte b5 = 3;
        byte b6 = 10;
        byte b7 = 4;
        byte b8 = 6;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) ((un8) this.j).c;
                    k7i k7iVar = (k7i) this.k;
                    l26 l26Var = new l26((ycd) obj4, (Continuation) null, obj3, (byte) 2);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, l26Var, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) ((un8) this.j).c;
                    k7i k7iVar2 = (k7i) this.k;
                    l26 l26Var2 = new l26((ycd) obj4, (Continuation) null, (w56) obj3, b5);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar2, l26Var2, this) == vo6Var2) {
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
                    l8i l8iVar3 = (l8i) ((un8) this.j).c;
                    k7i k7iVar3 = (k7i) this.k;
                    l26 l26Var3 = new l26((ycd) obj4, (Continuation) null, obj3, (byte) 4);
                    this.i = true;
                    if (e78.Q(l8iVar3, k7iVar3, l26Var3, this) == vo6Var3) {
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
                    l8i l8iVar4 = (l8i) ((un8) this.j).c;
                    k7i k7iVar4 = (k7i) this.k;
                    l26 l26Var4 = new l26((ycd) obj4, (Continuation) null, (ContactSettingsFragment) obj3, b8);
                    this.i = true;
                    if (e78.Q(l8iVar4, k7iVar4, l26Var4, this) == vo6Var4) {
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
                    l8i l8iVar5 = (l8i) ((un8) this.j).c;
                    k7i k7iVar5 = (k7i) this.k;
                    l26 l26Var5 = new l26((nfd) obj4, (Continuation) null, (ContentListFragment) obj3, b2);
                    this.i = true;
                    if (e78.Q(l8iVar5, k7iVar5, l26Var5, this) == vo6Var5) {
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
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    l8i l8iVar6 = (l8i) ((un8) this.j).c;
                    k7i k7iVar6 = (k7i) this.k;
                    l26 l26Var6 = new l26((nw3) obj4, (Continuation) null, (CustomRouteEditorActivity) obj3, b4);
                    this.i = true;
                    if (e78.Q(l8iVar6, k7iVar6, l26Var6, this) == vo6Var6) {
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
                s6w s6wVar = (s6w) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    if ((((rj7) this.j).c instanceof ij7) && (f7wVar = (f7w) ((uhl) obj4).getValue()) != null) {
                        Function1 function3 = s6wVar.e;
                        if (s6wVar.c.d().c(f7wVar)) {
                            s6wVar.b(new r6w(s6wVar, f7wVar, null, (byte) 1));
                            Unit unit = Unit.a;
                            function3.invoke(null);
                        } else {
                            function3.invoke(f7wVar);
                        }
                    }
                    mc2 mc2Var = new mc2(s6wVar, (rj7) this.j, (uhl) obj4, (hqw) obj3, null, (byte) 3);
                    this.i = true;
                    if (al6.a0(mc2Var, this) == vo6Var7) {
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
                n640 n640Var = (n640) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (z8) {
                    if (z8) {
                        hzg.W(obj);
                        objC = obj;
                    } else {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                hzg.W(obj);
                this.i = true;
                objC = ((ov7) n640Var.c).c((tfg) this.k, (it7) obj4, (jt7) obj3, this);
                if (objC == vo6Var8) {
                    return vo6Var8;
                }
                zue zueVar = (zue) objC;
                zueVar.getClass();
                if (zueVar instanceof yue) {
                    yue yueVar = (yue) zueVar;
                    jt7 jt7Var = yueVar.b;
                    String str = yueVar.a;
                    int i = cu7.a[jt7Var.ordinal()];
                    if (i == 1) {
                        bpyVar = new bpy(R.string.flyovers_preview);
                    } else {
                        if (i != 2) {
                            k530.a();
                            return null;
                        }
                        bpyVar = new bpy(R.string.custom_routes_route_card_photo_tour_title);
                    }
                    ci7Var = new zh7(str, bpyVar, jt7Var, yueVar.c);
                    e6xVar = (e6x) n640Var.e;
                    do {
                        value = e6xVar.getValue();
                        ii7Var = (ii7) value;
                        tfg tfgVar = ii7Var.a;
                        arrayList = new ArrayList(jz4.q(10, tfgVar));
                        for (di7 di7Var : tfgVar.b) {
                            if (di7Var.a() == ci7Var.a()) {
                                di7Var = ci7Var;
                            }
                            arrayList.add(di7Var);
                        }
                        if (arrayList.equals(ii7Var.a)) {
                            arrayList = CollectionsKt.t0(arrayList, ci7Var);
                        }
                    } while (!e6xVar.k(value, new ii7(isg.c0(arrayList))));
                    return Unit.a;
                }
                if (!(zueVar instanceof xue)) {
                    if (zueVar instanceof wue) {
                        wue wueVar = (wue) zueVar;
                        due dueVar = wueVar.a;
                        if (dueVar.equals(bue.a)) {
                            v57Var = s57.a;
                        } else if (dueVar.equals(cue.a)) {
                            v57Var = u57.a;
                        } else {
                            k530.a();
                        }
                        jt7 jt7Var2 = wueVar.b;
                        ci7Var = new ci7(jt7Var2, ga6.g(jt7Var2, v57Var), v57Var);
                    } else {
                        k530.a();
                    }
                    return null;
                }
                jt7 jt7Var3 = ((xue) zueVar).a;
                ci7Var = new ci7(jt7Var3, ga6.g(jt7Var3, t57.a), r57.a);
                e6xVar = (e6x) n640Var.e;
                do {
                    value = e6xVar.getValue();
                    ii7Var = (ii7) value;
                    tfg tfgVar2 = ii7Var.a;
                    arrayList = new ArrayList(jz4.q(10, tfgVar2));
                    while (r4.hasNext()) {
                        if (di7Var.a() == ci7Var.a()) {
                            di7Var = ci7Var;
                        }
                        arrayList.add(di7Var);
                    }
                    if (arrayList.equals(ii7Var.a)) {
                        arrayList = CollectionsKt.t0(arrayList, ci7Var);
                    }
                } while (!e6xVar.k(value, new ii7(isg.c0(arrayList))));
                return Unit.a;
            case 8:
                wsq wsqVar = (wsq) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    zz0 zz0Var = new zz0(this.k, (Object) wsqVar, obj4, obj3, (Continuation) null, (byte) 3);
                    this.j = null;
                    this.i = true;
                    if (al6.a0(zz0Var, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                els elsVar2 = (els) obj4;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    function1 = (Function1) this.k;
                    obj2 = elsVar2.b;
                    if (!(obj2 instanceof bq9) || (obj2 instanceof yp9)) {
                        return Unit.a;
                    }
                    zp9 zp9Var = obj2 instanceof zp9 ? (zp9) obj2 : null;
                    if (zp9Var != null) {
                        function1.invoke(zp9Var);
                    }
                    sm3 sm3Var = ((yq9) obj3).w;
                    if (sm3Var != null) {
                        this.k = function1;
                        this.j = elsVar2;
                        this.i = true;
                        objReceive = sm3Var.receive(this);
                        if (objReceive == vo6Var10) {
                            return vo6Var10;
                        }
                        function2 = function1;
                        elsVar = elsVar2;
                    } else {
                        function2 = function1;
                        elsVar = elsVar2;
                        cq9Var = null;
                    }
                    elsVar.b = cq9Var;
                    function1 = function2;
                    obj2 = elsVar2.b;
                    if (obj2 instanceof bq9) {
                    }
                    return Unit.a;
                }
                if (!z10) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                els elsVar3 = (els) this.j;
                Function1 function4 = (Function1) this.k;
                hzg.W(obj);
                function2 = function4;
                elsVar = elsVar3;
                objReceive = obj;
                cq9Var = (cq9) objReceive;
                elsVar.b = cq9Var;
                function1 = function2;
                obj2 = elsVar2.b;
                if (obj2 instanceof bq9) {
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    m4w m4wVar = ((a6a) this.j).a.f;
                    pm pmVar = new pm(this.k, obj4, obj3, (byte) 5);
                    this.i = true;
                    if (m4w.m(m4wVar, pmVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    m4w m4wVar2 = ((a6a) this.j).a.e;
                    pm pmVar2 = new pm((foj) this.k, (baw) obj4, (Context) obj3, b8);
                    this.i = true;
                    if (m4w.m(m4wVar2, pmVar2, this) == vo6Var12) {
                        return vo6Var12;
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
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    l8i l8iVar7 = (l8i) ((un8) this.j).c;
                    k7i k7iVar7 = (k7i) this.k;
                    v6b v6bVar = new v6b((e1s) obj4, (Continuation) null, (ExploreFragment) obj3, b7);
                    this.i = true;
                    if (e78.Q(l8iVar7, k7iVar7, v6bVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    l8i l8iVar8 = (l8i) ((un8) this.j).c;
                    k7i k7iVar8 = (k7i) this.k;
                    v6b v6bVar2 = new v6b((w8b) obj4, (Continuation) null, (ExploreFragment) obj3, b8);
                    this.i = true;
                    if (e78.Q(l8iVar8, k7iVar8, v6bVar2, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    l8i l8iVar9 = (l8i) ((un8) this.j).c;
                    k7i k7iVar9 = (k7i) this.k;
                    v6b v6bVar3 = new v6b((m4w) obj4, (Continuation) null, (ExploreFragment) obj3, b2);
                    this.i = true;
                    if (e78.Q(l8iVar9, k7iVar9, v6bVar3, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    l8i l8iVar10 = (l8i) ((un8) this.j).c;
                    k7i k7iVar10 = (k7i) this.k;
                    v6b v6bVar4 = new v6b((ycd) obj4, (Continuation) null, (ghb) obj3, b3);
                    this.i = true;
                    if (e78.Q(l8iVar10, k7iVar10, v6bVar4, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    l8i l8iVar11 = (l8i) ((un8) this.j).c;
                    k7i k7iVar11 = (k7i) this.k;
                    v6b v6bVar5 = new v6b((ycd) obj4, (Continuation) null, (c) obj3, b6);
                    this.i = true;
                    if (e78.Q(l8iVar11, k7iVar11, v6bVar5, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    euw euwVar = ((q3c) this.j).L;
                    rie rieVar = (rie) obj3;
                    i010.Companion.getClass();
                    vie vieVar = rieVar.a;
                    double d = vieVar.b;
                    double d2 = vieVar.c;
                    List listJ = iz4.j(Double.valueOf(d2), Double.valueOf(d));
                    vie vieVar2 = rieVar.b;
                    List listJ2 = iz4.j(Double.valueOf(vieVar2.c), Double.valueOf(vieVar2.b));
                    vie vieVar3 = rieVar.d;
                    List listJ3 = iz4.j(Double.valueOf(vieVar3.c), Double.valueOf(vieVar3.b));
                    vie vieVar4 = rieVar.c;
                    n12 n12Var = new n12((String) this.k, (ArrayList) obj4, new m22(0L, a.c(iz4.j(listJ, listJ2, listJ3, iz4.j(Double.valueOf(vieVar4.c), Double.valueOf(vieVar4.b)), iz4.j(Double.valueOf(d2), Double.valueOf(d)))), njk.Zoom0to16, y50.QazaqTour), 0);
                    this.i = true;
                    Object objK0 = ln1.K0((io6) euwVar.f, new b1w(euwVar, n12Var, null), this);
                    if (objK0 != obj5) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj5) {
                        return obj5;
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
                    l8i l8iVar12 = (l8i) ((un8) this.j).c;
                    k7i k7iVar12 = (k7i) this.k;
                    v6b v6bVar6 = new v6b(obj4, continuation, obj3, (byte) 27);
                    this.i = true;
                    if (e78.Q(l8iVar12, k7iVar12, v6bVar6, this) == vo6Var18) {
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
                    l8i l8iVar13 = (l8i) ((un8) this.j).c;
                    k7i k7iVar13 = (k7i) this.k;
                    v6b v6bVar7 = new v6b(obj4, continuation, obj3, (byte) 28);
                    this.i = true;
                    if (e78.Q(l8iVar13, k7iVar13, v6bVar7, this) == vo6Var19) {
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
            case 20:
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    thc thcVar = (thc) this.j;
                    isp ispVar = (isp) this.k;
                    ahh ahhVar = new ahh((bah) obj3, (String) obj4);
                    this.i = true;
                    Object objK1 = ln1.K0(thcVar.d, new z1c((Object) ahhVar, (Object) thcVar, (Object) ispVar, (Continuation) null, (byte) 3), this);
                    if (objK1 != obj6) {
                        objK1 = Unit.a;
                    }
                    if (objK1 == obj6) {
                        return obj6;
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
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    l8i l8iVar14 = (l8i) ((un8) this.j).c;
                    k7i k7iVar14 = (k7i) this.k;
                    lfc lfcVar = new lfc((ycd) obj4, continuation, (FirstPartyReviewsFragment) obj3, b7);
                    this.i = true;
                    if (e78.Q(l8iVar14, k7iVar14, lfcVar, this) == vo6Var20) {
                        return vo6Var20;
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
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    acr acrVar2 = (acr) this.j;
                    k7i k7iVar15 = (k7i) this.k;
                    lfc lfcVar2 = new lfc((ycd) obj4, acrVar2, continuation, b3);
                    this.j = acrVar2;
                    this.i = true;
                    if (e78.P((m7i) obj3, k7iVar15, lfcVar2, this) == vo6Var21) {
                        return vo6Var21;
                    }
                    acrVar = acrVar2;
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    acrVar = (acr) this.j;
                    hzg.W(obj);
                }
                acrVar.close(null);
                return Unit.a;
            case 23:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    l8i l8iVar15 = (l8i) ((un8) this.j).c;
                    k7i k7iVar16 = (k7i) this.k;
                    lfc lfcVar3 = new lfc(obj4, continuation, obj3, (byte) 11);
                    this.i = true;
                    if (e78.Q(l8iVar15, k7iVar16, lfcVar3, this) == vo6Var22) {
                        return vo6Var22;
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
                    l8i l8iVar16 = (l8i) ((un8) this.j).c;
                    k7i k7iVar17 = (k7i) this.k;
                    lfc lfcVar4 = new lfc(obj4, continuation, obj3, (byte) 12);
                    this.i = true;
                    if (e78.Q(l8iVar16, k7iVar17, lfcVar4, this) == vo6Var23) {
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
                    l8i l8iVar17 = (l8i) ((un8) this.j).c;
                    k7i k7iVar18 = (k7i) this.k;
                    lfc lfcVar5 = new lfc(obj4, continuation, obj3, (byte) 17);
                    this.i = true;
                    if (e78.Q(l8iVar17, k7iVar18, lfcVar5, this) == vo6Var24) {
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
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    l8i l8iVar18 = (l8i) ((un8) this.j).c;
                    k7i k7iVar19 = (k7i) this.k;
                    lfc lfcVar6 = new lfc(obj4, continuation, obj3, (byte) 20);
                    this.i = true;
                    if (e78.Q(l8iVar18, k7iVar19, lfcVar6, this) == vo6Var25) {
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
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    l8i l8iVar19 = (l8i) ((un8) this.j).c;
                    k7i k7iVar20 = (k7i) this.k;
                    lfc lfcVar7 = new lfc((ycd) obj4, continuation, (GdprEmailSignupFragment) obj3, b4);
                    this.i = true;
                    if (e78.Q(l8iVar19, k7iVar20, lfcVar7, this) == vo6Var26) {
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
                to6 to6Var = (to6) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (z29) {
                    if (z29) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                List list = (List) this.k;
                siv sivVar = (siv) obj4;
                skd skdVar = (skd) obj3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(ln1.i(to6Var, null, new jue(sivVar, skdVar, ((ulq) it.next()).a, (Continuation) null), 3));
                }
                this.j = null;
                this.i = true;
                Object objB = gn1.B(arrayList2, this);
                return objB == vo6Var27 ? vo6Var27 : objB;
            default:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    l8i l8iVar20 = (l8i) ((un8) this.j).c;
                    k7i k7iVar21 = (k7i) this.k;
                    c2f c2fVar = new c2f((ycd) obj4, continuation, (GuidesLandingPageActivity) obj3, b8);
                    this.i = true;
                    if (e78.Q(l8iVar20, k7iVar21, c2fVar, this) == vo6Var28) {
                        return vo6Var28;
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
    public s36(m7i m7iVar, k7i k7iVar, ycd ycdVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 22;
        this.m = m7iVar;
        this.k = k7iVar;
        this.l = ycdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s36(els elsVar, yq9 yq9Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 9;
        this.l = elsVar;
        this.m = yq9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s36(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s36(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
