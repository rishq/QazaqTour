package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.SurfaceView;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.ui.parks.b;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class agm implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ agm(String str, tfg tfgVar, ipo ipoVar) {
        this.b = (byte) 12;
        this.c = str;
        this.d = tfgVar;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0579  */
    /* JADX WARN: Code duplicated, block: B:38:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v11, types: [kotlin.jvm.functions.Function1, shg] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        ehy ehyVar;
        float fD;
        kyz kyzVar;
        byte b = this.b;
        int size = 0;
        byte b2 = 6;
        byte b3 = 2;
        byte b4 = 1;
        byte b5 = 3;
        ?? r11 = 0;
        nhp nhpVarC = null;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                Function1 function1 = (Function1) obj2;
                g1m g1mVar = (g1m) obj;
                g1mVar.getClass();
                tom tomVar = g1mVar.a;
                ((s6m) ((t6m) obj3)).d(tomVar);
                et9 analyticsSection = tomVar.getAnalyticsSection();
                u0m u0mVar = g1mVar instanceof u0m ? (u0m) g1mVar : null;
                function1.invoke(new t3m(analyticsSection, (List) (u0mVar != null ? u0mVar.b() : 0), 2));
                return Unit.a;
            case 1:
                zum zumVar = (zum) obj3;
                eso esoVar = (eso) obj;
                esoVar.getClass();
                b9k b9kVar = ((tum) ((uhl) obj2).getValue()).d;
                a9k a9kVar = b9kVar instanceof a9k ? (a9k) b9kVar : null;
                if (a9kVar == null) {
                    return Unit.a;
                }
                int i = a9kVar.b;
                ArrayList arrayList = a9kVar.c;
                if (arrayList.isEmpty()) {
                    return Unit.a;
                }
                int i2 = kgm.a[esoVar.ordinal()];
                if (i2 == 1) {
                    size = i - 1;
                } else if (i2 == 2) {
                    size = i + 1;
                } else if (i2 != 3) {
                    if (i2 != 4) {
                        k530.a();
                        return null;
                    }
                    size = arrayList.size() - 1;
                }
                e6x e6xVar = zumVar.o;
                b9k b9kVar2 = ((tum) e6xVar.getValue()).d;
                a9k a9kVar2 = b9kVar2 instanceof a9k ? (a9k) b9kVar2 : null;
                if (a9kVar2 != null && size >= 0 && size < a9kVar2.c.size()) {
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, tum.a((tum) value, null, null, null, new a9k(a9kVar2.a, size), 7)));
                }
                return Unit.a;
            case 2:
                t6m t6mVar = (t6m) obj3;
                ipo ipoVar = (ipo) obj2;
                mlo mloVar = (mlo) obj;
                mloVar.getClass();
                boolean z = mloVar instanceof flo;
                if (z) {
                    t2a t2aVar = ((flo) mloVar).a;
                    ((s6m) t6mVar).z.l(t2aVar != null ? t2aVar.e : null);
                }
                ipoVar.getClass();
                if (mloVar instanceof glo) {
                    ipoVar.J6(((glo) mloVar).a);
                } else if (mloVar instanceof klo) {
                    ipoVar.S6();
                } else if (z) {
                    if (((flo) mloVar).a != null) {
                        ipoVar.O6(ev0.OverlayGraphScrubbed);
                    }
                } else if (mloVar instanceof hlo) {
                    ipoVar.K6(((hlo) mloVar).a);
                } else if (mloVar instanceof llo) {
                    if (ipoVar.U.b.getValue() instanceof xgy) {
                        ipoVar.P.g();
                    } else {
                        ln1.f0(a930.G(ipoVar), null, null, new rno(b3, ipoVar, r11), 3);
                    }
                    Object value2 = ipoVar.z1.b.getValue();
                    fhy fhyVar = value2 instanceof fhy ? (fhy) value2 : null;
                    if (fhyVar != null && (ehyVar = fhyVar.b) != null) {
                        vi viVar = ipoVar.r;
                        fa00 fa00Var = (fa00) ipoVar.S.b.getValue();
                        viVar.a.b(new fen(wn0.Retry, yn0.MapOverlayTimeDrawer, vi.d(ehyVar), fa00Var != null ? Long.valueOf(fa00Var.a) : null, 1));
                    }
                } else if (mloVar instanceof ilo) {
                    ln1.f0(a930.G(ipoVar), null, null, new rhm(ipoVar, ((ilo) mloVar).a, r11, (byte) 20), 3);
                } else if (mloVar instanceof elo) {
                    ipoVar.O6(ev0.OverlayDeleted);
                    ipoVar.O6(ev0.TimeDrawerClosed);
                } else {
                    if (!(mloVar instanceof jlo)) {
                        k530.a();
                        return null;
                    }
                    ipoVar.M6(((jlo) mloVar).a);
                }
                return Unit.a;
            case 3:
                ((Function1) obj2).invoke(new glm((xkm) obj3, ((Boolean) obj).booleanValue()));
                return Unit.a;
            case 4:
                ks ksVar = (ks) obj3;
                gog gogVar = (gog) obj2;
                f7w f7wVar = (f7w) obj;
                f7wVar.getClass();
                f7w f7wVar2 = f7w.Expanded;
                if (f7wVar == f7wVar2) {
                    f7wVar2.getClass();
                    Integer num = (Integer) ksVar.h().get(f7wVar2);
                    int iG = ksVar.g.g();
                    if (num != null && num.intValue() == iG) {
                        fD = gogVar.d();
                    } else {
                        y29 y29Var = y29.a;
                        fD = 0.0f;
                    }
                } else {
                    y29 y29Var2 = y29.a;
                    fD = 0.0f;
                }
                return new fp9(fD);
            case 5:
                s7f s7fVar = (s7f) obj2;
                ((lmm) obj3).a.x();
                long j = ((k7f) obj).a;
                s7fVar.getClass();
                ln1.f0(a930.G(s7fVar), s7fVar.d, null, new pa1(s7fVar, j, null, (byte) 15), 2);
                return Unit.a;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((mth) obj3).invoke(((vbn) ((ybn) obj2)).a, bool);
                return Unit.a;
            case 7:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.f(mivVar, new ez4(((itn) obj3).a.indexOf((qtn) obj2)));
                return Unit.a;
            case 8:
                i2o i2oVar = (i2o) obj3;
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                long j2 = ((mug) i2oVar.p.invoke(idqVar)).a;
                if (i2oVar.q) {
                    idq.v(idqVar, jdqVar, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                } else {
                    idq.y(idqVar, jdqVar, (int) (j2 >> 32), (int) (j2 & 4294967295L), null, 12);
                }
                return Unit.a;
            case 9:
                cdo cdoVar = (cdo) obj3;
                ?? r12 = (shg) obj2;
                g36 g36Var = (g36) obj;
                g36Var.getClass();
                qyi qyiVar = g36Var.a;
                if ((qyiVar instanceof kyi) && (((kyi) qyiVar).a instanceof h56)) {
                    Object obj4 = ((kyi) qyiVar).a;
                    obj4.getClass();
                    ln1.f0(cdoVar.h, null, null, new tim((Object) cdoVar, obj4, (Continuation) r11, (byte) 29), 3);
                }
                cdoVar.j.g(g36Var.b);
                if (r12 != null) {
                    r12.invoke(g36Var);
                }
                return Unit.a;
            case 10:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                zfx.b.getClass();
                float f = y29.k;
                float fX0 = yr9Var.x0(f);
                yr9.W(yr9Var, (rci) obj3, 0L, 0L, (((long) Float.floatToRawIntBits(fX0)) << 32) | (((long) Float.floatToRawIntBits(fX0)) & 4294967295L), null, 246);
                float fX1 = yr9Var.x0(f);
                yr9.W(yr9Var, (rci) obj2, 0L, 0L, (((long) Float.floatToRawIntBits(fX1)) << 32) | (((long) Float.floatToRawIntBits(fX1)) & 4294967295L), null, 246);
                return Unit.a;
            case 11:
                ((Boolean) obj).getClass();
                ((Function1) obj2).invoke(new jlo(new tmo(((fhy) ((jhy) obj3)).b)));
                return Unit.a;
            case 12:
                String str = (String) obj3;
                tfg tfgVar = (tfg) obj2;
                zjo zjoVar = (zjo) obj;
                zjoVar.getClass();
                rvp rvpVar = zjoVar.b;
                rvp rvpVarA = rvp.a(rvpVar, qvp.Hide, str, 4);
                for (pvp pvpVar : rvpVar.c.b) {
                    if (pvpVar.a.equals(str)) {
                        return zjo.a(zjoVar, new mvp(pvpVar.c.b, str), rvpVarA, tfgVar, 0, false, SyslogConstants.LOG_CLOCK);
                    }
                }
                wg3.r("Collection contains no element matching the predicate.");
                return null;
            case 13:
                ((Function2) obj3).invoke(Integer.valueOf(((w0r) obj).a), Integer.valueOf(((vge) obj2).r().b));
                return Unit.a;
            case 14:
                tfg tfgVar2 = (tfg) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0iVar.f(tfgVar2.b.size(), null, new sk(tfgVar2, (byte) 25), new gh5(true, 2039820996, new fe8(tfgVar2, tfgVar2, (Context) obj2, b2)));
                return Unit.a;
            case 15:
                ((y8p) obj).getClass();
                y8p y8pVar = (y8p) ((p7p) obj3).d.U4();
                y8pVar.getClass();
                return y8p.c(y8pVar, 0L, null, null, new lpu(y8pVar.e.b, (String) obj2), null, null, false, 247);
            case 16:
                return ga6.i((y8p) ((p7p) obj3).d.U4(), new u7p(((bcp) ((dcp) obj2)).a.a));
            case 17:
                y8p y8pVar2 = (y8p) obj3;
                ahz ahzVar = (ahz) obj2;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                if (y8pVar2.f.b.isEmpty()) {
                    m0i.e(m0iVar2, null, null, c0f.d, 3);
                } else {
                    m0i.e(m0iVar2, null, null, c0f.c, 3);
                    m0i.g(m0iVar2, y8pVar2.f.b.size(), null, new gh5(true, -1719241591, new j8p(y8pVar2, ahzVar, b4)), 6);
                }
                return Unit.a;
            case 18:
                x8p x8pVar = (x8p) obj3;
                ga6 ga6Var = x8pVar.g;
                i51 i51Var = x8pVar.h;
                y8p y8pVar3 = (y8p) x8pVar.c.U4();
                d00 d00Var = ((e60) obj2).a;
                long j3 = d00Var.a;
                ga6Var.getClass();
                i51Var.getClass();
                y8pVar3.getClass();
                String str2 = d00Var.b;
                int i3 = d00Var.c;
                String str3 = d00Var.d;
                pn9 pn9Var = pn9.a;
                return y8p.c(y8pVar3, j3, null, new y7p(str2, i3, str3, new pm9(pn9Var, pn9Var), new gfp(i51Var.b(d00Var.a))), null, null, null, false, 250);
            case 19:
                ((w9v) obj).getClass();
                ((Function1) obj2).invoke((w9v) obj3);
                return Unit.a;
            case 20:
                b bVar = (b) obj3;
                ((ohp) obj).getClass();
                mr5 mr5Var = bVar.g;
                ohp ohpVarU4 = bVar.U4();
                mr5Var.getClass();
                return mr5.c(ohpVarU4, (h9p) obj2);
            case 21:
                b bVar2 = (b) obj3;
                d4y d4yVar = (d4y) obj2;
                mr5 mr5Var2 = bVar2.g;
                ohp ohpVarU5 = bVar2.U4();
                d4yVar.getClass();
                mr5Var2.getClass();
                ohpVarU5.getClass();
                nhp nhpVar = ohpVarU5 instanceof nhp ? (nhp) ohpVarU5 : null;
                if (nhpVar == null) {
                    return ohpVarU5;
                }
                tfg tfgVar3 = nhpVar.c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : tfgVar3.b) {
                    if (obj5 instanceof kkp) {
                        arrayList2.add(obj5);
                    }
                }
                kkp kkpVar = (kkp) CollectionsKt.firstOrNull(arrayList2);
                if (kkpVar != null) {
                    tfg tfgVar4 = kkpVar.b;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar4));
                    for (yhz yhzVar : tfgVar4.b) {
                        lvp lvpVarB = d4yVar.b(wq60.P(yhzVar.a));
                        kvp kvpVar = lvpVarB instanceof kvp ? (kvp) lvpVarB : null;
                        arrayList3.add(yhz.a(yhzVar, null, (kvpVar != null ? ((Number) kvpVar.a).intValue() : 0) > 0, null, false, 32639));
                    }
                    tfg tfgVarC0 = isg.c0(arrayList3);
                    String str4 = kkpVar.a;
                    boolean z2 = kkpVar.c;
                    str4.getClass();
                    kkp kkpVar2 = new kkp(str4, tfgVarC0, z2);
                    vei veiVarB = a.b();
                    veiVarB.addAll(tfgVar3);
                    vei veiVarA = a.a(veiVarB);
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, veiVarA));
                    ListIterator listIterator = veiVarA.listIterator(0);
                    while (true) {
                        uei ueiVar = (uei) listIterator;
                        if (ueiVar.hasNext()) {
                            qkp qkpVar = (qkp) ueiVar.next();
                            if (qkpVar instanceof kkp) {
                                qkpVar = kkpVar2;
                            }
                            arrayList4.add(qkpVar);
                        } else {
                            nhpVarC = nhp.c(nhpVar, 0L, isg.c0(arrayList4), null, false, false, false, null, null, null, null, 1021);
                        }
                    }
                }
                return nhpVarC != null ? nhpVarC : ohpVarU5;
            case 22:
                dzp dzpVar = (dzp) obj3;
                Function0 function0 = (Function0) obj2;
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                boolean z3 = qn10Var instanceof pn10;
                if (!z3) {
                    if (qn10Var instanceof ln10) {
                        kyzVar = kyz.NotNow;
                    } else if (!qn10Var.equals(mn10.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    if (!z3) {
                        function0.invoke();
                    }
                    return Unit.a;
                }
                kyzVar = kyz.GetPermitDetails;
                qd4 qd4Var = dzpVar.f;
                long j4 = dzpVar.h;
                qd4Var.getClass();
                kyzVar.getClass();
                qd4Var.a.b(new lyz(kyzVar, j4));
                if (!z3) {
                    function0.invoke();
                }
                return Unit.a;
            case 23:
                ((hw6) obj).getClass();
                kx7 kx7Var = ((hx7) ((zdk) obj3).b).a;
                lx7 lx7Var = (lx7) kx7Var.e;
                uaq uaqVar = (uaq) lx7Var.Z.get();
                p28 p28Var = kx7Var.b;
                return new jbq(uaqVar, p28Var.L(), ((tx7) kx7Var.d).a(), (hz0) p28Var.T2.get(), (i3t) lx7Var.a0.get(), (s9) p28Var.V2.get(), (qaq) obj2);
            case 24:
                to6 to6Var = (to6) obj3;
                ln1.f0(to6Var, null, null, new ji1(((Long) obj).longValue(), (Object) to6Var, obj2, (Continuation) null, (byte) 17), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rdq rdqVar = (rdq) obj3;
                uhl uhlVar = (uhl) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (rdqVar != null && jLongValue == rdqVar.a) {
                    uhlVar.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                to6 to6Var2 = (to6) obj3;
                uhl uhlVar2 = (uhl) obj2;
                SurfaceView surfaceView = (SurfaceView) obj;
                surfaceView.getClass();
                if (Build.VERSION.SDK_INT == 34 && !c.n(Build.FINGERPRINT, "robolectric", true)) {
                    pi9 pi9Var = pi9.a;
                    ln1.f0(to6Var2, boj.a, null, new bjq(surfaceView, uhlVar2, null), 2);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int iIntValue = ((Integer) obj).intValue();
                ((Function1) obj2).invoke(new qkq(((ujq) ((ArrayList) obj3).get(iIntValue)).getEducationTopic(), iIntValue));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str5 = (String) obj;
                int i4 = PlusEducationHubActivity.f;
                str5.getClass();
                skq skqVarS = ((PlusEducationHubActivity) obj3).s();
                ln1.f0(a930.G(skqVarS), null, null, new bio((Object) skqVarS, (Continuation) r11, (byte) 8), 3);
                dol.d((dol) obj2, "education_menu/".concat(str5), null, 6);
                return Unit.a;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) obj3;
                ((gj9) obj).getClass();
                or8 or8Var = new or8((uhl) obj2, b5);
                valueAnimator.addUpdateListener(or8Var);
                return new wx2(valueAnimator, or8Var, (byte) 16);
        }
    }

    public /* synthetic */ agm(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ agm(byte b, Object obj, Function1 function1) {
        this.b = b;
        this.d = function1;
        this.c = obj;
    }
}
