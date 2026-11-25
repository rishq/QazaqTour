package defpackage;

import androidx.appcompat.widget.SearchView;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qs00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs00(ycd ycdVar, Continuation continuation, Object obj, byte b) {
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
                return new qs00(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new qs00((mxt) obj2, continuation, (byte) 1);
            case 2:
                qs00 qs00Var = new qs00((x46) obj2, continuation, (byte) 2);
                qs00Var.j = obj;
                return qs00Var;
            case 3:
                return new qs00((dl) obj2, continuation, (byte) 3);
            case 4:
                qs00 qs00Var2 = new qs00((zv00) obj2, continuation, (byte) 4);
                qs00Var2.j = obj;
                return qs00Var2;
            case 5:
                return new qs00(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new qs00(this.j, obj2, continuation, (byte) 6);
            case 7:
                qs00 qs00Var3 = new qs00((r110) obj2, continuation, (byte) 7);
                qs00Var3.j = obj;
                return qs00Var3;
            case 8:
                qs00 qs00Var4 = new qs00((w7s) obj2, continuation, (byte) 8);
                qs00Var4.j = obj;
                return qs00Var4;
            case 9:
                return new qs00(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 10);
            case 11:
                qs00 qs00Var5 = new qs00((add) obj2, continuation, (byte) 11);
                qs00Var5.j = obj;
                return qs00Var5;
            case 12:
                return new qs00(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new qs00((kp10) this.j, (ws10) obj2, continuation, HttpConstants.CR);
            case 14:
                return new qs00(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new qs00(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 16);
            case 17:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 17);
            case 18:
                return new qs00(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new qs00(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new qs00(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new qs00(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new qs00(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new qs00(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new qs00((ycd) this.j, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new qs00(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qs00 qs00Var6 = new qs00((SearchView) obj2, continuation, (byte) 28);
                qs00Var6.j = obj;
                return qs00Var6;
            default:
                return new qs00(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qs00) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qs00) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qs00) create((i03) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((qs00) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((qs00) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((qs00) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qs00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        me0 me0VarX;
        Object objB;
        e6x e6xVar;
        Object objB2;
        e6x e6xVar2;
        byte b = this.h;
        byte b2 = 4;
        byte b3 = 8;
        byte b4 = 6;
        byte b5 = 7;
        byte b6 = 11;
        byte b7 = 3;
        byte b8 = 5;
        byte b9 = 22;
        byte b10 = 0;
        Object obj2 = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                String str = (String) obj2;
                rs00 rs00Var = (rs00) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    qt4 qt4Var = rs00Var.b;
                    this.i = true;
                    objA = qt4Var.a(str, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                nt4 nt4Var = (nt4) objA;
                wcj wcjVar = rs00Var.d;
                wcjVar.getClass();
                str.getClass();
                nt4Var.getClass();
                if ((nt4Var instanceof kt4) && (me0VarX = nat.X(((kt4) nt4Var).a.c)) != null) {
                    wcjVar.a.b(new su4((String) null, "0", me0VarX, (Boolean) null, 25));
                }
                rs00Var.a(new lii(str), nt4Var, true);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    mxt mxtVar = (mxt) obj2;
                    e6x e6xVar3 = (e6x) mxtVar.b;
                    kt00 kt00Var = (kt00) mxtVar.d;
                    this.j = e6xVar3;
                    this.i = true;
                    objB = kt00Var.b(this);
                    if (objB == vo6Var2) {
                        return vo6Var2;
                    }
                    e6xVar = e6xVar3;
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar = (e6x) this.j;
                    hzg.W(obj);
                    objB = obj;
                }
                Boolean boolValueOf = Boolean.valueOf(!((Boolean) objB).booleanValue());
                e6xVar.getClass();
                e6xVar.m(null, boolValueOf);
                return Unit.a;
            case 2:
                x46 x46Var = (x46) obj2;
                add addVar = (add) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    nrv nrvVar = new nrv(((p320) ((o220) x46Var.c)).d(((s9) x46Var.d).a.k.p()), x46Var, (byte) 17);
                    this.j = null;
                    this.i = true;
                    if (uq50.B(addVar, nrvVar, this) == vo6Var3) {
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
                    dl dlVar = (dl) obj2;
                    e6x e6xVar4 = (e6x) dlVar.f;
                    x66 x66Var = (x66) dlVar.c;
                    this.j = e6xVar4;
                    this.i = true;
                    objB2 = x66Var.a.b(ggc.TripAssistantMapView, this);
                    if (objB2 == vo6Var4) {
                        return vo6Var4;
                    }
                    e6xVar2 = e6xVar4;
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar2 = (e6x) this.j;
                    hzg.W(obj);
                    objB2 = obj;
                }
                e6xVar2.l(objB2);
                return Unit.a;
            case 4:
                zv00 zv00Var = (zv00) obj2;
                add addVar2 = (add) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    nrv nrvVar2 = new nrv(((p320) zv00Var.a).d(zv00Var.b.a.k.p()), zv00Var, (byte) 18);
                    this.j = null;
                    this.i = true;
                    if (uq50.B(addVar2, nrvVar2, this) == vo6Var5) {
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
                    cgu cguVarN0 = ut3.N0(new vu00((uwl) this.j, (byte) 2));
                    ly9 ly9Var = new ly9((Function0) obj2, (byte) 5);
                    this.i = true;
                    if (cguVarN0.collect(ly9Var, this) == vo6Var6) {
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
                    exx exxVar = (exx) this.j;
                    hb1 hb1Var = exxVar.a;
                    Float f = new Float(-exxVar.b.g());
                    this.i = true;
                    if (hb1.b(hb1Var, f, null, null, this, 14) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function0) obj2).invoke();
                return Unit.a;
            case 7:
                i03 i03Var = (i03) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    if (i03Var != null) {
                        long jA = i03Var.a();
                        this.j = i03Var;
                        this.i = true;
                        if (cn1.I(jA, this) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                    return Unit.a;
                }
                if (!z8) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((r110) obj2).a(i03Var);
                return Unit.a;
            case 8:
                add addVar3 = (add) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar3.emit((w7s) obj2, this) == vo6Var9) {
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
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    r110 r110Var = (r110) this.j;
                    this.i = true;
                    t110 t110Var = new t110();
                    t110Var.d = 0.0d;
                    Object objR = uq50.r(ued.a(ut3.f0(j740.v(new vpn(new ced(oo3.r(((pcz) r110Var.a).H), new qs00((w7s) obj2, continuation, b3)), b9)), j740.v(ued.c(j740.v(new nfd(((zif) r110Var.e).a(lfe.b), r110Var.o, new x00(b7, continuation, (byte) 15))), new o110(b10, r110Var, continuation))), r110Var.q, r110Var.r, new a85(b8, continuation, b7)), new s1z(r110Var, t110Var, continuation, b5)), new h7x((Object) r110Var, continuation, (byte) 28), this);
                    if (objR != obj3) {
                        objR = Unit.a;
                    }
                    if (objR == obj3) {
                        return obj3;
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
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    oh4 oh4Var = (oh4) this.j;
                    sw7 sw7Var = new sw7((byte) 2, continuation, (Function1) obj2);
                    this.i = true;
                    if (uq50.r(oh4Var, sw7Var, this) == vo6Var10) {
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
            case 11:
                Object obj4 = this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (((add) obj2).emit(obj4, this) == vo6Var11) {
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
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    this.i = true;
                    if (al6.U((rkj) this.j, (elj) obj2, 0, false, 0.0f, null, 0.0f, null, this, 1852) == vo6Var12) {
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
            case 13:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    dg10 dg10Var = ((kp10) this.j).m;
                    ((ws10) obj2).p();
                    this.i = true;
                    if (dg10Var.b(false, this) == vo6Var13) {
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
            case 14:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    UserContentListActivity userContentListActivity = (UserContentListActivity) this.j;
                    har harVar = userContentListActivity.x;
                    if (harVar == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    this.i = true;
                    if (harVar.a(userContentListActivity, (Long) obj2, this) == vo6Var14) {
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
            case 15:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    UserContentListActivity userContentListActivity2 = (UserContentListActivity) this.j;
                    kzi kziVar = (kzi) obj2;
                    gc10 gc10Var = new gc10(kziVar, b2);
                    this.i = true;
                    int i = UserContentListActivity.Q;
                    if (userContentListActivity2.L(kziVar, gc10Var, this) == vo6Var15) {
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
            case 16:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    ged gedVar = (ged) this.j;
                    tu10 tu10Var = new tu10((byte) 2, (UserDetailsFragment) obj2, continuation);
                    this.i = true;
                    if (uq50.r(gedVar, tu10Var, this) == vo6Var16) {
                        return vo6Var16;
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
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    w8b w8bVar = (w8b) this.j;
                    tu10 tu10Var2 = new tu10(b2, (UserDetailsFragment) obj2, continuation);
                    this.i = true;
                    if (uq50.r(w8bVar, tu10Var2, this) == vo6Var17) {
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
                    if (((b020) this.j).i.b((nhi) obj2, this) == vo6Var18) {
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
                    sm3 sm3Var = ((b020) this.j).t;
                    jz10 jz10Var = new jz10((String) obj2);
                    this.i = true;
                    if (sm3Var.send(jz10Var, this) == vo6Var19) {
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
                b020 b020Var = (b020) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    g830 g830Var = b020Var.m;
                    afe afeVar = afe.b;
                    h6i h6iVar = new h6i(b020Var, (tfg) obj2, continuation, b4);
                    hp2 hp2Var = new hp2(b020Var, continuation, b9);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.i(g830Var, afeVar, h6iVar, hp2Var, this) == vo6Var20) {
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
                    ycd ycdVarV = j740.v(new vz2((ycd[]) CollectionsKt.M0((ArrayList) this.j).toArray(new ycd[0]), HttpConstants.CR));
                    rd10 rd10Var = new rd10((b020) obj2, b7);
                    this.i = true;
                    if (ycdVarV.collect(rd10Var, this) == vo6Var21) {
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
                List list = (List) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((b220) it.next()).d.j);
                    }
                    ycd ycdVarV2 = j740.v(new yw10((ycd[]) CollectionsKt.M0(arrayList).toArray(new ycd[0]), list, b8));
                    gx1 gx1Var = new gx1(((b020) obj2).i, b3);
                    this.i = true;
                    if (ycdVarV2.collect(gx1Var, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (z24) {
                    if (z24) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                qgn<SyncStatusResponse> qgnVarSyncLists = ((p320) this.j).e.syncLists(((nvy) obj2).getValue());
                this.i = true;
                Object objO = p45.o(qgnVarSyncLists, k6l.FIRST, this);
                return objO == vo6Var23 ? vo6Var23 : objO;
            case 24:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    qh10 qh10Var = new qh10(continuation, (UserProfilePhotoFragment) obj2, b4);
                    this.i = true;
                    if (uq50.r(ycdVar, qh10Var, this) == vo6Var24) {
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
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    e1s e1sVar = (e1s) this.j;
                    qh10 qh10Var2 = new qh10(continuation, (b8q) obj2, b5);
                    this.i = true;
                    if (uq50.r(e1sVar, qh10Var2, this) == vo6Var25) {
                        return vo6Var25;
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
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    qh10 qh10Var3 = new qh10(continuation, obj2, (byte) 9);
                    this.i = true;
                    if (uq50.r(ycdVar2, qh10Var3, this) == vo6Var26) {
                        return vo6Var26;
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
                cf20 cf20Var = (cf20) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    bf20 bf20Var = (bf20) obj2;
                    bf20Var.getClass();
                    y.a("VerifiedSegmentPolylineMapElementController", "buildRouteFeatures " + bf20Var.getMap().getName());
                    List<bf20.c> verifierSegments = bf20Var.getVerifierSegments();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = verifierSegments.iterator();
                    while (it2.hasNext()) {
                        oz4.w(arrayList2, ((bf20.c) it2.next()).getSubSegments());
                    }
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        List<bf20.b> points = ((bf20.d) it3.next()).getPoints();
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, points));
                        for (bf20.b bVar : points) {
                            arrayList4.add(Point.fromLngLat(bVar.getLongitude(), bVar.getLatitude()));
                        }
                        LineString lineStringFromLngLats = LineString.fromLngLats(arrayList4);
                        lineStringFromLngLats.getClass();
                        arrayList3.add(s7j.P(lineStringFromLngLats));
                    }
                    io6 io6Var = cf20Var.g;
                    qh10 qh10Var4 = new qh10(cf20Var, arrayList3, continuation, b6);
                    this.i = true;
                    if (ln1.K0(io6Var, qh10Var4, this) == vo6Var27) {
                        return vo6Var27;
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
                SearchView searchView = (SearchView) obj2;
                acr acrVar = (acr) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    searchView.setOnQueryTextListener(new hpk(acrVar, b9));
                    gc10 gc10Var2 = new gc10(searchView, b6);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, gc10Var2, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    m4w m4wVar = ((dl20) this.j).d;
                    this.i = true;
                    if (m4wVar.emit(obj2, this) == vo6Var29) {
                        return vo6Var29;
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
    public /* synthetic */ qs00(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs00(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
