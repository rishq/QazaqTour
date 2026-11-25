package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g60 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g60(Object obj, Object obj2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.k;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new g60((i60) obj2, (m6t) obj, continuation, (byte) 0);
            case 1:
                return new g60((d21) obj2, (y3e) obj, continuation, (byte) 1);
            case 2:
                return new g60((e21) obj2, (y3e) obj, continuation, (byte) 2);
            case 3:
                return new g60((r91) obj2, (ejy) obj, continuation, (byte) 3);
            case 4:
                return new g60((ny1) obj2, (crb) obj, continuation, (byte) 4);
            case 5:
                return new g60((n83) obj2, (m83) obj, continuation, (byte) 5);
            case 6:
                return new g60((qt4) obj2, (String) obj, continuation, (byte) 6);
            case 7:
                return new g60((mq50) obj2, (String) obj, continuation, (byte) 7);
            case 8:
                return new g60((w25) obj2, (String) obj, continuation, (byte) 8);
            case 9:
                return new g60((ao6) obj2, (String) obj, continuation, (byte) 9);
            case 10:
                return new g60((ao6) obj2, (List) obj, continuation, (byte) 10);
            case 11:
                return new g60((uv6) obj2, (ji20) obj, continuation, (byte) 11);
            case 12:
                return new g60((xr7) obj2, (h40) obj, continuation, (byte) 12);
            case 13:
                return new g60((vu7) obj2, (List) obj, continuation, HttpConstants.CR);
            case 14:
                return new g60((ov7) obj2, (List) obj, continuation, (byte) 14);
            case 15:
                return new g60((dc8) obj2, (List) obj, continuation, (byte) 15);
            case 16:
                return new g60((j6b) obj2, (ggc) obj, continuation, (byte) 16);
            case 17:
                return new g60((arb) obj2, (rt60) obj, continuation, (byte) 17);
            case 18:
                return new g60((mq50) obj2, (ywb) obj, continuation, (byte) 18);
            case 19:
                return new g60((anc) obj2, (String) obj, continuation, (byte) 19);
            case 20:
                return new g60((jsd) obj2, (String) obj, continuation, (byte) 20);
            case 21:
                return new g60((jsd) obj2, (vie) obj, continuation, (byte) 21);
            case 22:
                return new g60((wde) obj2, (Function1) obj, continuation, (byte) 22);
            case 23:
                return new g60((wde) obj2, (String) obj, continuation, (byte) 23);
            case 24:
                return new g60((p9b) obj2, (j2t) obj, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new g60((fwe) obj2, (String) obj, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new g60((auf) obj2, (qsf) obj, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new g60((wph) obj2, (jda) obj, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new g60((gvi) obj2, (nri) obj, continuation, (byte) 28);
            default:
                return new g60((khc) obj2, (obk) obj, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                break;
        }
        return ((g60) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [gxb] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v35 */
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
        p91 p91Var;
        wha whaVar;
        List list;
        lj1 lj1Var;
        byte b = this.h;
        byte b2 = 0;
        byte b3 = 2;
        Object obj2 = this.k;
        Object obj3 = this.j;
        byte b4 = 1;
        ?? r9 = 0;
        switch (b) {
            case 0:
                i60 i60Var = (i60) obj3;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    tfj.b(((ofy) i60Var.i).a(), "QazaqTourReactiveAuthenticator", "[Reactive Authentication] - Reactive auth refresh succeeded", luv.b(pfj.a), 4);
                    this.i = true;
                    if (((ir1) ((v2y) i60Var.k).getValue()).c((m6t) obj2, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((AtomicInteger) i60Var.l).set(0);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    d21 d21Var = (d21) obj3;
                    u11 u11Var = new u11(d21Var, b2);
                    p1 p1Var = new p1((y3e) obj2, d21Var, r9, b4);
                    this.i = true;
                    if (p45.Z(this, u11Var, p1Var) == vo6Var2) {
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
                e21 e21Var = (e21) obj3;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    s11 s11Var = new s11(e21Var, b4);
                    p1 p1Var2 = new p1((y3e) obj2, e21Var, r9, b3);
                    this.i = true;
                    if (j62.Q(this, s11Var, p1Var2) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Object objA = e21Var.d().a(e21Var.e());
                if (objA != null) {
                    if (Math.abs(e21Var.e() - e21Var.d().e(objA)) < 0.5f && ((Boolean) e21Var.a.invoke(objA)).booleanValue()) {
                        ((nqw) e21Var.h).setValue(objA);
                        ((nqw) e21Var.g).setValue(objA);
                    }
                }
                return Unit.a;
            case 3:
                r91 r91Var = (r91) obj3;
                vqw vqwVar = r91Var.e;
                View view = r91Var.a;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                byte b5 = 5;
                try {
                    if (!z4) {
                        hzg.W(obj);
                        q91 q91Var = new q91();
                        ejy ejyVar = (ejy) obj2;
                        p91 p91Var2 = new p91(q91Var, new n91(r91Var, ejyVar, b2), new n91(r91Var, ejyVar, b4), view);
                        Function1 function1 = r91Var.b;
                        if (function1 != null && (p91Var = (p91) function1.invoke(p91Var2)) != null) {
                            p91Var2 = p91Var;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                            h1 h1Var = r91Var.i;
                            if (h1Var == null) {
                                h1Var = new h1(r91Var, p91Var2, q91Var, b3);
                                r91Var.i = h1Var;
                            }
                            view.post(h1Var);
                        } else {
                            ActionMode actionModeStartActionMode = view.startActionMode(new ucd(p91Var2), 1);
                            if (actionModeStartActionMode == null) {
                                return Unit.a;
                            }
                            r91Var.h = actionModeStartActionMode;
                        }
                        this.i = true;
                        Object objReceive = q91Var.a.receive(this);
                        if (objReceive != vo6Var4) {
                            objReceive = Unit.a;
                        }
                        if (objReceive == vo6Var4) {
                            return vo6Var4;
                        }
                    } else {
                        if (!z4) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    vqwVar.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable a7Var = r91Var.j;
                        if (a7Var == null) {
                            a7Var = new a7(r91Var, b5);
                            r91Var.j = a7Var;
                        }
                        view.post(a7Var);
                    } else {
                        ActionMode actionMode = r91Var.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    h1 h1Var2 = r91Var.i;
                    if (h1Var2 != null) {
                        view.removeCallbacks(h1Var2);
                    }
                    r91Var.h = null;
                    return Unit.a;
                } catch (Throwable th) {
                    vqwVar.a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable a7Var2 = r91Var.j;
                        if (a7Var2 == null) {
                            a7Var2 = new a7(r91Var, b5);
                            r91Var.j = a7Var2;
                        }
                        view.post(a7Var2);
                    } else {
                        ActionMode actionMode2 = r91Var.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    h1 h1Var3 = r91Var.i;
                    if (h1Var3 != null) {
                        view.removeCallbacks(h1Var3);
                    }
                    r91Var.h = null;
                    throw th;
                }
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA2 = ((ny1) obj3).a.a((crb) obj2, this);
                    return objA2 == vo6Var5 ? vo6Var5 : objA2;
                }
                if (z5) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                m83 m83Var = (m83) obj2;
                uhl uhlVar = ((n83) obj3).c;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                try {
                    if (!z6) {
                        hzg.W(obj);
                        ((nqw) uhlVar).setValue(m83Var);
                        this.i = true;
                        Object objReceive2 = m83Var.b.receive(this);
                        if (objReceive2 != vo6Var6) {
                            objReceive2 = Unit.a;
                        }
                        if (objReceive2 == vo6Var6) {
                            return vo6Var6;
                        }
                    } else {
                        if (!z6) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    ((nqw) uhlVar).setValue(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    ((nqw) uhlVar).setValue(null);
                    throw th2;
                }
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    this.i = true;
                    Object objD = ((qt4) obj3).b.d((String) obj2, this);
                    return objD == vo6Var7 ? vo6Var7 : objD;
                }
                if (z7) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    this.i = true;
                    Object objB = ((ow4) ((mq50) obj3).c).b((String) obj2, this);
                    return objB == vo6Var8 ? vo6Var8 : objB;
                }
                if (z8) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.i = true;
                    Object commentsPageByUrl = ((w25) obj3).a.getCommentsPageByUrl((String) obj2, this);
                    return commentsPageByUrl == vo6Var9 ? vo6Var9 : commentsPageByUrl;
                }
                if (z9) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                rca rcaVar = ((ao6) obj3).b;
                stv stvVar = new stv((String) obj2);
                this.i = true;
                Object objA3 = rcaVar.a(stvVar, this);
                return objA3 == vo6Var10 ? vo6Var10 : objA3;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (z11) {
                    if (z11) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                rca rcaVar2 = ((ao6) obj3).b;
                List list2 = (List) obj2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((do6) it.next()).getApiValue());
                }
                wf10 wf10Var = new wf10(arrayList);
                this.i = true;
                Object objC = rcaVar2.c(wf10Var, this);
                return objC == vo6Var11 ? vo6Var11 : objC;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (z12) {
                    if (z12) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tpv tpvVar = ((uv6) obj3).a;
                int i = vv6.a[((ji20) obj2).ordinal()];
                if (i == 1) {
                    whaVar = wha.Guide;
                } else if (i == 2) {
                    whaVar = wha.Map;
                } else {
                    if (i != 3) {
                        k530.a();
                        return null;
                    }
                    whaVar = wha.Review;
                }
                xha xhaVar = new xha(whaVar);
                this.i = true;
                Object objB2 = tpvVar.b(xhaVar, this);
                return objB2 == vo6Var12 ? vo6Var12 : objB2;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xr7 xr7Var = (xr7) obj3;
                aov aovVar = xr7Var.e;
                fn3 fn3Var = xr7Var.a;
                long j = ((h40) obj2).a;
                ri1 ri1Var = ri1.a;
                Context context = fn3Var.b;
                ri1Var.getClass();
                oeg oegVar = new oeg(ri1.a(context), d6e.j(j, "maps/", "/photos/carousel"), beg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, Boolean.FALSE, null, null, null, null, null, 64992);
                this.i = true;
                Object objA4 = aovVar.a(oegVar.p, this);
                return objA4 == vo6Var13 ? vo6Var13 : objA4;
            case 13:
                vu7 vu7Var = (vu7) obj3;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (z14) {
                    if (z14) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                List list3 = (List) obj2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new y1u((String) it2.next()));
                }
                c2u c2uVar = new c2u(a.c(new b2u(arrayList2)));
                bov bovVar = vu7Var.a;
                this.i = true;
                Object objF = bovVar.f(c2uVar, this);
                return objF == vo6Var14 ? vo6Var14 : objF;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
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
                bov bovVar2 = ((ov7) obj3).e;
                List list4 = (List) obj2;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new n4u(vzd.m((cuq) it3.next())));
                }
                s4u s4uVar = new s4u(a.c(new r4u(arrayList3)));
                this.i = true;
                Object objK = bovVar2.k(s4uVar, this);
                return objK == vo6Var15 ? vo6Var15 : objK;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    dc8 dc8Var = (dc8) obj3;
                    this.i = true;
                    dc8Var.getClass();
                    if (dc8.D(dc8Var, (List) obj2, this) == vo6Var16) {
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
                    this.i = true;
                    if (((j6b) obj3).c((ggc) obj2, this) == vo6Var17) {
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
                if (z18) {
                    if (z18) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                crb crbVarA = nrb.a(arb.a((arb) obj3, null, null, luv.b(zqb.Summary), null, 16319));
                lda ldaVar = (lda) ((rt60) obj2).b;
                this.i = true;
                Object objA5 = ldaVar.a(crbVarA, this);
                return objA5 == vo6Var18 ? vo6Var18 : objA5;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (z19) {
                    if (z19) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                mda mdaVar = (mda) ((mq50) obj3).c;
                ywb ywbVar = (ywb) obj2;
                List list5 = ixb.a;
                ywbVar.getClass();
                String str = ywbVar.a;
                xwb xwbVar = ywbVar.b;
                ?? gxbVar = xwbVar != null ? new gxb(new exb(xwbVar.a, xwbVar.b)) : 0;
                List list6 = ywbVar.c;
                boolean z20 = ywbVar.d;
                List list7 = ixb.c;
                if (z20) {
                    list = list7;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : list7) {
                        if (!Intrinsics.f((String) obj4, "curated_lists")) {
                            arrayList4.add(obj4);
                        }
                    }
                    list = arrayList4;
                }
                hxb hxbVar = new hxb(str, gxbVar, list6, list, ixb.a, ixb.b, ywbVar.e);
                this.i = true;
                Object objA6 = mdaVar.a(hxbVar, this);
                return objA6 == vo6Var19 ? vo6Var19 : objA6;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    this.i = true;
                    Object objDeleteCommentByUrl = ((coc) ((anc) obj3).c).deleteCommentByUrl((String) obj2, this);
                    return objDeleteCommentByUrl == vo6Var20 ? vo6Var20 : objDeleteCommentByUrl;
                }
                if (z21) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (z22) {
                    if (z22) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xov xovVar = ((jsd) obj3).a;
                vda vdaVar = new vda((String) obj2);
                this.i = true;
                Object objA7 = xovVar.a(vdaVar, this);
                return objA7 == vo6Var21 ? vo6Var21 : objA7;
            case 21:
                vie vieVar = (vie) obj2;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (z23) {
                    if (z23) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xov xovVar2 = ((jsd) obj3).a;
                Float f = vieVar != null ? new Float((float) vieVar.b) : null;
                Float f2 = vieVar != null ? new Float((float) vieVar.c) : null;
                this.i = true;
                Object objB3 = xovVar2.b("2026-09-15", f, f2, this);
                return objB3 == vo6Var22 ? vo6Var22 : objB3;
            case 22:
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
                wde wdeVar = (wde) obj3;
                if (!wdeVar.c.a.k.t()) {
                    tfj.b(wdeVar.e.a(), "GarminDataRepositoryImpl", "Attempting to set/remove garmin token when not logged in to QazaqTour", null, 12);
                    k530.f("User not logged in");
                    return null;
                }
                Unit unit = Unit.a;
                this.i = true;
                Object objInvoke = ((Function1) obj2).invoke(this);
                return objInvoke == vo6Var23 ? vo6Var23 : objInvoke;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA8 = ((wde) obj3).f.a((String) obj2, this);
                    return objA8 == vo6Var24 ? vo6Var24 : objA8;
                }
                if (z25) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                j2t j2tVar = (j2t) obj2;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (z26) {
                    if (z26) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                wla wlaVar = (wla) ((p9b) obj3).c;
                i2t i2tVar = j2tVar.a;
                i2tVar.getClass();
                int i2 = k2t.d[i2tVar.ordinal()];
                if (i2 == 1) {
                    lj1Var = lj1.Retention30;
                } else {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    lj1Var = lj1.Rei;
                }
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                egh eghVarSerializer = lj1.Companion.serializer();
                eghVarSerializer.getClass();
                String strK = l9h.h(e9j.U(t8hVar, lj1Var, eghVarSerializer)).k();
                jj1 jj1VarX = qri.X(j2tVar.b);
                egh eghVarSerializer2 = jj1.Companion.serializer();
                eghVarSerializer2.getClass();
                String strK2 = l9h.h(e9j.U(t8hVar, jj1VarX, eghVarSerializer2)).k();
                this.i = true;
                Object objA9 = wlaVar.a(strK, strK2, this);
                return objA9 == vo6Var25 ? vo6Var25 : objA9;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA10 = ((fwe) obj3).a.a((String) obj2, this);
                    return objA10 == vo6Var26 ? vo6Var26 : objA10;
                }
                if (z27) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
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
                zca zcaVar = ((auf) obj3).a;
                khu khuVarG = auf.g((qsf) obj2);
                this.i = true;
                Object objB4 = zcaVar.b(khuVarG, this);
                return objB4 == vo6Var27 ? vo6Var27 : objB4;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    this.i = true;
                    Object objA11 = ((wph) obj3).c.a((jda) obj2, this);
                    return objA11 == vo6Var28 ? vo6Var28 : objA11;
                }
                if (z29) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    this.i = true;
                    Object objC2 = ((gvi) obj3).a.c((nri) obj2, this);
                    return objC2 == vo6Var29 ? vo6Var29 : objC2;
                }
                if (z30) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    this.i = true;
                    if (((khc) obj3).a((obk) obj2, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
