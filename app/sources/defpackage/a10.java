package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(View view, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 20;
        this.k = view;
        this.i = z;
        this.j = z2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new a10(obj2, this.j, continuation, (byte) 0);
            case 1:
                a10 a10Var = new a10((CommunityFeedPagesFragment) obj2, continuation, (byte) 1);
                a10Var.j = ((Boolean) obj).booleanValue();
                return a10Var;
            case 2:
                a10 a10Var2 = new a10((ka7) obj2, continuation, (byte) 2);
                a10Var2.j = ((Boolean) obj).booleanValue();
                return a10Var2;
            case 3:
                return new a10(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new a10(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new a10(obj2, this.j, continuation, (byte) 5);
            case 6:
                return new a10(obj2, this.j, continuation, (byte) 6);
            case 7:
                return new a10(obj2, this.j, continuation, (byte) 7);
            case 8:
                return new a10(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new a10(obj2, this.j, continuation, (byte) 9);
            case 10:
                return new a10(obj2, this.j, continuation, (byte) 10);
            case 11:
                return new a10(this.i, (Function1) obj2, this.j, continuation);
            case 12:
                return new a10(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new a10(this.j, (m9r) obj2, continuation, HttpConstants.CR);
            case 14:
                a10 a10Var3 = new a10((fzr) obj2, continuation, (byte) 14);
                a10Var3.j = ((Boolean) obj).booleanValue();
                return a10Var3;
            case 15:
                a10 a10Var4 = new a10((c7w) obj2, continuation, (byte) 15);
                a10Var4.j = ((Boolean) obj).booleanValue();
                return a10Var4;
            case 16:
                return new a10(obj2, this.j, continuation, (byte) 16);
            case 17:
                return new a10(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new a10(obj2, this.j, continuation, (byte) 18);
            case 19:
                return new a10(obj2, this.j, continuation, (byte) 19);
            case 20:
                return new a10((View) obj2, this.i, this.j, continuation);
            default:
                a10 a10Var5 = new a10((UserDetailsFragment) obj2, continuation, (byte) 21);
                a10Var5.j = ((Boolean) obj).booleanValue();
                return a10Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((a10) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((a10) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((a10) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return ((a10) create(bool4, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((a10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                return ((a10) create(bool5, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Function1 function1;
        Window window;
        qpy l530Var;
        byte b = this.h;
        byte b2 = 3;
        Object obj2 = this.k;
        vf1 vf1Var = 0;
        vf1Var = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ss4 ss4Var = QazaqTourSettingsFragment.J1;
                    j10 j10VarI0 = ((QazaqTourSettingsFragment) obj2).i0();
                    boolean z2 = this.j;
                    this.i = true;
                    if (j10VarI0.c.M(z2, this) == vo6Var) {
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
                boolean z3 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    e6x e6xVar = ((CommunityFeedPagesFragment) obj2).x;
                    Boolean boolValueOf = Boolean.valueOf(!z3);
                    this.j = z3;
                    this.i = true;
                    e6xVar.getClass();
                    e6xVar.m(null, boolValueOf);
                    if (Unit.a == vo6Var2) {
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
                ka7 ka7Var = (ka7) obj2;
                boolean z5 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (!z5) {
                        ka7Var.G6();
                    }
                    xs4 xs4Var = ka7Var.d;
                    if (((g1s) xs4Var.c).b.getValue() instanceof n77) {
                        Object value3 = ((g1s) xs4Var.c).b.getValue();
                        value3.getClass();
                        n77 n77VarA = n77.a((n77) value3, z5, 11);
                        e6x e6xVar2 = (e6x) xs4Var.g;
                        do {
                            value = e6xVar2.getValue();
                        } while (!e6xVar2.k(value, n77VarA));
                    }
                    this.j = z5;
                    this.i = true;
                    if (ka7Var.C6(z5, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    if (this.j) {
                        Float f = new Float(0.0f);
                        this.i = true;
                        if (((hb1) obj2).f(f, this) == vo6Var4) {
                            return vo6Var4;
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
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    if (this.j) {
                        zyu zyuVar = (zyu) obj2;
                        int iF = zyuVar.f();
                        this.i = true;
                        Object objA = thj.A(zyuVar, iF - zyuVar.g(), new qzw(7, null), this);
                        Object obj3 = objA;
                        if (objA != vo6Var5) {
                            obj3 = Unit.a;
                        }
                        if (obj3 == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(250L, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean z10 = this.j;
                e6x e6xVar3 = ((hvb) obj2).p;
                do {
                    value2 = e6xVar3.getValue();
                } while (!e6xVar3.k(value2, i7w.a((i7w) value2, null, z10, false, 5)));
                return Unit.a;
            case 6:
                boolean z11 = this.j;
                zhl zhlVar = (zhl) obj2;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    zhlVar.q0(Boolean.valueOf(z11));
                    cgu cguVarN0 = ut3.N0(new ru5(zhlVar, z11, b2));
                    gs gsVar = new gs(2, vf1Var, b2);
                    this.i = true;
                    if (cn3.N(cguVarN0, gsVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                MapShareFragment mapShareFragment = (MapShareFragment) obj2;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(200L, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                int i = MapShareFragment.E;
                mapShareFragment.q0();
                if (mapShareFragment.s0().f.size() > 0) {
                    mapShareFragment.l0();
                } else if (!mapShareFragment.k0()) {
                    if (this.j) {
                        mapShareFragment.j0(r63.Timeout);
                    } else {
                        mapShareFragment.j0(r63.StaticMap);
                    }
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    if (this.j) {
                        this.i = true;
                        if (((ll3) obj2).a(null, this) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    e21 e21Var = (e21) obj2;
                    mp9 mp9Var = this.j ? mp9.Expanded : mp9.Collapsed;
                    this.i = true;
                    if (j62.x(e21Var, mp9Var, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    boolean z17 = this.j;
                    this.i = true;
                    if (((dsm) obj2).f(z17, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i && (function1 = (Function1) obj2) != null) {
                    function1.invoke(Boolean.valueOf(this.j));
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    if (this.j) {
                        this.i = true;
                        if (cn1.I(300L, this) == vo6Var13) {
                            return vo6Var13;
                        }
                    }
                    return Unit.a;
                }
                if (!z18) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vmd.a((vmd) obj2);
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    if (!this.j) {
                        this.i = true;
                        if (cn1.I(700L, this) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                m9r m9rVar = (m9r) obj2;
                e6x e6xVar4 = m9rVar.k;
                o9r o9rVar = m9rVar.e;
                n9r n9rVarB6 = m9rVar.B6();
                boolean z20 = this.j;
                o9rVar.getClass();
                n9rVarB6.getClass();
                n9r n9rVarA = n9r.a(n9rVarB6, z20, null, null, null, null, null, null, null, 254);
                e6xVar4.getClass();
                e6xVar4.m(null, n9rVarA);
                return Unit.a;
            case 14:
                fzr fzrVar = (fzr) obj2;
                boolean z21 = this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    if (!z21) {
                        return Unit.a;
                    }
                    ArrayList arrayList = new ArrayList();
                    zks zksVar = new zks();
                    ycd ycdVarV = j740.v(fzrVar.a.u());
                    djq djqVar = new djq((Object) zksVar, (Object) arrayList, (Object) fzrVar, (Continuation) null, (byte) 3);
                    this.j = z21;
                    this.i = true;
                    if (uq50.r(ycdVarV, djqVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                boolean z23 = this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    if (z23) {
                        c7w c7wVar = (c7w) obj2;
                        lgl lglVar = c7wVar.c;
                        ar9 ar9Var = c7wVar.e;
                        this.j = z23;
                        this.i = true;
                        if (lglVar.a(ar9Var, this) == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                StartActivity startActivity = (StartActivity) obj2;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    int i2 = StartActivity.K1;
                    tfj.b((tfj) startActivity.B1.getValue(), "StartActivity", "Waiting on AppsFlyer deep link", null, 12);
                    vu9 vu9Var = wu9.c;
                    long jG0 = bb20.G0(3, cv9.SECONDS);
                    this.i = true;
                    if (cn1.J(jG0, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                int i3 = StartActivity.K1;
                tfj.k((tfj) startActivity.B1.getValue(), "StartActivity", "AppsFlyer deep link taking too long. Proceeding.", null, null, luv.b(pfj.a), 12);
                startActivity.I1 = false;
                startActivity.P(this.j);
                return Unit.a;
            case 17:
                d21 d21Var = (d21) obj2;
                boolean z26 = this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    if (z26 != ((Boolean) ((nqw) d21Var.g).getValue()).booleanValue()) {
                        Boolean boolValueOf2 = Boolean.valueOf(z26);
                        this.i = true;
                        if (p45.k(d21Var, boolValueOf2, d21Var.j.g(), this) == vo6Var18) {
                            return vo6Var18;
                        }
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (z28) {
                    if (z28) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                k98 k98Var = ((m8y) obj2).b;
                p0w p0wVar = new p0w(this.j, null);
                this.i = true;
                Object objX = jq6.x(k98Var, p0wVar, this);
                return objX == vo6Var19 ? vo6Var19 : objX;
            case 19:
                lly llyVar = (lly) obj2;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    boolean z30 = this.j;
                    if (!tny.c(llyVar.l().b) && !(llyVar.f instanceof lqp)) {
                        vf1 vf1VarC = ha20.c(llyVar.l());
                        vf1Var = vf1VarC;
                        if (z30) {
                            int iE = tny.e(llyVar.l().b);
                            llyVar.c.invoke(lly.b(llyVar.l().a, uny.a(iE, iE)));
                            llyVar.r(rhf.None);
                            vf1Var = vf1VarC;
                        }
                    }
                    if (vf1Var == 0) {
                        return Unit.a;
                    }
                    tq4 tq4Var = llyVar.h;
                    if (tq4Var != null) {
                        sq4 sq4VarJ = uwm.J(vf1Var);
                        this.i = true;
                        i31 i31Var = ((h31) tq4Var).a;
                        if (sq4VarJ == null) {
                            zvz.C(i31Var.a());
                        } else {
                            i31Var.a().setPrimaryClip(sq4VarJ.a());
                        }
                        if (Unit.a == vo6Var20) {
                            return vo6Var20;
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
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                View view = (View) obj2;
                ViewParent parent = view.getParent();
                nd9 nd9Var = parent instanceof nd9 ? (nd9) parent : null;
                if (nd9Var != null && (window = nd9Var.k) != null) {
                    boolean z31 = this.i;
                    boolean z32 = this.j;
                    c6j c6jVar = new c6j(view);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 35) {
                        l530Var = new m530(window, c6jVar);
                    } else {
                        l530Var = i4 >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
                    }
                    l530Var.f(!z31);
                    if (!z32) {
                        window.setDimAmount(0.0f);
                    }
                }
                return Unit.a;
            default:
                boolean z33 = this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z34 = this.i;
                if (!z34) {
                    hzg.W(obj);
                    e6x e6xVar5 = ((UserDetailsFragment) obj2).r;
                    Boolean boolValueOf3 = Boolean.valueOf(!z33);
                    this.j = z33;
                    this.i = true;
                    e6xVar5.getClass();
                    e6xVar5.m(null, boolValueOf3);
                    if (Unit.a == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z34) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a10(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a10(Object obj, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a10(boolean z, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = z;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a10(boolean z, Function1 function1, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 11;
        this.i = z;
        this.k = function1;
        this.j = z2;
    }
}
