package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.qazaqtour.ui.trail.recordings.RecordingExtendedListActivity;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sey extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sey(ycd ycdVar, Continuation continuation, Object obj, byte b) {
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
                sey seyVar = new sey((euw) obj2, continuation, (byte) 0);
                seyVar.j = obj;
                return seyVar;
            case 1:
                return new sey(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new sey(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new sey((ycd) this.j, continuation, obj2, (byte) 3);
            case 4:
                return new sey(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new sey(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new sey((q5z) obj2, continuation, (byte) 6);
            case 7:
                return new sey(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new sey(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new sey(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new sey(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new sey(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new sey(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new sey((sez) this.j, (b40) obj2, continuation, HttpConstants.CR);
            case 14:
                return new sey(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new sey((ycd) this.j, continuation, obj2, (byte) 15);
            case 16:
                return new sey(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new sey(this.j, obj2, continuation, (byte) 17);
            case 18:
                return new sey(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new sey(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new sey(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new sey((ycd) this.j, continuation, obj2, (byte) 21);
            case 22:
                return new sey(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new sey(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new sey((n500) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new sey(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new sey(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                sey seyVar2 = new sey((no00) obj2, continuation, (byte) 27);
                seyVar2.j = obj;
                return seyVar2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                sey seyVar3 = new sey((ps00) obj2, continuation, (byte) 28);
                seyVar3.j = obj;
                return seyVar3;
            default:
                return new sey(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((sey) create((vie) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((sey) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((sey) create((wsq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((sey) create((cqp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((sey) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        gr0 gr0Var;
        n500 n500Var;
        byte b = this.h;
        byte b2 = HttpConstants.CR;
        byte b3 = 11;
        byte b4 = 28;
        byte b5 = 0;
        Object obj2 = this.k;
        byte b6 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        switch (b) {
            case 0:
                vie vieVar = (vie) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ox50 ox50Var = (ox50) ((euw) obj2).c;
                this.j = null;
                this.i = true;
                Enum enumF = ox50Var.f(vieVar, this);
                return enumF == vo6Var ? vo6Var : enumF;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ycd ycdVarB = ((fbi) this.j).b();
                    cg cgVar = new cg((Function1) obj2, (byte) 9);
                    this.i = true;
                    if (ycdVarB.collect(cgVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    mhy mhyVar = (mhy) this.j;
                    m4w m4wVar = mhyVar.e;
                    zjp zjpVar = new zjp(mhyVar, (MapboxMap) obj2, b4);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, zjpVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    g1s g1sVar = (g1s) this.j;
                    iqy iqyVar = new iqy(z ? 1 : 0, (ThirdPartyReviewsFragment) obj2, b5);
                    this.i = true;
                    if (uq50.r(g1sVar, iqyVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    k98 k98Var = (k98) this.j;
                    if (k98Var != null) {
                        vd8 vd8Var = new vd8((d0r) obj2, z2 ? 1 : 0, b6);
                        this.i = true;
                        obj = jq6.x(k98Var, vd8Var, this);
                        if (obj == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                    return Unit.a;
                }
                if (!z10) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    kxe kxeVar = ((q5z) this.j).e;
                    Tooltip tooltip = (Tooltip) obj2;
                    this.i = true;
                    kxeVar.getClass();
                    y4z screen = tooltip.getScreen();
                    if (screen != null) {
                        kxeVar.c.put(screen, tooltip);
                    }
                    mxt mxtVar = kxeVar.a;
                    bg8 bg8VarA = h4z.a(tooltip);
                    if (bg8VarA != null) {
                        ((ozq) mxtVar.b).f(bg8VarA, Boolean.FALSE, kzq.Apply);
                    }
                    if (Unit.a == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                q5z q5zVar = (q5z) obj2;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    Tooltip tooltip2 = (Tooltip) q5zVar.l.getValue();
                    if (tooltip2 == null) {
                        tooltip2 = (Tooltip) q5zVar.j.getValue();
                    }
                    if (tooltip2 != null) {
                        kxe kxeVar2 = q5zVar.e;
                        this.j = q5zVar;
                        this.i = true;
                        obj = kxeVar2.a.c(tooltip2, this);
                        if (obj == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                    return Unit.a;
                }
                if (!z12) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5zVar = (q5z) this.j;
                hzg.W(obj);
                if (!((Boolean) obj).booleanValue()) {
                    int i = q5z.q;
                    q5zVar.C6();
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    zyu zyuVar = (zyu) this.j;
                    int iG = ((hqw) obj2).g();
                    this.i = true;
                    Object objA = thj.A(zyuVar, iG - zyuVar.g(), new qzw(7, null), this);
                    Object obj3 = objA;
                    if (objA != vo6Var8) {
                        obj3 = Unit.a;
                    }
                    if (obj3 == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    this.i = true;
                    Object objP = ((z6z) this.j).a.P((lxe) obj2, this);
                    return objP == vo6Var9 ? vo6Var9 : objP;
                }
                if (z14) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                x8z x8zVar = (x8z) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    t23 t23VarG0 = ut3.g0(x8zVar.a, x8zVar.b, new vpn(new atu(((a8z) obj2).m, (byte) 2), b3), r8z.b);
                    lbb lbbVar = new lbb(x8zVar, null);
                    this.i = true;
                    if (uq50.r(t23VarG0, lbbVar, this) == vo6Var10) {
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
                    this.i = true;
                    if (((pcz) this.j).G.emit((abz) obj2, this) == vo6Var11) {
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
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    ddw ddwVarOnTrackUpdated = ((tbz) this.j).onTrackUpdated(((pcz) obj2).R, true);
                    this.i = true;
                    if (p45.n(ddwVarOnTrackUpdated, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    euw euwVar = ((TrackRecorderService) this.j).o;
                    if (euwVar == null) {
                        Intrinsics.l("trackRecorderRecoveryUseCase");
                        throw null;
                    }
                    this.i = true;
                    Object objK0 = ln1.K0((io6) euwVar.f, new wdz((b9m) obj2, euwVar, null), this);
                    Object obj4 = objK0;
                    if (objK0 != vo6Var13) {
                        obj4 = Unit.a;
                    }
                    if (obj4 == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    b27 b27Var = ((sez) this.j).p;
                    x17 x17Var = new x17(j0k.toMapIdentifier((b40) obj2));
                    this.i = true;
                    if (b27Var.b(x17Var, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    this.i = true;
                    if (((qkz) this.j).c.a((qlo) obj2, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    h7x h7xVar = new h7x((Continuation) (z3 ? 1 : 0), obj2, b2);
                    this.i = true;
                    if (uq50.r(ycdVar, h7xVar, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.j;
                    wtz wtzVar = TrailDetailsFragment.A2;
                    cl00 cl00Var = trailDetailsFragment.L;
                    if (cl00Var == null) {
                        Intrinsics.l("trailSourceUseCase");
                        throw null;
                    }
                    w8b w8bVar = new w8b(new vpn(new jnu(cl00Var.g, HttpConstants.CR), (byte) 21), (byte) 1);
                    this.i = true;
                    obj = cn3.M(w8bVar, this);
                    if (obj == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function1) obj2).invoke(obj);
                return Unit.a;
            case 17:
                TrailDetailsFragment trailDetailsFragment2 = (TrailDetailsFragment) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    wtz wtzVar2 = TrailDetailsFragment.A2;
                    n500 n500VarY0 = trailDetailsFragment2.y0();
                    long jV0 = trailDetailsFragment2.v0();
                    String str = ((pqz) obj2).a;
                    str.getClass();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    String string = trailDetailsFragment2.getString(R.string.trail_difficulty_easy);
                    string.getClass();
                    String lowerCase2 = string.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase.equals(lowerCase2)) {
                        gr0Var = gr0.Easy;
                    } else {
                        String string2 = trailDetailsFragment2.getString(R.string.trail_difficulty_medium);
                        string2.getClass();
                        String lowerCase3 = string2.toLowerCase(locale);
                        lowerCase3.getClass();
                        if (lowerCase.equals(lowerCase3)) {
                            gr0Var = gr0.Moderate;
                        } else {
                            String string3 = trailDetailsFragment2.getString(R.string.trail_difficulty_hard);
                            string3.getClass();
                            String lowerCase4 = string3.toLowerCase(locale);
                            lowerCase4.getClass();
                            if (lowerCase.equals(lowerCase4)) {
                                gr0Var = gr0.Hard;
                            } else {
                                String string4 = trailDetailsFragment2.getString(R.string.trail_difficulty_strenuous);
                                string4.getClass();
                                String lowerCase5 = string4.toLowerCase(locale);
                                lowerCase5.getClass();
                                gr0Var = lowerCase.equals(lowerCase5) ? gr0.Strenuous : gr0.Unknown;
                            }
                        }
                    }
                    this.i = true;
                    lmz lmzVar = n500VarY0.k;
                    lmzVar.getClass();
                    gr0Var.getClass();
                    lmzVar.a.b(new epz(jV0, gr0Var));
                    Object objB = n500VarY0.e.b(new nwz(jV0, gr0Var), this);
                    if (objB != vo6.COROUTINE_SUSPENDED) {
                        objB = Unit.a;
                    }
                    if (objB != vo6Var18) {
                        objB = Unit.a;
                    }
                    if (objB == vo6Var18) {
                        return vo6Var18;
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
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    TrailDetailsFragment trailDetailsFragment3 = (TrailDetailsFragment) this.j;
                    har harVar = trailDetailsFragment3.N1;
                    if (harVar == null) {
                        Intrinsics.l("processBackpackingDownloadUpsell");
                        throw null;
                    }
                    q qVarRequireActivity = trailDetailsFragment3.requireActivity();
                    qVarRequireActivity.getClass();
                    this.i = true;
                    if (harVar.a(qVarRequireActivity, (Long) obj2, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new rd1((w5x) this.j, (byte) 29));
                    cg cgVar2 = new cg((Function1) obj2, (byte) 10);
                    this.i = true;
                    if (cguVarN0.collect(cgVar2, this) == vo6Var20) {
                        return vo6Var20;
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
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    n500 n500Var2 = (n500) this.j;
                    kup kupVar = (kup) ((uhl) obj2).getValue();
                    String str2 = kupVar != null ? kupVar.c : null;
                    this.i = true;
                    if (n500Var2.e.c(str2, this) == vo6Var21) {
                        return vo6Var21;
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
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    nfd nfdVar = (nfd) this.j;
                    h7x h7xVar2 = new h7x((Continuation) (z4 ? 1 : 0), obj2, (byte) 15);
                    this.i = true;
                    if (uq50.r(nfdVar, h7xVar2, this) == vo6Var22) {
                        return vo6Var22;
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
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = (TrailDetailsRecordingListFragment) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    dbu dbuVar = TrailDetailsRecordingListFragment.H;
                    dt8 dt8Var = (dt8) trailDetailsRecordingListFragment.B.getValue();
                    this.i = true;
                    obj = dt8Var.g(this);
                    if (obj == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                t60 t60Var = (t60) obj;
                if (t60Var != null) {
                    Context context = (Context) obj2;
                    q activity = trailDetailsRecordingListFragment.getActivity();
                    if (activity != null) {
                        int i2 = RecordingExtendedListActivity.q;
                        long j = t60Var.f.b;
                        ezz ezzVar = ezz.TrailDetailsSeeAllActivities;
                        context.getClass();
                        ezzVar.getClass();
                        Intent intent = new Intent(context, (Class<?>) RecordingExtendedListActivity.class);
                        intent.putExtra("trail_remote_id_key", j);
                        intent.putExtra("NAVIGATION_SOURCE_KEY", ezzVar);
                        activity.startActivity(intent);
                    }
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    e1s e1sVar = ((h000) this.j).a.e.b;
                    gm gmVar = new gm((uhl) obj2, b3);
                    this.i = true;
                    if (e1sVar.b.collect(gmVar, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 24:
                n500 n500Var3 = (n500) obj2;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    vpn vpnVar = n500Var3.O;
                    this.j = n500Var3;
                    this.i = true;
                    obj = cn3.M(vpnVar, this);
                    if (obj == vo6Var25) {
                        return vo6Var25;
                    }
                    n500Var = n500Var3;
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n500Var = (n500) this.j;
                    hzg.W(obj);
                }
                n500Var.B6(((t60) obj).f.b, n500Var3.F);
                n500Var3.F = false;
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                n500 n500Var4 = (n500) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    tnt tntVar = n500Var4.l;
                    fet fetVar = (fet) obj2;
                    tntVar.getClass();
                    din dinVar = new din(((ast) tntVar.b).c0(fetVar).s(new s3x(new lzz(tntVar, b5), (byte) 26), Integer.MAX_VALUE).s(new s3x(new nzz(tntVar, fetVar), (byte) 27), Integer.MAX_VALUE), new s3x(new lzz(tntVar, b6), b4), b6);
                    this.i = true;
                    if (p45.o(dinVar, k6l.FIRST_OR_DEFAULT, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                cl20 cl20Var = n500Var4.G;
                n500Var4.g.getClass();
                cl20Var.b(o300.a);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    m4w m4wVar2 = ((ok00) this.j).k;
                    qk00 qk00Var = (qk00) obj2;
                    b3w b3wVar = new b3w(qk00Var.a, qk00Var.b);
                    this.i = true;
                    if (m4wVar2.emit(b3wVar, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z33 = this.i;
                if (!z33) {
                    hzg.W(obj);
                    wsq wsqVar = (wsq) this.j;
                    no00 no00Var = (no00) obj2;
                    if (!no00Var.t) {
                        return Unit.a;
                    }
                    lhy lhyVar = new lhy((Object) wsqVar, (Object) no00Var, (Continuation) (z5 ? 1 : 0), (byte) 17);
                    this.i = true;
                    if (al6.a0(lhyVar, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z33) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z34 = this.i;
                if (z34) {
                    if (z34) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                cqp cqpVar = (cqp) this.j;
                this.i = true;
                Object objC = ((ps00) obj2).c(cqpVar, this);
                return objC == vo6Var29 ? vo6Var29 : objC;
            default:
                Function0 function0 = (Function0) obj2;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z35 = this.i;
                try {
                    if (!z35) {
                        hzg.W(obj);
                        ps00 ps00Var = (ps00) this.j;
                        this.i = true;
                        obj = ps00Var.g(this);
                        if (obj == vo6Var30) {
                            return vo6Var30;
                        }
                    } else {
                        if (!z35) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    function0.invoke();
                    return Unit.a;
                } catch (Throwable th) {
                    function0.invoke();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sey(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sey(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
