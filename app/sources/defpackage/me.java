package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.engine.BaseApplicationResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class me implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ me(o7l o7lVar, uhl uhlVar, gh5 gh5Var) {
        this.b = (byte) 9;
        this.c = o7lVar;
        this.d = uhlVar;
        this.e = gh5Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        gh5 gh5VarK;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        byte b2 = 2;
        byte b3 = 1;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                z0v.a((ne) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                ((s2l) obj5).o((ks) obj3, (o7l) obj4, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 2:
                ook ookVar = (ook) obj4;
                c8v c8vVar = (c8v) obj;
                c8vVar.getClass();
                jdq jdqVar = (jdq) ((LinkedHashMap) obj5).get(new u5w(c8vVar.a, (f8v) obj2, ((d7w) obj3).a));
                return new fp9(jdqVar != null ? ookVar.p0(jdqVar.c) : 0.0f);
            case 3:
                ((Integer) obj2).getClass();
                u8o.a((Function0) obj3, (Function2) obj5, (zi00) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                u8o.s((tfg) obj5, (Set) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                fos.b((ex) obj5, (cpy) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                Function2 function2 = (Function2) obj5;
                Function2 function3 = (Function2) obj3;
                gh5 gh5Var = (gh5) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iQ0 = al6.q0(wceVar);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar, iQ0, wa1Var);
                    }
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    gh5 gh5VarK2 = null;
                    if (function2 == null) {
                        wceVar.F0(-97968969);
                        wceVar.w(false);
                        gh5VarK = null;
                    } else {
                        wceVar.F0(-97968968);
                        gh5VarK = szr.K(1737550099, wceVar, new vx(function2, z ? (byte) 1 : (byte) 0));
                        wceVar.w(false);
                    }
                    if (function3 == null) {
                        wceVar.F0(-97547524);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-97547523);
                        gh5VarK2 = szr.K(1265552690, wceVar, new vx(function3, b3));
                        wceVar.w(false);
                    }
                    zx.a(gh5VarK, gh5VarK2, wceVar, 6);
                    hza.i(0, gh5Var, wceVar, true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 7:
                String str = (String) obj5;
                uhl uhlVar = (uhl) obj3;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gjk gjkVar = gjk.g;
                    woy woyVarH = dpy.h(str);
                    mx8 mx8Var = zfx.a;
                    o29 o29Var = o29.d;
                    uiy uiyVar = uiy.Size100;
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                    viy viyVar = viy.Size100;
                    boolean zH = wceVar2.h(uhlVar);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new k9(uhlVar, (byte) 5);
                        wceVar2.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    boolean zH2 = wceVar2.h(function1);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new de(function1, b2);
                        wceVar2.R0(objO1);
                    }
                    gjkVar.T0(woyVarH, bpyVar, zBooleanValue, function0, uiyVar, viyVar, null, o29Var, null, null, 2, (Function2) objO1, wceVar2, 221184, 832);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                ((z90) obj5).c((Set) obj3, (Function1) obj4, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 9:
                o7l o7lVar = (o7l) obj4;
                uhl uhlVar2 = (uhl) obj5;
                gh5 gh5Var2 = (gh5) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new vf(uhlVar2, b2);
                        wceVar3.R0(objO2);
                    }
                    o7l o7lVarF2 = eo1.F(o7lVar, (Function1) objO2);
                    mok mokVarC = rj3.c(jy9.c, true);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP2 = wceVar3.p();
                    o7l o7lVarF3 = e78.F(wceVar3, o7lVarF2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP2, ik5.f);
                    h7z.f(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF3, ik5.d);
                    hza.i(0, gh5Var2, wceVar3, true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((e0t) obj5).y((vie) obj3, (x6d) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                j62.f((tmq) obj5, (String) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                zi3.h((k4l) obj5, (o7l) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                d0f.c((b32) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                return BaseApplicationResponse.commitHeaders$lambda$3((zks) obj5, (OutgoingContent) obj3, (BaseApplicationResponse) obj4, (String) obj, (List) obj2);
            case 15:
                Function2 function4 = (Function2) obj5;
                ca10 ca10Var = (ca10) obj3;
                uhl uhlVar3 = (uhl) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Enable");
                    boolean zH3 = wceVar4.h(function4) | wceVar4.h(ca10Var);
                    Object objO3 = wceVar4.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new ga(function4, ca10Var, uhlVar3, (byte) 10);
                        wceVar4.R0(objO3);
                    }
                    jy9Var.E(apyVar, null, (Function0) objO3, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                fos.d((tfg) obj5, (Function2) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                aa4.a((String) obj5, (h94) obj3, (y3e) obj4, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                xd4.e((String) obj5, (String) obj3, (pyw) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                cd2.h((tg4) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) obj5;
                w5x w5xVar = (w5x) obj3;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    tb20.d(new bpy(R.string.community_feed_title), !((c55) communityFeedPagesFragment.t.getValue()).e.a(), null, null, szr.K(2143059156, wceVar5, new pk(communityFeedPagesFragment, w5xVar, w5xVar2, (byte) 7)), wceVar5, 24576, 12);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                oie.a((x8g) obj5, (lge) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                psg.d((ip5) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                u84.h((String) obj5, (o7l) obj4, (dp6) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                ml6.l((hs6) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                c0f.f((qx6) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(385));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                d0f.f((ay6) obj5, (uad) obj3, (o7l) obj4, (rk5) obj, p45.i0(65));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                int i = CustomRouteDetailsActivity.z;
                ((CustomRouteDetailsActivity) obj5).u((pa7) obj3, (t77) obj4, (rk5) obj, p45.i0(65));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                int i2 = CustomRouteDetailsActivity.z;
                ((CustomRouteDetailsActivity) obj5).s((ra7) obj3, (t77) obj4, (rk5) obj, p45.i0(65));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                fos.g((p87) obj5, (o7l) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ me(byte b, int i, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.d = obj;
        this.c = o7lVar;
        this.e = obj2;
    }

    public /* synthetic */ me(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    public /* synthetic */ me(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    public /* synthetic */ me(Function0 function0, Function2 function2, zi00 zi00Var, int i) {
        this.b = (byte) 3;
        this.e = function0;
        this.d = function2;
        this.c = zi00Var;
    }
}
