package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import io.ktor.http.ContentDisposition;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f32 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f32(uhl uhlVar, Context context, uhl uhlVar2, w5x w5xVar) {
        this.b = HttpConstants.CR;
        this.c = uhlVar;
        this.d = context;
        this.f = uhlVar2;
        this.e = w5xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        eg2 eg2Var;
        hmc hmcVar;
        long j;
        String string;
        g1d g1dVar;
        Object value;
        Object value2;
        ExploreHeaderViewState exploreHeaderViewState;
        byte b = this.b;
        float fMin = 0.0f;
        byte b2 = 2;
        Object[] objArr = 0;
        boolean z = true;
        char c = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                hqw hqwVar = (hqw) obj3;
                hqw hqwVar2 = (hqw) obj2;
                w5x w5xVar = (w5x) obj;
                if (((b42) obj4).f.b.size() >= 3) {
                    float fG = hqwVar.g() / 3.0f;
                    fMin = Math.min(Math.max(((Number) w5xVar.getValue()).intValue() - fG, 0.0f) / ((hqwVar.g() - fG) - hqwVar2.g()), 1.0f);
                }
                return Float.valueOf(fMin);
            case 1:
                trw trwVar = (trw) obj4;
                dol dolVar = (dol) obj3;
                Function1 function1 = (Function1) obj2;
                Function0 function0 = (Function0) obj;
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                if (dolVar.b.o() != null) {
                    enl enlVarK = dolVar.b.k();
                    String str = enlVarK != null ? (String) enlVarK.c.e : null;
                    if (Intrinsics.f(str, "auth_initial_screen")) {
                        eg2Var = bg2.b;
                    } else if (Intrinsics.f(str, "enter_email_address")) {
                        eg2Var = yf2.b;
                    } else if (Intrinsics.f(str, "register_with_email")) {
                        eg2Var = dg2.b;
                    } else if (Intrinsics.f(str, "enter_name")) {
                        eg2Var = zf2.b;
                    } else if (Intrinsics.f(str, "login_with_email")) {
                        eg2Var = cg2.b;
                    } else {
                        eg2Var = Intrinsics.f(str, "forgot_password") ? ag2.b : null;
                    }
                    if (eg2Var != null) {
                        function1.invoke(new if2(eg2Var));
                    }
                } else {
                    function1.invoke(me2.b);
                    function0.invoke();
                }
                return Unit.a;
            case 2:
                uhl uhlVar = (uhl) obj4;
                Function2 function2 = (Function2) obj3;
                uhl uhlVar2 = (uhl) obj2;
                uhl uhlVar3 = (uhl) obj;
                Boolean bool = (Boolean) uhlVar.getValue();
                if (bool != null) {
                    function2.invoke(bool, (nhg) uhlVar2.getValue());
                }
                uhlVar3.setValue(Boolean.FALSE);
                uhlVar.setValue(null);
                uhlVar2.setValue(null);
                return Unit.a;
            case 3:
                Function1 function3 = (Function1) obj3;
                qw4 qw4Var = (qw4) obj2;
                Function1 function4 = (Function1) obj;
                int i = vx4.a[((pw4) obj4).ordinal()];
                if (i == 1) {
                    function3.invoke(qw4Var.a);
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    function4.invoke(new h0t(qw4Var.a.d));
                }
                return Unit.a;
            case 4:
                CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) obj3;
                s65 s65Var = (s65) obj2;
                rc2 rc2Var = (rc2) obj;
                imc imcVar = ((t65) obj4).a;
                tab tabVar = imcVar.d;
                ov9 ov9Var = imcVar.a;
                q0b q0bVar = (q0b) ov9Var.f;
                communityFeedConfiguration.getClass();
                s65Var.getClass();
                Object[] objArr2 = 0;
                if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
                    hmcVar = new hmc(ov9Var, imcVar.b, ov9Var.I(qoc.COMMUNITY_FEED, null, null), imcVar.c, s65Var, rc2Var, tabVar.g(communityFeedConfiguration), imcVar.e, imcVar.f);
                } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) {
                    hmcVar = new hmc(ov9Var, imcVar.b, cn1.j(((rlc) ov9Var.g).getAllFeedItemVersionsQueryParamsFlow(), ((to6) ov9Var.h).getCoroutineContext()).s(new k8c(new oq9((Object) ov9Var, (byte) 26), (byte) 7), Integer.MAX_VALUE).E(q0bVar), imcVar.c, s65Var, rc2Var, tabVar.g(communityFeedConfiguration), imcVar.e, imcVar.f);
                } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) {
                    s0o s0oVar = imcVar.b;
                    CommunityFeedConfiguration.Local local = (CommunityFeedConfiguration.Local) communityFeedConfiguration;
                    String str2 = local.b;
                    hmcVar = new hmc(ov9Var, s0oVar, ov9Var.I(qoc.LOCAL_FEED, str2 != null ? str2 : null, Boolean.valueOf(local.d)), imcVar.c, s65Var, rc2Var, tabVar.g(communityFeedConfiguration), imcVar.e, imcVar.f);
                } else {
                    if (!(communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed)) {
                        if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Single) {
                            k530.f("Paging not supported for Single configuration");
                        } else {
                            k530.a();
                        }
                        return null;
                    }
                    hmcVar = new hmc(ov9Var, imcVar.b, cn3.p0(new wc1(ov9Var, ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration).b, objArr2 == true ? 1 : 0, (byte) 5)).E(q0bVar), imcVar.c, s65Var, rc2Var, tabVar.g(communityFeedConfiguration), imcVar.e, imcVar.f);
                }
                return hmcVar;
            case 5:
                w5x w5xVar2 = (w5x) obj;
                float fX0 = ((j39) obj4).x0(32.0f) + ((hqw) obj3).g();
                float fIntValue = (((Number) w5xVar2.getValue()).intValue() - 32) / 2.0f;
                return Float.valueOf(Math.min(Math.max(((Number) ((w5x) obj2).getValue()).floatValue() - fIntValue, 0.0f) / ((((Number) w5xVar2.getValue()).floatValue() - fIntValue) - fX0), 1.0f));
            case 6:
                Function0 function5 = (Function0) obj3;
                Function0 function6 = (Function0) obj2;
                Function0 function7 = (Function0) obj;
                int i2 = qe7.a[((re7) obj4).c.ordinal()];
                if (i2 == 1) {
                    function5.invoke();
                } else if (i2 == 2) {
                    function6.invoke();
                } else {
                    if (i2 != 3) {
                        k530.a();
                        return null;
                    }
                    function7.invoke();
                }
                return Unit.a;
            case 7:
                w5x w5xVar3 = (w5x) obj3;
                dgh[] dghVarArr = ExploreFragment.O;
                return new whb((((r3c) w5xVar3.getValue()).n.k() || ((ExploreFragment) obj4).W().Y1 || ((Boolean) ((w5x) obj).getValue()).booleanValue() || !((Boolean) ((w5x) obj2).getValue()).booleanValue()) ? false : true, ((r3c) w5xVar3.getValue()).t);
            case 8:
                Function1 function8 = (Function1) obj3;
                String str3 = (String) obj2;
                ((Function0) obj4).invoke();
                String str4 = ((c9e) obj).l;
                function8.invoke(new r7e(str3, str4 != null ? str4 : ""));
                return Unit.a;
            case 9:
                i8z i8zVar = (i8z) obj3;
                Function1 function9 = (Function1) obj;
                ((Function1) obj4).invoke(i8zVar.c().c ? new n7e(i8zVar.b().b.b.size(), (Boolean) obj2) : new o7e(i8zVar.b().b.b.size()));
                function9.invoke(ghq.a);
                return Unit.a;
            case 10:
                wce wceVar = (wce) obj4;
                eg4 eg4Var = (eg4) obj3;
                zjw zjwVar = (zjw) obj2;
                ecl eclVar = (ecl) obj;
                sk5 sk5Var = wceVar.M;
                eg4 eg4Var2 = sk5Var.b;
                try {
                    sk5Var.b = eg4Var;
                    zjw zjwVar2 = wceVar.G;
                    int[] iArr = wceVar.o;
                    jgl jglVar = wceVar.v;
                    wceVar.o = null;
                    wceVar.v = null;
                    try {
                        wceVar.G = zjwVar;
                        boolean z2 = sk5Var.e;
                        try {
                            sk5Var.e = false;
                            wceVar.Z(eclVar.a, eclVar.g, eclVar.b, true);
                            sk5Var.e = z2;
                            Unit unit = Unit.a;
                            wceVar.G = zjwVar2;
                            wceVar.o = iArr;
                            wceVar.v = jglVar;
                            sk5Var.b = eg4Var2;
                            return Unit.a;
                        } catch (Throwable th) {
                            sk5Var.e = z2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        wceVar.G = zjwVar2;
                        wceVar.o = iArr;
                        wceVar.v = jglVar;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sk5Var.b = eg4Var2;
                    throw th3;
                }
            case 11:
                gqf gqfVar = (gqf) obj3;
                Function1 function10 = (Function1) obj2;
                String str5 = (String) obj;
                ((Function1) obj4).invoke(gqfVar);
                if (gqfVar instanceof eqf) {
                    j = ((eqf) gqfVar).f.a;
                } else {
                    if (!(gqfVar instanceof fqf)) {
                        k530.a();
                        return null;
                    }
                    j = -1;
                }
                function10.invoke(new r7e(str5, String.valueOf(j)));
                return Unit.a;
            case 12:
                ((uhl) obj).setValue(Boolean.FALSE);
                ((Function1) obj4).invoke(new cs1(((js1) obj3).a));
                Toast.makeText((Context) obj2, "Thanks for your feedback!", 0).show();
                return Unit.a;
            case 13:
                uhl uhlVar4 = (uhl) obj4;
                Context context = (Context) obj3;
                w5x w5xVar4 = (w5x) obj;
                w5x w5xVar5 = (w5x) obj2;
                List list = ((eli) uhlVar4.getValue()).d;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                int i3 = 0;
                for (Object obj5 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    t60 t60Var = (t60) obj5;
                    Map map = ((eli) uhlVar4.getValue()).e;
                    y60 y60Var = t60Var.f;
                    long j2 = y60Var.b;
                    s60 s60Var = t60Var.c;
                    dli dliVar = (dli) map.get(Long.valueOf(j2));
                    if (dliVar == null) {
                        dliVar = dli.c;
                    }
                    dhb dhbVar = (dhb) w5xVar4.getValue();
                    boolean zBooleanValue = ((Boolean) w5xVar5.getValue()).booleanValue();
                    uhl uhlVar5 = uhlVar4;
                    boolean z3 = dliVar.b;
                    nf5 nf5Var = dliVar.a;
                    context.getClass();
                    tc5 comparableMapIdentifier = j0k.toComparableMapIdentifier(dhbVar != null ? dhbVar.a(y60Var) : null);
                    m80 m80Var = t60Var.l;
                    k70 k70Var = s60Var.f;
                    String str6 = k70Var != null ? k70Var.f : null;
                    if (mbj.h0(str6)) {
                        Uri.Builder builderBuildUpon = Uri.parse(str6).buildUpon();
                        heg hegVar = heg.c;
                        string = builderBuildUpon.appendQueryParameter(ContentDisposition.Parameters.Size, "small").build().toString();
                    } else {
                        ri1.a.getClass();
                        string = new oeg(ri1.a(context), d6e.j(j2, "trails/", "/photos/0"), heg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                    }
                    String str7 = string;
                    str7.getClass();
                    y60 y60Var2 = t60Var.f;
                    String str8 = s60Var.c;
                    String strJ = mcj.J(t60Var.b, context);
                    l80 l80Var = m80Var.b;
                    cc10 cc10Var = zBooleanValue ? q3l.a : ggg.a;
                    String string2 = context.getString(R.string.list_item_type_separator);
                    if (string2 == null) {
                        string2 = "";
                    }
                    arrayList.add(new wb00(i3, y60Var2, comparableMapIdentifier, str8, strJ, fhz.f(l80Var, context, cc10Var, string2), jq6.B(m80Var, context, t60Var.k.a), z3, nf5Var, str7, true, wv7.N(m80Var.a.c)));
                    uhlVar4 = uhlVar5;
                    i3 = i4;
                }
                return arrayList;
            case 14:
                return new jfj(((rua) ((qua) obj4)).f, (xs5) obj3, (fej) ((skd) obj2).b, ((blg) ((zkg) obj)).f);
            case 15:
                return new fj1(new ai(obj4, obj3, obj2, obj, (byte) 24));
            case 16:
                aum aumVar = (aum) obj4;
                Activity activity = (Activity) obj3;
                foj fojVar = (foj) obj2;
                aumVar.R(k3m.b);
                if (((la0) ((w5x) obj).getValue()).c) {
                    aumVar.R(da0.b);
                } else {
                    shj.X(aumVar, activity, fojVar, UpsellTrigger.Feature.Paywall.NavigatorSearchAlongTrailCta);
                }
                return Unit.a;
            case 17:
                xp30 xp30Var = (xp30) obj3;
                final gco gcoVar = (gco) obj2;
                final OtelLimitsConfig otelLimitsConfig = (OtelLimitsConfig) obj;
                boolean z4 = ((lco) obj4).a;
                final Object[] objArr3 = objArr == true ? 1 : 0;
                Function1 function11 = new Function1() { // from class: jco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        byte b3 = objArr3;
                        OtelLimitsConfig otelLimitsConfig2 = otelLimitsConfig;
                        gco gcoVar2 = gcoVar;
                        switch (b3) {
                            case 0:
                                wd5 wd5Var = (wd5) obj6;
                                wd5Var.getClass();
                                gcoVar2.getClass();
                                wd5Var.f(new fco(gcoVar2, (byte) 0));
                                kco kcoVar = new kco(otelLimitsConfig2, (byte) 1);
                                switch (wd5Var.b) {
                                    case 0:
                                        wd5Var.f = kcoVar;
                                        break;
                                    default:
                                        wd5Var.f = kcoVar;
                                        break;
                                }
                                fco fcoVar = new fco(gcoVar2, (byte) 1);
                                switch (wd5Var.b) {
                                    case 0:
                                        wd5Var.c.getClass();
                                        evw evwVar = (evw) fcoVar.invoke(new vd5((byte) 0));
                                        t1v t1vVar = (t1v) wd5Var.d;
                                        t1vVar.a.add(new zbo(evwVar));
                                        break;
                                    default:
                                        if (((evw) wd5Var.e) == null) {
                                            wd5Var.c.getClass();
                                            wd5Var.e = (evw) fcoVar.invoke(new vd5((byte) 1));
                                        } else {
                                            Log.d("OpenTelemetry", "export() should only be called once.");
                                        }
                                        break;
                                }
                                break;
                            default:
                                lhj lhjVar = (lhj) obj6;
                                lhjVar.getClass();
                                gcoVar2.getClass();
                                lhjVar.f(new fco(gcoVar2, (byte) 0));
                                lhjVar.e(new kco(otelLimitsConfig2, (byte) 0));
                                lhjVar.h(new fco(gcoVar2, (byte) 2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                final char c2 = c == true ? 1 : 0;
                Function1 function12 = new Function1() { // from class: jco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        byte b3 = c2;
                        OtelLimitsConfig otelLimitsConfig2 = otelLimitsConfig;
                        gco gcoVar2 = gcoVar;
                        switch (b3) {
                            case 0:
                                wd5 wd5Var = (wd5) obj6;
                                wd5Var.getClass();
                                gcoVar2.getClass();
                                wd5Var.f(new fco(gcoVar2, (byte) 0));
                                kco kcoVar = new kco(otelLimitsConfig2, (byte) 1);
                                switch (wd5Var.b) {
                                    case 0:
                                        wd5Var.f = kcoVar;
                                        break;
                                    default:
                                        wd5Var.f = kcoVar;
                                        break;
                                }
                                fco fcoVar = new fco(gcoVar2, (byte) 1);
                                switch (wd5Var.b) {
                                    case 0:
                                        wd5Var.c.getClass();
                                        evw evwVar = (evw) fcoVar.invoke(new vd5((byte) 0));
                                        t1v t1vVar = (t1v) wd5Var.d;
                                        t1vVar.a.add(new zbo(evwVar));
                                        break;
                                    default:
                                        if (((evw) wd5Var.e) == null) {
                                            wd5Var.c.getClass();
                                            wd5Var.e = (evw) fcoVar.invoke(new vd5((byte) 1));
                                        } else {
                                            Log.d("OpenTelemetry", "export() should only be called once.");
                                        }
                                        break;
                                }
                                break;
                            default:
                                lhj lhjVar = (lhj) obj6;
                                lhjVar.getClass();
                                gcoVar2.getClass();
                                lhjVar.f(new fco(gcoVar2, (byte) 0));
                                lhjVar.e(new kco(otelLimitsConfig2, (byte) 0));
                                lhjVar.h(new fco(gcoVar2, (byte) 2));
                                break;
                        }
                        return Unit.a;
                    }
                };
                xp30Var.getClass();
                byte b3 = 4;
                if (z4) {
                    kvf kvfVar = new kvf((byte) 21);
                    wd5 wd5Var = new wd5(xp30Var, (byte) 1);
                    mhj mhjVar = new mhj(xp30Var);
                    ub2 ub2Var = new ub2(Integer.MAX_VALUE, (LinkedHashMap) null, 6);
                    xi6 xi6Var = new xi6();
                    xi6Var.a = vgg.GLOBAL;
                    x5n x5nVar = w5n.a;
                    x5nVar.getClass();
                    elv elvVar = x5n.d;
                    x5nVar.getClass();
                    v2y v2yVarB = myh.b(z8o.b);
                    vgg vggVar = vgg.THREAD_LOCAL;
                    vggVar.getClass();
                    xi6Var.a = vggVar;
                    Unit unit2 = Unit.a;
                    function11.invoke(wd5Var);
                    function12.invoke(mhjVar);
                    xme xmeVar = new xme((byte) 6);
                    sx5 sx5Var = new sx5();
                    sjk.m(new ConcurrentHashMap());
                    ymg ymgVar = new ymg((byte) 27);
                    a5x a5xVar = new a5x();
                    euw euwVar = new euw(xmeVar, ymgVar, a5xVar);
                    quw quwVar = new quw(euwVar);
                    pl40 pl40Var = new pl40(quwVar, new sxn(1, xi6Var, xi6.class, "generateStorage", "generateStorage$opentelemetry_kotlin_implementation(Lkotlin/jvm/functions/Function0;)Lio/opentelemetry/kotlin/context/ImplicitContextStorage;", 0, (byte) 4));
                    new nx2(mx2.SINGLE, ymgVar, a5xVar, euwVar, quwVar);
                    new nx2(mx2.MULTI, ymgVar, a5xVar, euwVar, quwVar);
                    hat hatVarH = ((hat) v2yVarB.getValue()).h(kvfVar.r());
                    evw evwVar = (evw) wd5Var.e;
                    wuw wuwVar = new wuw();
                    wuwVar.b = 128;
                    wuwVar.c = 128;
                    wuwVar.a = 128;
                    wd5Var.f.invoke(wuwVar);
                    euw euwVar2 = new euw(evwVar, new t6(wuwVar.a, wuwVar.b, wuwVar.c), hatVarH.h(((kvf) wd5Var.d).r()), new fmy(wd5Var), (vaz) wd5Var.g);
                    hat hatVarH2 = ((hat) v2yVarB.getValue()).h(kvfVar.r());
                    afj afjVar = mhjVar.d;
                    hej hejVar = new hej();
                    hejVar.a = 128;
                    mhjVar.e.invoke(hejVar);
                    skd skdVar = new skd(afjVar, new ad2(hejVar.a, (byte) 4), hatVarH2.h(mhjVar.c.r()), mhjVar.g);
                    yuf yufVar = new yuf(((hat) v2yVarB.getValue()).h(kvfVar.r()).h(new jat(new ub2(Integer.MAX_VALUE, new LinkedHashMap(sjk.m(ub2Var.c)), 2), null)));
                    f2w f2wVar = new f2w(xp30Var, euwVar2, pl40Var, euwVar, ymgVar, quwVar, xmeVar);
                    tuc tucVar = new tuc(xp30Var, skdVar, pl40Var, euwVar);
                    mr5 mr5Var = new mr5();
                    y9a.b.getClass();
                    w5n.a.getClass();
                    myh.b(new tck(yufVar, b3));
                    return new qd5(f2wVar, tucVar, mr5Var, xp30Var, euwVar, ymgVar, a5xVar, pl40Var, quwVar, new w2l((byte) 26), xmeVar, sx5Var, elvVar);
                }
                fb20 fb20Var = new fb20();
                gjk gjkVar = new gjk();
                sd5 sd5Var = new sd5();
                gsv gsvVar = new gsv((byte) 29);
                td5 td5Var = new td5(sd5Var);
                wd5 wd5Var2 = new wd5(xp30Var, (byte) 0);
                pd5 pd5Var = new pd5(xp30Var);
                Logger logger = i1v.i;
                ou2 ou2VarA = ou2.c;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                phm phmVar = new phm((exu) null);
                lb1 lb1Var = new lb1((byte) 1);
                iyu iyuVar = new iyu((byte) 4);
                lb1 lb1Var2 = new lb1((byte) 1);
                function11.invoke(wd5Var2);
                Unit unit3 = Unit.a;
                function12.invoke(pd5Var);
                mpd mpdVar = new mpd((byte) 9);
                jat jatVar = new jat(ou2.a(lb1Var2.j(), null));
                ud5 ud5Var = (ud5) wd5Var2.e;
                t1v t1vVar = (t1v) wd5Var2.d;
                t1vVar.c = mpdVar instanceof v9g ? (v9g) mpdVar : new wbo(mpdVar);
                kco kcoVar = (kco) wd5Var2.f;
                if (kcoVar != null) {
                    kcoVar.invoke(ud5Var);
                }
                lx9 lx9Var = ud5Var.a;
                final wu2 wu2Var = new wu2(lx9Var.a, lx9Var.b, lx9Var.c);
                final byte b4 = 1;
                t1vVar.e = new Supplier() { // from class: nd5
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        byte b5 = b4;
                        Object obj6 = wu2Var;
                        switch (b5) {
                            case 0:
                                return new yt2(((md5) obj6).a.a);
                            default:
                                return (wu2) obj6;
                        }
                    }
                };
                jat jatVar2 = (jat) jatVar.h(new jat(ou2.a(((lb1) ((ld5) wd5Var2.g).b).j(), null)));
                String str9 = jatVar2.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) jatVar2.c;
                if (!linkedHashMap.isEmpty() || str9 != null) {
                    ld5 ld5Var = new ld5((byte) 0);
                    hvo.I(ld5Var, linkedHashMap);
                    t1vVar.d = ou2.a(((lb1) ld5Var.b).j(), str9);
                }
                t1vVar.b = new ymg(xp30Var);
                euw euwVar3 = new euw(new s1v(t1vVar.b, t1vVar.c, t1vVar.d, t1vVar.e, t1vVar.f, t1vVar.a, t1vVar.g.t(), t1vVar.h, t1vVar.i), xp30Var, ud5Var);
                kco kcoVar2 = pd5Var.e;
                final md5 md5Var = pd5Var.d;
                if (kcoVar2 != null) {
                    kcoVar2.invoke(md5Var);
                }
                final byte b5 = 0;
                Supplier supplier = new Supplier() { // from class: nd5
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        byte b6 = b5;
                        Object obj6 = md5Var;
                        switch (b6) {
                            case 0:
                                return new yt2(((md5) obj6).a.a);
                            default:
                                return (wu2) obj6;
                        }
                    }
                };
                xh xhVar = pd5Var.c;
                xhVar.e = supplier;
                jat jatVar3 = (jat) jatVar.h(new jat(ou2.a(((lb1) pd5Var.f.b).j(), null)));
                String str10 = jatVar3.b;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) jatVar3.c;
                if (!linkedHashMap2.isEmpty() || str10 != null) {
                    ld5 ld5Var2 = new ld5((byte) 0);
                    hvo.I(ld5Var2, linkedHashMap2);
                    xhVar.d = ou2.a(((lb1) ld5Var2.b).j(), str10);
                }
                xhVar.f = new ymg(xp30Var);
                c1v c1vVar = new c1v((ou2) xhVar.d, (Supplier) xhVar.e, (ArrayList) xhVar.c, (dr4) xhVar.f, ((phm) xhVar.g).t(), (d1v) xhVar.h);
                tab tabVar2 = new tab();
                tabVar2.b = c1vVar;
                tabVar2.c = new ConcurrentHashMap();
                jat jatVar4 = (jat) jatVar.h(new jat(ou2.a(lb1Var.j(), null)));
                String str11 = jatVar4.b;
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) jatVar4.c;
                if (!linkedHashMap3.isEmpty() || str11 != null) {
                    ld5 ld5Var3 = new ld5((byte) 0);
                    hvo.I(ld5Var3, linkedHashMap3);
                    ou2VarA = ou2.a(((lb1) ld5Var3.b).j(), str11);
                }
                new i1v(arrayList3, identityHashMap, arrayList2, new ymg(xp30Var), ou2VarA, phmVar.t());
                ir5 ir5Var = new ir5();
                new ConcurrentHashMap();
                elv elvVar2 = new elv();
                int i5 = rd5.a;
                return new qd5(euwVar3, tabVar2, ir5Var, xp30Var, sd5Var, fb20Var, gjkVar, gsvVar, td5Var, elvVar2, mpdVar, iyuVar);
            case 18:
                xst xstVar = (xst) obj3;
                wco wcoVar = new wco((ecf) obj4, b2);
                xstVar.getClass();
                return new wst(xstVar, (htt) obj2, (ux4) obj, wcoVar);
            case 19:
                hqw hqwVar3 = (hqw) obj3;
                hqw hqwVar4 = (hqw) obj2;
                w5x w5xVar6 = (w5x) obj;
                if (((y8p) obj4).f.b.size() >= 3) {
                    float fG2 = hqwVar3.g() / 2.0f;
                    fMin = Math.min(Math.max(((Number) w5xVar6.getValue()).intValue() - fG2, 0.0f) / ((hqwVar3.g() - fG2) - hqwVar4.g()), 1.0f);
                }
                return Float.valueOf(fMin);
            case 20:
                u9v u9vVar = (u9v) ((w9v) obj2);
                ((Function1) obj4).invoke(new r7e((String) obj3, u9vVar.g));
                ((Function1) obj).invoke(new hce(u9vVar.f));
                return Unit.a;
            case 21:
                lbr lbrVar = (lbr) obj4;
                hsp hspVar = (hsp) obj3;
                xsv xsvVar = (xsv) obj2;
                wef wefVar = (wef) obj;
                if (lbrVar != lbr.BACKGROUND) {
                    return hspVar.a(xsvVar, lbrVar, wefVar);
                }
                if (hspVar.e.getAndSet(false)) {
                    return hspVar.a(xsvVar, lbrVar, wefVar);
                }
                return null;
            case 22:
                f0q f0qVar = (f0q) obj4;
                Function1 function13 = (Function1) obj3;
                h0q h0qVar = (h0q) obj2;
                Function2 function14 = (Function2) obj;
                if (f0qVar == null) {
                    function13.invoke(h0qVar.a);
                } else {
                    function14.invoke(f0qVar, h0qVar.a);
                }
                return Unit.a;
            case 23:
                dzp dzpVar = (dzp) obj4;
                Function0 function15 = (Function0) obj3;
                uhl uhlVar6 = (uhl) obj;
                if (((Boolean) ((uhl) obj2).getValue()).booleanValue()) {
                    dzpVar.H6(tyz.PermitInfoTab);
                    uhlVar6.setValue(Boolean.TRUE);
                } else {
                    function15.invoke();
                }
                return Unit.a;
            case 24:
                ln1.f0((to6) obj4, null, null, new qcm(obj3, obj2, obj, (Continuation) null, (byte) 28), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ozq ozqVar = (ozq) obj4;
                hqw hqwVar5 = (hqw) obj3;
                ozqVar.d((lzq) obj2);
                ozqVar.d((lzq) obj);
                hqwVar5.h(hqwVar5.g() + 1);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                waj.R(((sxq) obj4).a(), (Function1) obj3, (Function0) obj2, (Function1) obj);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                waj.R(((uxq) obj4).b, (Function1) obj3, (Function0) obj2, (Function1) obj);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Function1 function16 = (Function1) obj4;
                ovs ovsVar = (ovs) obj3;
                uhl uhlVar7 = (uhl) obj2;
                uhl uhlVar8 = (uhl) obj;
                ovs.Companion.getClass();
                ovsVar.getClass();
                int i6 = mvs.a[ovsVar.ordinal()];
                function16.invoke(iaj.h0(i6 == 1 || i6 == 2 || i6 == 3, (nnx) uhlVar7.getValue(), (smx) uhlVar8.getValue()));
                return Unit.a;
            default:
                dzc dzcVar = (dzc) obj4;
                c cVar = (c) obj3;
                Function0 function17 = (Function0) obj2;
                q3c q3cVar = (q3c) obj;
                if (dzcVar instanceof czc) {
                    int i7 = ((czc) dzcVar).a;
                    es0 es0Var = (es0) function17.invoke();
                    b6x b6xVar = cVar.d;
                    es0Var.getClass();
                    ewb ewbVar = (ewb) ((List) cVar.B.getValue()).get(i7);
                    e6x e6xVar = cVar.A;
                    do {
                        value = e6xVar.getValue();
                        ((Number) value).intValue();
                    } while (!e6xVar.k(value, Integer.valueOf(i7)));
                    b6xVar.getClass();
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value2 = e6xVar2.getValue();
                        exploreHeaderViewState = (ExploreHeaderViewState) b6xVar.U4();
                        exploreHeaderViewState.getClass();
                    } while (!e6xVar2.k(value2, ExploreHeaderViewState.c(exploreHeaderViewState, null, false, 0, false, false, 0.0f, false, a.c(ewbVar.a), ModuleDescriptor.MODULE_VERSION)));
                    x1v x1vVar = cVar.v;
                    String str12 = ewbVar.b;
                    ArrayList arrayList4 = ewbVar.c;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        arrayList5.add(((dwb) it.next()).a);
                    }
                    String str13 = ((ExploreHeaderViewState) b6xVar.d.b.getValue()).b;
                    w1v w1vVar = x1v.b;
                    x1vVar.getClass();
                    str12.getClass();
                    str13.getClass();
                    ofy ofyVar = x1vVar.a;
                    caz cazVar = x1v.c;
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).a(new tz0(new q5v(Long.valueOf(i7), str12, arrayList5, es0Var, Long.valueOf(str13.length()), str13)));
                        ofyVar.c(cazVar);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                    break;
                } else {
                    if (!(dzcVar instanceof bzc)) {
                        k530.a();
                        return null;
                    }
                    switch (hxs.a[((bzc) dzcVar).a.ordinal()]) {
                        case 1:
                            g1dVar = g1d.ALL;
                            break;
                        case 2:
                            g1dVar = g1d.DIFFICULTY;
                            break;
                        case 3:
                            g1dVar = g1d.LENGTH;
                            break;
                        case 4:
                            g1dVar = g1d.ELEVATION_GAIN;
                            break;
                        case 5:
                            g1dVar = g1d.ACTIVITY;
                            break;
                        case 6:
                            g1dVar = g1d.ATTRACTIONS;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    q3cVar.getClass();
                    g1dVar.getClass();
                    q3cVar.d.I4(new e43(q3cVar, z, g1dVar));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ f32(j39 j39Var, w5x w5xVar, w5x w5xVar2, hqw hqwVar) {
        this.b = (byte) 5;
        this.c = j39Var;
        this.f = w5xVar;
        this.e = w5xVar2;
        this.d = hqwVar;
    }

    public /* synthetic */ f32(ozq ozqVar, lzq lzqVar, lzq lzqVar2, hqw hqwVar) {
        this.b = (byte) 25;
        this.c = ozqVar;
        this.e = lzqVar;
        this.f = lzqVar2;
        this.d = hqwVar;
    }

    public /* synthetic */ f32(ExploreFragment exploreFragment, uhl uhlVar, uhl uhlVar2, w5x w5xVar) {
        this.b = (byte) 7;
        this.c = exploreFragment;
        this.f = uhlVar;
        this.d = uhlVar2;
        this.e = w5xVar;
    }

    public /* synthetic */ f32(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
