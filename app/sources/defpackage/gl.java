package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsFragment;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gl extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(t23 t23Var, Continuation continuation, c cVar, nv5 nv5Var, hvb hvbVar) {
        super(2, continuation);
        this.h = (byte) 20;
        this.j = t23Var;
        this.k = cVar;
        this.l = nv5Var;
        this.m = hvbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 0);
            case 1:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 1);
            case 2:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 2);
            case 3:
                gl glVar = new gl((Function1) obj4, (t61) obj3, (f3i) obj2, continuation);
                glVar.j = obj;
                return glVar;
            case 4:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 4);
            case 5:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 5);
            case 6:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 6);
            case 7:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 7);
            case 8:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 8);
            case 9:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 9);
            case 10:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 10);
            case 11:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 11);
            case 12:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 12);
            case 13:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, (CollaboratorsDrawerFragment) obj2, HttpConstants.CR);
            case 14:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 14);
            case 15:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 15);
            case 16:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 16);
            case 17:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 17);
            case 18:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 18);
            case 19:
                return new gl((ycd) obj3, continuation, (nv5) this.j, (hvb) obj4, (c) obj2);
            case 20:
                return new gl((t23) this.j, continuation, (c) obj4, (nv5) obj3, (hvb) obj2);
            case 21:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 21);
            case 22:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 22);
            case 23:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 23);
            case 24:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new gl((un8) this.j, (k7i) obj4, (ycd) obj3, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 28);
            default:
                return new gl(this.j, obj4, obj3, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((gl) create((e81) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        byte b = this.h;
        byte b2 = 16;
        byte b3 = 15;
        byte b4 = 2;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        byte b5 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e0 e0Var = new e0((ycd) obj3, continuation, obj2, (byte) 7);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, e0Var, this) == vo6Var) {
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
                    e0 e0Var2 = new e0((nfd) obj3, continuation, (AllTrailsSettingsFragment) obj2, b2);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, e0Var2, this) == vo6Var2) {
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
                    e0 e0Var3 = new e0((ycd) obj3, continuation, obj2, (byte) 18);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, e0Var3, this) == vo6Var3) {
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
                    a01 a01Var = new a01(this.j, obj4, obj3, obj2, (Continuation) null, (byte) 1);
                    this.i = true;
                    if (al6.a0(a01Var, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 4:
                hb1 hb1Var = (hb1) obj4;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    if (!Intrinsics.f(this.j, ((nqw) hb1Var.e).getValue())) {
                        Object obj5 = this.j;
                        qzw qzwVar = ub1.a;
                        te1 te1Var = (te1) ((uhl) obj3).getValue();
                        this.i = true;
                        if (hb1.b((hb1) obj4, obj5, te1Var, null, this, 12) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                    return Unit.a;
                }
                if (!z5) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                qzw qzwVar2 = ub1.a;
                Function1 function1 = (Function1) ((uhl) obj2).getValue();
                if (function1 != null) {
                    function1.invoke(hb1Var.e());
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    yu1 yu1Var = new yu1((ycd) obj3, continuation, obj2, (byte) 0);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, yu1Var, this) == vo6Var6) {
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
                    if (((Boolean) ((uhl) obj2).getValue()).booleanValue()) {
                        cfz cfzVar = (cfz) this.j;
                        n3l n3lVar = ((yy1) obj4).h;
                        if (n3lVar != null) {
                            l4n.A(cfzVar, ubd.a(cfzVar.c(), (float) n3lVar.a, 5));
                        } else {
                            l4n.A(cfzVar, ubd.a(cfzVar.c(), 1000.0f, 5));
                        }
                        this.i = true;
                        if (((yuu) obj3).a(true, this) == vo6Var7) {
                            return vo6Var7;
                        }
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
                    ycd ycdVar = ((yy1) this.j).c.c;
                    pm pmVar = new pm((ofy) obj4, (yuu) obj3, (g6d) obj2, b5);
                    this.i = true;
                    if (ycdVar.collect(pmVar, this) == vo6Var8) {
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
                    nfd nfdVar = new nfd(((yy1) this.j).c.a, ((g6d) obj4).d, pw1.b);
                    qs qsVar = new qs(obj3, obj2, continuation, (byte) 3);
                    this.i = true;
                    if (uq50.r(nfdVar, qsVar, this) == vo6Var9) {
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
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    vhl vhlVar = (vhl) this.j;
                    pm pmVar2 = new pm((String) obj4, (MapboxMap) obj3, (w82) obj2, b4);
                    this.i = true;
                    if (((e6x) vhlVar).collect(pmVar2, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    yu1 yu1Var2 = new yu1((ycd) obj3, continuation, obj2, (byte) 29);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, yu1Var2, this) == vo6Var11) {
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
                    this.i = true;
                    if (((xi50) this.j).z((qlg) obj4, (lvw) obj3, (Context) obj2, this) == vo6Var12) {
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
                    le3 le3Var = new le3((ycd) obj3, continuation, obj2, (byte) 11);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var, this) == vo6Var13) {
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
                    le3 le3Var2 = new le3((ycd) obj3, continuation, (CollaboratorsDrawerFragment) obj2, HttpConstants.CR);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var2, this) == vo6Var14) {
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
                    le3 le3Var3 = new le3((ycd) obj3, continuation, (CommunityActivity) obj2, b3);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var3, this) == vo6Var15) {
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
                    le3 le3Var4 = new le3((ycd) obj3, continuation, (CommunityFeedPagesFragment) obj2, b2);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var4, this) == vo6Var16) {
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
                    le3 le3Var5 = new le3((ycd) obj3, continuation, obj2, (byte) 17);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var5, this) == vo6Var17) {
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
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    Rect rect = (Rect) obj3;
                    qug qugVar = new qug(rect.left, rect.top, rect.right, rect.bottom);
                    this.i = true;
                    objA = ((yj5) this.j).a((ScrollCaptureSession) obj4, qugVar, this);
                    if (objA == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                ((Consumer) obj2).accept(o41.a0((qug) objA));
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    le3 le3Var6 = new le3((ycd) obj3, continuation, obj2, (byte) 22);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var6, this) == vo6Var19) {
                        return vo6Var19;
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
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    iv5 iv5Var = new iv5((Continuation) null, (nv5) this.j, (hvb) obj4, (c) obj2);
                    this.i = true;
                    if (uq50.r((ycd) obj3, iv5Var, this) == vo6Var20) {
                        return vo6Var20;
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
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    t23 t23Var = (t23) this.j;
                    iv5 iv5Var2 = new iv5((Continuation) null, (c) obj4, (nv5) obj3, (hvb) obj2);
                    this.i = true;
                    if (uq50.r(t23Var, iv5Var2, this) == vo6Var21) {
                        return vo6Var21;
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
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    le3 le3Var7 = new le3((ycd) obj3, continuation, obj2, (byte) 23);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var7, this) == vo6Var22) {
                        return vo6Var22;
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
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    le3 le3Var8 = new le3((ycd) obj3, continuation, obj2, (byte) 24);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var8, this) == vo6Var23) {
                        return vo6Var23;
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
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    le3 le3Var9 = new le3((ycd) obj3, continuation, obj2, (byte) 25);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var9, this) == vo6Var24) {
                        return vo6Var24;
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
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    le3 le3Var10 = new le3((ycd) obj3, continuation, obj2, (byte) 26);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var10, this) == vo6Var25) {
                        return vo6Var25;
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
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    le3 le3Var11 = new le3((ycd) obj3, continuation, obj2, (byte) 27);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var11, this) == vo6Var26) {
                        return vo6Var26;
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
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    le3 le3Var12 = new le3((ycd) obj3, continuation, obj2, (byte) 28);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) this.j).c, (k7i) obj4, le3Var12, this) == vo6Var27) {
                        return vo6Var27;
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
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    String str = (String) obj3;
                    String str2 = (String) obj2;
                    Class<nz5> cls = nz5.class;
                    oy5 oy5Var = new oy5(0, (nz5) this.j, cls, "onCorosAuthSuccess", "onCorosAuthSuccess()V", 0, (byte) 5);
                    oy5 oy5Var2 = new oy5(0, (nz5) this.j, cls, "onCorosAuthError", "onCorosAuthError()V", 0, (byte) 6);
                    this.i = true;
                    if (((nz5) this.j).l.G((String) obj4, str, str2, oy5Var, oy5Var2, this) == vo6Var28) {
                        return vo6Var28;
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
                nz5 nz5Var = (nz5) this.j;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    nz5Var.I6(iy5.Garmin);
                    String str3 = (String) obj3;
                    nz5 nz5Var2 = (nz5) this.j;
                    oy5 oy5Var3 = new oy5(0, nz5Var2, nz5.class, "onGarminAuthSuccess", "onGarminAuthSuccess()V", 0, (byte) 7);
                    nb4 nb4Var = new nb4(nz5Var2, (oz5) obj2, b3);
                    this.i = true;
                    if (nz5Var.r.a((String) obj4, str3, oy5Var3, nb4Var, this) == vo6Var29) {
                        return vo6Var29;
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
                nz5 nz5Var3 = (nz5) this.j;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    nz5Var3.I6(iy5.Garmin);
                    String str4 = (String) obj3;
                    nz5 nz5Var4 = (nz5) this.j;
                    oy5 oy5Var4 = new oy5(0, nz5Var4, nz5.class, "onGarminAuthSuccess", "onGarminAuthSuccess()V", 0, (byte) 8);
                    bp5 bp5Var = new bp5(nz5Var4, (oz5) obj2, b4);
                    this.i = true;
                    if (nz5Var3.d.F((hfn) obj4, str4, oy5Var4, bp5Var, this) == vo6Var30) {
                        return vo6Var30;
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
    public /* synthetic */ gl(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(ycd ycdVar, Continuation continuation, nv5 nv5Var, hvb hvbVar, c cVar) {
        super(2, continuation);
        this.h = (byte) 19;
        this.l = ycdVar;
        this.j = nv5Var;
        this.k = hvbVar;
        this.m = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(Function1 function1, t61 t61Var, f3i f3iVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.k = function1;
        this.l = t61Var;
        this.m = f3iVar;
    }
}
