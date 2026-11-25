package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmq(ucb ucbVar, Continuation continuation, ihm ihmVar, m7t m7tVar) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = ucbVar;
        this.k = ihmVar;
        this.l = m7tVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                gmq gmqVar = new gmq((hmq) obj2, continuation, (byte) 0);
                gmqVar.k = obj;
                return gmqVar;
            case 1:
                return new gmq(this.k, obj2, continuation, (byte) 1);
            case 2:
                return new gmq((ucb) this.j, continuation, (ihm) this.k, (m7t) obj2);
            case 3:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 3);
            case 4:
                gmq gmqVar2 = new gmq(this.j, false, obj2, continuation, (byte) 4);
                gmqVar2.k = obj;
                return gmqVar2;
            case 5:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 5);
            case 6:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 7);
            case 8:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 8);
            case 9:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 9);
            case 10:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 10);
            case 11:
                gmq gmqVar3 = new gmq(this.j, false, obj2, continuation, (byte) 11);
                gmqVar3.k = obj;
                return gmqVar3;
            case 12:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 12);
            case 13:
                return new gmq((m7i) this.j, (RecordingDetailFragment) this.k, (uhl) obj2, continuation, HttpConstants.CR);
            case 14:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 14);
            case 15:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 15);
            case 16:
                gmq gmqVar4 = new gmq(this.j, false, obj2, continuation, (byte) 16);
                gmqVar4.k = obj;
                return gmqVar4;
            case 17:
                gmq gmqVar5 = new gmq(this.j, false, obj2, continuation, (byte) 17);
                gmqVar5.k = obj;
                return gmqVar5;
            case 18:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 18);
            case 19:
                gmq gmqVar6 = new gmq(this.j, false, obj2, continuation, (byte) 19);
                gmqVar6.k = obj;
                return gmqVar6;
            case 20:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 20);
            case 21:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 21);
            case 22:
                gmq gmqVar7 = new gmq((c0u) obj2, continuation, (byte) 22);
                gmqVar7.k = obj;
                return gmqVar7;
            case 23:
                gmq gmqVar8 = new gmq(this.j, false, obj2, continuation, (byte) 23);
                gmqVar8.k = obj;
                return gmqVar8;
            case 24:
                return new gmq(this.j, this.k, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gmq gmqVar9 = new gmq(this.j, false, obj2, continuation, (byte) 25);
                gmqVar9.k = obj;
                return gmqVar9;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gmq gmqVar10 = new gmq(this.j, false, obj2, continuation, (byte) 26);
                gmqVar10.k = obj;
                return gmqVar10;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new gmq(this.k, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gmq gmqVar11 = new gmq(this.j, false, obj2, continuation, (byte) 28);
                gmqVar11.k = obj;
                return gmqVar11;
            default:
                gmq gmqVar12 = new gmq(this.j, false, obj2, continuation, (byte) 29);
                gmqVar12.k = obj;
                return gmqVar12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((gmq) create((xpq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((gmq) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((gmq) create((un00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((gmq) create((f0u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((gmq) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((gmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((gmq) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((gmq) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        els elsVar;
        Object fctVar;
        Object value;
        y2r y2rVarD;
        Object objB;
        Object value2;
        Object value3;
        Object objO;
        Object value4;
        Object fctVar2;
        Object fctVar3;
        Object connectionStatusesForUserByIds;
        fe5 fe5Var;
        Object objInvoke;
        fe5 fe5Var2;
        Throwable th;
        Object fctVar4;
        Object objT;
        e6x e6xVar;
        gmq gmqVar = this;
        byte b = gmqVar.h;
        byte b2 = 10;
        byte b3 = 2;
        Object obj2 = gmqVar.l;
        byte b4 = 1;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        switch (b) {
            case 0:
                hmq hmqVar = (hmq) obj2;
                xpq xpqVar = (xpq) gmqVar.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z6 = gmqVar.i;
                if (z6) {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ilq ilqVar = (ilq) gmqVar.j;
                    hzg.W(obj);
                    return ilqVar;
                }
                hzg.W(obj);
                ilq ilqVarA = xpqVar.a(hmqVar.g);
                dl dlVar = hmqVar.j;
                List listC = a.c(ilqVarA);
                gmqVar.k = null;
                gmqVar.j = ilqVarA;
                gmqVar.i = true;
                return dlVar.E(listC, gmqVar) == vo6Var ? vo6Var : ilqVarA;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = gmqVar.i;
                if (!z7) {
                    hzg.W(obj);
                    els elsVar2 = (els) gmqVar.k;
                    gmqVar.j = elsVar2;
                    gmqVar.i = true;
                    objA = ((fvq) obj2).a(gmqVar);
                    if (objA == vo6Var2) {
                        return vo6Var2;
                    }
                    elsVar = elsVar2;
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    elsVar = (els) gmqVar.j;
                    hzg.W(obj);
                    objA = obj;
                }
                elsVar.b = objA;
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = gmqVar.i;
                if (!z8) {
                    hzg.W(obj);
                    ucb ucbVar = (ucb) gmqVar.j;
                    n4l n4lVar = new n4l((Continuation) (z ? 1 : 0), gmqVar.k, obj2, (byte) 14);
                    gmqVar.i = true;
                    if (uq50.r(ucbVar, n4lVar, gmqVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                Long l = (Long) obj2;
                z6r z6rVar = (z6r) gmqVar.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = gmqVar.i;
                if (!z9) {
                    hzg.W(obj);
                    x7r x7rVar = (x7r) z6rVar.h.getValue();
                    PrivacyPreferenceType privacyPreferenceType = x7rVar.a;
                    com.alltrails.alltrails.community.service.privacy.a aVar = x7rVar.b;
                    if (((t7r) gmqVar.k) == t7r.Save) {
                        gmqVar.i = true;
                        if (z6rVar.D6(privacyPreferenceType, aVar, l, gmqVar) == vo6Var4) {
                            return vo6Var4;
                        }
                    } else {
                        cl20 cl20Var = z6rVar.k;
                        x6r x6rVar = z6rVar.c;
                        cl20Var.b(new t6r(new r6r(z6rVar.j, aVar, privacyPreferenceType), x6rVar.g, x6rVar.h, x6rVar.i, l));
                        Unit unit = Unit.a;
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
                m9r m9rVar = (m9r) gmqVar.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = gmqVar.i;
                try {
                    if (!z10) {
                        hzg.W(obj);
                        com.alltrails.alltrails.community.service.privacy.a aVar2 = (com.alltrails.alltrails.community.service.privacy.a) obj2;
                        ect ectVar = gct.c;
                        z420 z420Var = m9rVar.d;
                        gmqVar.k = null;
                        gmqVar.i = true;
                        Object objK0 = ln1.K0(z420Var.C, new y420(z420Var, aVar2, null), gmqVar);
                        if ((objK0 == vo6Var5 ? objK0 : Unit.a) == vo6Var5) {
                            return vo6Var5;
                        }
                    } else {
                        if (!z10) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th2) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th2);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null && (thB instanceof CancellationException)) {
                    throw thB;
                }
                Throwable thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.h(m9rVar.g.a(), "PrivacySettingsViewModel", "Problem applying waypoints privacy to existing", thB2, null, null, 24);
                    e6x e6xVar2 = m9rVar.o;
                    Boolean bool = Boolean.TRUE;
                    e6xVar2.getClass();
                    e6xVar2.m(null, bool);
                }
                return Unit.a;
            case 5:
                h0p h0pVar = (h0p) gmqVar.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = gmqVar.i;
                if (!z11) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new bg(h0pVar, b2));
                    pm pmVar = new pm((Object) h0pVar, gmqVar.k, obj2, (byte) 29);
                    gmqVar.i = true;
                    if (cguVarN0.collect(pmVar, gmqVar) == vo6Var6) {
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
                crr crrVar = (crr) gmqVar.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = gmqVar.i;
                if (!z12) {
                    hzg.W(obj);
                    zt9 zt9Var = crrVar.c;
                    w5a w5aVar = (w5a) gmqVar.k;
                    gmqVar.i = true;
                    if (zt9Var.y(w5aVar, gmqVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                crrVar.a.i((Activity) obj2, wi10.INSTANCE, new kqv((byte) 20));
                return Unit.a;
            case 7:
                krr krrVar = (krr) gmqVar.j;
                String str = (String) obj2;
                String str2 = (String) gmqVar.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = gmqVar.i;
                if (!z13) {
                    hzg.W(obj);
                    e6x e6xVar3 = krrVar.f;
                    do {
                        value = e6xVar3.getValue();
                    } while (!e6xVar3.k(value, lrr.a((lrr) value, null, false, null, true, false, null, null, null, 151)));
                    if (StringsKt.T(str2)) {
                        y2r.Companion.getClass();
                        y2rVarD = o2r.d(str);
                    } else if (StringsKt.L(str2, "freetrial", false)) {
                        y2r.Companion.getClass();
                        str.getClass();
                        y2rVarD = new u2r(str, str2);
                    } else if (x9j.w(str2, new CharSequence[]{"introprice", "retention", "discount"})) {
                        y2r.Companion.getClass();
                        y2rVarD = o2r.a(str, str2, null);
                    } else {
                        y2r.Companion.getClass();
                        y2rVarD = o2r.d(str);
                    }
                    xmx xmxVar = krrVar.c;
                    gmqVar.i = true;
                    objB = xmxVar.b(y2rVarD, gmqVar);
                    if (objB == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = ((gct) obj).b;
                }
                ect ectVar4 = gct.c;
                y20 y20Var = (y20) (objB instanceof fct ? null : objB);
                e6x e6xVar4 = krrVar.f;
                do {
                    value2 = e6xVar4.getValue();
                } while (!e6xVar4.k(value2, lrr.a((lrr) value2, null, false, y20Var, false, false, null, null, null, 243)));
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = gmqVar.i;
                if (!z14) {
                    hzg.W(obj);
                    gmqVar.i = true;
                    if (((zrr) gmqVar.j).c.c((y2r) ((dgn) gmqVar.k).c, (djx) obj2, gmqVar) == vo6Var9) {
                        return vo6Var9;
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
                boolean z15 = gmqVar.i;
                if (!z15) {
                    hzg.W(obj);
                    mgq mgqVar = ((zrr) gmqVar.j).c;
                    String str3 = (String) gmqVar.k;
                    y2r y2rVar = (y2r) ((dgn) obj2).c;
                    gmqVar.i = true;
                    if (mgqVar.m(str3, y2rVar, gmqVar) == vo6Var10) {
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
                boolean z16 = gmqVar.i;
                if (!z16) {
                    hzg.W(obj);
                    vu9 vu9Var = wu9.c;
                    long jH0 = bb20.H0(((Long) gmqVar.j).longValue(), cv9.MILLISECONDS);
                    gmqVar.i = true;
                    if (cn1.J(jH0, gmqVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function2) ((uhl) gmqVar.k).getValue()).invoke((String) obj2, Boolean.FALSE);
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = gmqVar.i;
                if (!z17) {
                    hzg.W(obj);
                    to6 to6Var = (to6) gmqVar.k;
                    gmqVar.i = true;
                    if (((l6s) gmqVar.j).invoke(to6Var, (lal) obj2, gmqVar) == vo6Var12) {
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
                boolean z18 = gmqVar.i;
                if (!z18) {
                    hzg.W(obj);
                    gmqVar.i = true;
                    Object objM = ((r7s) gmqVar.j).m((e7s) gmqVar.k, (un2) obj2, gmqVar);
                    return objM == vo6Var13 ? vo6Var13 : objM;
                }
                if (z18) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = gmqVar.i;
                if (!z19) {
                    hzg.W(obj);
                    m7i m7iVar = (m7i) gmqVar.j;
                    k7i k7iVar = k7i.STARTED;
                    riq riqVar = new riq(gmqVar.k, obj2, (Continuation) (z2 ? 1 : 0), HttpConstants.CR);
                    gmqVar.i = true;
                    if (e78.P(m7iVar, k7iVar, riqVar, gmqVar) == vo6Var14) {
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
                s5t s5tVar = (s5t) gmqVar.j;
                spu spuVar = s5tVar.c;
                e6x e6xVar5 = s5tVar.e;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = gmqVar.i;
                if (!z20) {
                    hzg.W(obj);
                    do {
                        value3 = e6xVar5.getValue();
                    } while (!e6xVar5.k(value3, w5t.a));
                    zxm zxmVar = s5tVar.d;
                    spuVar.getClass();
                    xy9 xy9Var = (xy9) spuVar.b.h("REPORT_TYPE");
                    if (xy9Var == null) {
                        xy9Var = xy9.TRAIL;
                    }
                    String type = xy9Var.getType();
                    spuVar.getClass();
                    Long l2 = (Long) spuVar.b.h("REMOTE_ID");
                    String strValueOf = String.valueOf(l2 != null ? l2.longValue() : 0L);
                    bz9.REPORT.getType();
                    String str4 = (String) gmqVar.k;
                    List list = (List) obj2;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((q5t) it.next()).getId());
                    }
                    gmqVar.i = true;
                    objO = zxmVar.o(type, strValueOf, str4, arrayList, gmqVar);
                    if (objO == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                o5t o5tVar = (o5t) objO;
                do {
                    value4 = e6xVar5.getValue();
                } while (!e6xVar5.k(value4, o5tVar instanceof n5t ? new t5t(true) : u5t.a));
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = gmqVar.i;
                if (!z21) {
                    hzg.W(obj);
                    if (((r3c) gmqVar.j).f) {
                        e1i e1iVar = (e1i) gmqVar.k;
                        gmqVar.i = true;
                        fzq fzqVar = e1i.y;
                        Object objF = e1iVar.f(0, 0, gmqVar);
                        if (objF != vo6Var16) {
                            objF = Unit.a;
                        }
                        if (objF == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                    return Unit.a;
                }
                if (!z21) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((Function0) obj2).invoke();
                return Unit.a;
            case 16:
                add addVar = (add) gmqVar.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = gmqVar.i;
                try {
                    if (z22 == 0) {
                        hzg.W(obj);
                        ir5 ir5Var = (ir5) gmqVar.j;
                        Function1 function1 = (Function1) obj2;
                        ect ectVar5 = gct.c;
                        gmqVar.k = null;
                        gmqVar.i = true;
                        try {
                            gmqVar = this;
                            if (ir5Var.o(addVar, 5000L, 1.0d, function1, this) == vo6Var17) {
                                return vo6Var17;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            gmqVar = this;
                            ect ectVar6 = gct.c;
                            fctVar2 = new fct(th);
                        }
                    } else {
                        if (z22 != 1 && z22 != 2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar2 = Unit.a;
                    ect ectVar7 = gct.c;
                    break;
                } catch (Throwable th4) {
                    th = th4;
                }
                Throwable thB3 = gct.b(fctVar2);
                if (thB3 == null) {
                } else {
                    if (!(thB3 instanceof TimeoutCancellationException)) {
                        throw thB3;
                    }
                    cn3.y(gmqVar.getContext(), null);
                }
                return Unit.a;
            case 17:
                tgt tgtVar = (tgt) obj2;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = gmqVar.i;
                try {
                    if (!z23) {
                        hzg.W(obj);
                        ArrayList arrayList2 = (ArrayList) gmqVar.j;
                        ect ectVar8 = gct.c;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            wq10 user = ((fet) it2.next()).getUser();
                            Long l3 = user != null ? new Long(user.getRemoteId()) : null;
                            if (l3 != null) {
                                arrayList3.add(l3);
                            }
                        }
                        p56 p56Var = tgtVar.a;
                        long jP = tgtVar.c.k.p();
                        int size = arrayList3.size();
                        gmqVar.k = null;
                        gmqVar.i = true;
                        connectionStatusesForUserByIds = p56Var.getConnectionStatusesForUserByIds(jP, arrayList3, size, gmqVar);
                        if (connectionStatusesForUserByIds == vo6Var18) {
                            return vo6Var18;
                        }
                    } else {
                        if (!z23) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        connectionStatusesForUserByIds = obj;
                    }
                    fctVar3 = (e56) connectionStatusesForUserByIds;
                    ect ectVar9 = gct.c;
                    break;
                } catch (Throwable th5) {
                    ect ectVar10 = gct.c;
                    fctVar3 = new fct(th5);
                }
                Throwable thB4 = gct.b(fctVar3);
                if (thB4 == null) {
                    tgtVar.b.b(((e56) fctVar3).getConnections());
                } else {
                    y.b("ReviewConnectionStatusWorker", "Problem fetching user connection statuses for Trail Reviews", thB4);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = gmqVar.i;
                if (!z24) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) gmqVar.j;
                    k7i k7iVar2 = k7i.STARTED;
                    g5t g5tVar = new g5t(gmqVar.k, obj2, (Continuation) (z3 ? 1 : 0), (byte) 7);
                    gmqVar.i = true;
                    if (e78.Q(l8iVar, k7iVar2, g5tVar, gmqVar) == vo6Var19) {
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
                boolean z25 = gmqVar.i;
                if (z25) {
                    if (z25) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                un00 un00Var = (un00) gmqVar.k;
                String str5 = (String) gmqVar.j;
                ucr ucrVar = new ucr((hvt) obj2, (byte) 28);
                gmqVar.i = true;
                Object objB2 = un00Var.b(str5, ucrVar, gmqVar);
                return objB2 == vo6Var20 ? vo6Var20 : objB2;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = gmqVar.i;
                if (z26) {
                    if (z26) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                bvt bvtVar = (bvt) gmqVar.j;
                gmq gmqVar2 = new gmq(gmqVar.k, false, obj2, (Continuation) null, (byte) 19);
                gmqVar.i = true;
                Object objY = bvtVar.y(true, gmqVar2, gmqVar);
                return objY == vo6Var21 ? vo6Var21 : objY;
            case 21:
                uhl uhlVar = (uhl) obj2;
                uhl uhlVar2 = (uhl) gmqVar.k;
                cpy cpyVar = (cpy) gmqVar.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = gmqVar.i;
                if (!z27) {
                    hzg.W(obj);
                    if (cpyVar == null || cpyVar.equals((cpy) uhlVar2.getValue())) {
                        return Unit.a;
                    }
                    uhlVar.setValue(Boolean.FALSE);
                    gmqVar.i = true;
                    if (cn1.I(200L, gmqVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                uhlVar2.setValue(cpyVar);
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 22:
                c0u c0uVar = (c0u) obj2;
                f0u f0uVar = (f0u) gmqVar.k;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = gmqVar.i;
                if (z28) {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    azt aztVar = (azt) gmqVar.j;
                    hzg.W(obj);
                    return aztVar;
                }
                hzg.W(obj);
                azt aztVarA = f0uVar.a();
                long jQ = wu9.q(((duy) c0uVar.g).a(), cv9.SECONDS);
                dc8 dc8Var = c0uVar.d;
                ArrayList arrayListG0 = x9j.g0(aztVarA, jQ);
                gmqVar.k = null;
                gmqVar.j = aztVarA;
                gmqVar.i = true;
                Object objY0 = khg.y0(dc8Var.a, new bc8(dc8Var, arrayListG0, z4 ? 1 : 0, b3), gmqVar);
                Object obj3 = objY0;
                if (objY0 != vo6Var23) {
                    obj3 = Unit.a;
                }
                return obj3 == vo6Var23 ? vo6Var23 : aztVarA;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = gmqVar.i;
                if (!z29) {
                    hzg.W(obj);
                    to6 to6Var2 = (to6) gmqVar.k;
                    fe5Var = (ge5) gmqVar.j;
                    Function2 function2 = (Function2) obj2;
                    try {
                        ect ectVar11 = gct.c;
                        gmqVar.k = fe5Var;
                        gmqVar.i = true;
                        objInvoke = function2.invoke(to6Var2, gmqVar);
                        if (objInvoke == vo6Var24) {
                            return vo6Var24;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        fe5Var2 = fe5Var;
                        ect ectVar12 = gct.c;
                        fe5Var = fe5Var2;
                        objInvoke = new fct(th);
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fe5Var2 = (fe5) gmqVar.k;
                    try {
                        hzg.W(obj);
                        fe5Var = fe5Var2;
                        objInvoke = obj;
                    } catch (Throwable th7) {
                        th = th7;
                        ect ectVar13 = gct.c;
                        fe5Var = fe5Var2;
                        objInvoke = new fct(th);
                    }
                }
                ect ectVar14 = gct.c;
                Throwable thB5 = gct.b(objInvoke);
                ge5 ge5Var = (ge5) fe5Var;
                if (thB5 == null) {
                    ge5Var.S(objInvoke);
                } else {
                    ge5Var.f0(thB5);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = gmqVar.i;
                if (!z30) {
                    hzg.W(obj);
                    gmqVar.i = true;
                    if (((jiu) gmqVar.j).c((SaveToListItem) gmqVar.k, (to6) obj2, gmqVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                String str6 = (String) gmqVar.k;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = gmqVar.i;
                if (!z31) {
                    hzg.W(obj);
                    gmqVar.k = null;
                    gmqVar.i = true;
                    if (((epu) gmqVar.j).B6(gmqVar, str6, (List) obj2) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                jru jruVar = (jru) gmqVar.j;
                a6x a6xVar = jruVar.a;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = gmqVar.i;
                try {
                    if (!z32) {
                        hzg.W(obj);
                        Function1 function3 = (Function1) obj2;
                        ect ectVar15 = gct.c;
                        io6 io6Var = jruVar.i;
                        neb nebVar = new neb((byte) 4, z5 ? 1 : 0, function3);
                        gmqVar.k = null;
                        gmqVar.i = true;
                        if (ln1.K0(io6Var, nebVar, gmqVar) == vo6Var27) {
                            return vo6Var27;
                        }
                    } else {
                        if (!z32) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar4 = Unit.a;
                    ect ectVar16 = gct.c;
                    break;
                } catch (Throwable th8) {
                    ect ectVar17 = gct.c;
                    fctVar4 = new fct(th8);
                }
                Throwable thB6 = gct.b(fctVar4);
                if (thB6 != null && (thB6 instanceof CancellationException)) {
                    throw thB6;
                }
                Throwable thB7 = gct.b(fctVar4);
                if (thB7 != null) {
                    tfj.k(jruVar.h.a(), "SavedTabDownloadsDownloadDialogHandler", "A download action failed", thB7, null, null, 24);
                    if (((tsu) a6xVar.U4()).g instanceof wqu) {
                        a6xVar.I4(new gru(jruVar, b4));
                    }
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                osu osuVar = (osu) gmqVar.k;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z33 = gmqVar.i;
                if (!z33) {
                    hzg.W(obj);
                    e6x e6xVar6 = osuVar.r;
                    anc ancVar = osuVar.f;
                    gmqVar.j = e6xVar6;
                    gmqVar.i = true;
                    objT = ancVar.t(gmqVar);
                    if (objT == vo6Var28) {
                        return vo6Var28;
                    }
                    e6xVar = e6xVar6;
                } else {
                    if (!z33) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6xVar = (e6x) gmqVar.j;
                    hzg.W(obj);
                    objT = obj;
                }
                e6xVar.l(objT);
                e6x e6xVar7 = osuVar.q;
                e6xVar7.getClass();
                e6xVar7.m(null, (wo9) obj2);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z34 = gmqVar.i;
                if (!z34) {
                    hzg.W(obj);
                    szu szuVar = (szu) gmqVar.k;
                    s36 s36Var = (s36) gmqVar.j;
                    suu suuVar = new suu((Object) szuVar, obj2, (byte) 6);
                    gmqVar.i = true;
                    if (s36Var.invoke(suuVar, gmqVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z34) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z35 = gmqVar.i;
                if (!z35) {
                    hzg.W(obj);
                    xyu xyuVar = (xyu) gmqVar.k;
                    uzu uzuVar = (uzu) gmqVar.j;
                    uzuVar.k = xyuVar;
                    szu szuVar2 = uzuVar.l;
                    gmqVar.i = true;
                    if (((Function2) obj2).invoke(szuVar2, gmqVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z35) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmq(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmq(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmq(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmq(Object obj, boolean z, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.l = obj2;
    }
}
