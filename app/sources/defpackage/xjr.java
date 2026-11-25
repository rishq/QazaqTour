package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import com.alltrails.saved.area.ui.SavedAreasFragment;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xjr implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xjr(j9v j9vVar, cpy cpyVar, o7l o7lVar, x8g x8gVar, int i) {
        this.b = (byte) 16;
        this.c = j9vVar;
        this.f = cpyVar;
        this.d = o7lVar;
        this.e = x8gVar;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x053f  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ics icsVar;
        byte b = this.b;
        byte b2 = 10;
        byte b3 = 14;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Continuation continuation = null;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj3;
                Function0 function1 = (Function0) obj6;
                cpy cpyVar = (cpy) obj4;
                Function0 function2 = (Function0) obj5;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    kif kifVar = (kif) wceVar.n(lm5.l);
                    Unit unit = Unit.a;
                    boolean zJ = wceVar.j(kifVar) | wceVar.h(function0);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new cbq(kifVar, function0, continuation, (byte) 8);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, unit, (Function2) objO0);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    mx8 mx8Var = zfx.a;
                    long jD = py8.d.d(wceVar);
                    zfx.b.getClass();
                    o7l o7lVarN = yg8.n(l7lVar, jD, pwt.b(y29.n));
                    float f = y29.G;
                    o7l o7lVarH0 = ut3.H0(o7lVarN, f, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    l3j.e(cy3.f(wceVar, o7lVarF2, wa1Var4, R.string.navigator_blue_dot_detected_title), wceVar, 0);
                    l3j.c(cpyVar, wceVar, 0);
                    l3j.a(function2, wceVar, 0);
                    wceVar.w(true);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var2 = mx8.a;
                    vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), ut3.J0(fk3.a.a(l7lVar, jy9.e), 0.0f, f, f, 0.0f, 9), false, a8g.MEDIUM, null, null, function1, wceVar, 196608, 208);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                baj.q((String) obj3, (String) obj6, (String) obj5, (Function1) obj4, (rk5) obj, p45.i0(3127));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                chj.b((bpy) obj3, (tfg) obj6, (bgg) obj5, (git) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                bti.m((c4s) obj5, (Function0) obj3, (Function0) obj6, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                zhl zhlVar = (zhl) obj3;
                RecordingDetailActivity recordingDetailActivity = (RecordingDetailActivity) obj6;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i = RecordingDetailActivity.B1;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr(b3);
                        wceVar2.R0(objO1);
                    }
                    byte b4 = 15;
                    ipa ipaVarA = bpa.p(1, (Function1) objO1).a(bpa.e(null, null, 15));
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new jtr(b3);
                        wceVar2.R0(objO2);
                    }
                    j740.d(zhlVar, null, ipaVarA, bpa.t(1, (Function1) objO2).a(bpa.l(null, null, 15)), null, szr.K(1986186984, wceVar2, new xun(recordingDetailActivity, reviewFlowConfig, b2)), wceVar2, 200064, 18);
                    boolean z = ((kit) uhlVar.getValue()).b;
                    uw2 uw2Var = ((kit) uhlVar.getValue()).c;
                    boolean zJ2 = wceVar2.j(recordingDetailActivity);
                    Object objO3 = wceVar2.o0();
                    if (zJ2 || objO3 == pk5Var) {
                        objO3 = new d9s(recordingDetailActivity, b4);
                        wceVar2.R0(objO3);
                    }
                    iaj.H(z, uw2Var, (Function0) objO3, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 5:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj3;
                w5x w5xVar = (w5x) obj6;
                String str = (String) obj5;
                uhl uhlVar2 = (uhl) obj4;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    kds kdsVar = (kds) w5xVar.getValue();
                    kdsVar.getClass();
                    boolean z2 = kdsVar.a;
                    boolean z3 = kdsVar.h;
                    List list = kdsVar.f;
                    list.getClass();
                    if (!z2) {
                        icsVar = gcs.a;
                    } else if (z3) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj7 : list) {
                            if (obj7 instanceof pn) {
                                arrayList.add(obj7);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                pn pnVar = (pn) it.next();
                                String str2 = pnVar.c;
                                hcs hcsVar = str2 != null ? new hcs(pnVar.a, str2) : null;
                                if (hcsVar != null) {
                                    icsVar = hcsVar;
                                }
                            } else {
                                icsVar = null;
                            }
                        }
                        if (icsVar == null) {
                            icsVar = gcs.a;
                        }
                    } else {
                        icsVar = fcs.a;
                    }
                    ics icsVar2 = icsVar;
                    m4g m4gVar = recordingDetailFragment.q;
                    if (m4gVar == null) {
                        Intrinsics.l("videoHttpDataSourceFactory");
                        throw null;
                    }
                    boolean zJ3 = wceVar3.j(recordingDetailFragment);
                    Object objO4 = wceVar3.o0();
                    if (zJ3 || objO4 == pk5Var) {
                        objO4 = new zas(recordingDetailFragment, b2);
                        wceVar3.R0(objO4);
                    }
                    rzi.l(icsVar2, m4gVar, (Function1) objO4, null, szr.K(-28232339, wceVar3, new n8q(str, recordingDetailFragment, uhlVar2, b3)), wceVar3, 24576);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                isi.z((tfg) obj3, (Integer) obj6, (Function1) obj5, (Function2) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                aqu aquVar = (aqu) obj3;
                nrt nrtVar = (nrt) obj6;
                uhl uhlVar3 = (uhl) obj5;
                uhl uhlVar4 = (uhl) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    long j = ((nyr) uhlVar4.getValue()).i;
                    boolean zJ4 = wceVar4.j(nrtVar) | wceVar4.h(uhlVar3);
                    Object objO5 = wceVar4.o0();
                    if (zJ4 || objO5 == pk5Var) {
                        objO5 = new lgt(nrtVar, uhlVar3, (byte) 4);
                        wceVar4.R0(objO5);
                    }
                    swi.g(j, aquVar, (Function1) objO5, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                thj.n((uws) obj4, (Function0) obj3, (Function0) obj6, (Function0) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                c8j.m((jxt) obj3, (lf7) obj6, (o7l) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                e9j.r((txt) obj5, (Function0) obj3, (Function0) obj6, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                pgj.o((v5u) obj3, (w5x) obj6, (lf7) obj5, (Function1) obj4, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                wgj.s((o5u) obj3, (lf7) obj6, (o7l) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                ghj.o((bbu) obj3, (Function1) obj6, (o7l) obj5, (String) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                SavedAreasFragment savedAreasFragment = (SavedAreasFragment) obj3;
                nvm nvmVar = (nvm) obj6;
                e1i e1iVar = (e1i) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    e0t.q.v((vku) w5xVar2.getValue(), (uku) savedAreasFragment.b.getValue(), p45.X(l7lVar, nvmVar, null), e1iVar, wceVar5, 24576);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 15:
                SavedParksFragment savedParksFragment = (SavedParksFragment) obj3;
                nvm nvmVar2 = (nvm) obj6;
                e1i e1iVar2 = (e1i) obj5;
                w5x w5xVar3 = (w5x) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    nnu nnuVar = (nnu) w5xVar3.getValue();
                    mnu mnuVar = (mnu) savedParksFragment.b.getValue();
                    lse lseVar = savedParksFragment.c;
                    if (lseVar == null) {
                        Intrinsics.l("getParkHighlightPhotosUseCase");
                        throw null;
                    }
                    tmu.b(nnuVar, mnuVar, lseVar, p45.X(l7lVar, nvmVar2, null), e1iVar2, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                ((j9v) obj3).b((cpy) obj4, (o7l) obj6, (x8g) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                iaj.C((ccv) obj3, (lf7) obj6, (o7l) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                mbj.C((bpy) obj6, (x8g) obj5, (String) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                w5x w5xVar4 = (w5x) obj3;
                p1w p1wVar = (p1w) obj6;
                w5x w5xVar5 = (w5x) obj5;
                w5x w5xVar6 = (w5x) obj4;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    v1w v1wVar = (v1w) w5xVar5.getValue();
                    m0w m0wVar = (m0w) w5xVar6.getValue();
                    boolean zJ5 = wceVar7.j(p1wVar);
                    Object objO6 = wceVar7.o0();
                    if (zJ5 || objO6 == pk5Var) {
                        esu esuVar = new esu(1, p1wVar, p1w.class, "onEvent", "onEvent(Lcom/alltrails/memories/ui/model/ShareMemoriesEvent;)V", 0, (byte) 12);
                        wceVar7.R0(esuVar);
                        objO6 = esuVar;
                    }
                    d3j.p(v1wVar, m0wVar, w5xVar4, (Function1) ((dfh) objO6), wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                d3j.p((v1w) obj3, (m0w) obj6, (w5x) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                d8j.v((t3w) obj3, (o7l) obj6, (gh5) obj5, (Function1) obj4, (rk5) obj, p45.i0(433));
                return Unit.a;
            case 22:
                o7l o7lVar = (o7l) obj3;
                rwv rwvVar = (rwv) obj6;
                u3w u3wVar = (u3w) obj5;
                gh5 gh5Var = (gh5) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    mx8 mx8Var3 = zfx.a;
                    o7l o7lVarI = hzg.i(yg8.n(o7lVar, py8.d.d(wceVar8), rwvVar), rwvVar);
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(o7lVarI, y29.E);
                    x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar8, 0);
                    int iHashCode3 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP3 = wceVar8.p();
                    o7l o7lVarF3 = e78.F(wceVar8, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar2);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, x05VarA2, ik5.g);
                    h7z.f(wceVar8, q2qVarP3, ik5.f);
                    h7z.b(wceVar8, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar8, ik5.k);
                    h7z.f(wceVar8, o7lVarF3, ik5.d);
                    iaj.E(0, 3, wceVar8, null, false);
                    vlf.u.t(dpy.f(u3wVar.a), wiy.Size200, null, false, null, null, null, l29.d, null, null, 2, 2, null, 0, wceVar8, 48, 432, 26364);
                    f9j.b(u3wVar, wceVar8, 0);
                    hza.i(0, gh5Var, wceVar8, true);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                lwi.y((cpy) obj4, (cpy) obj3, (o7l) obj6, (cpy) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                p2j.v((uox) obj6, (Function1) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                q2j.z((vqx) obj6, (arx) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                z7j.r((ixx) obj3, (List) obj6, (Function1) obj5, (Function1) obj4, (rk5) obj, p45.i0(9));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                x9j.r((e1y) obj5, (Function0) obj3, (Function0) obj6, (o7l) obj4, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                kby.a((w5x) obj3, (mmm) obj6, (o7l) obj5, (gh5) obj4, (rk5) obj, p45.i0(3073));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                fti.g((x8g) obj6, (String) obj5, (String) obj4, (Function0) obj3, (rk5) obj, p45.i0(3121));
                return Unit.a;
        }
    }

    public /* synthetic */ xjr(Object obj, Serializable serializable, String str, Function0 function0, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = serializable;
        this.f = str;
        this.c = function0;
    }

    public /* synthetic */ xjr(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ xjr(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ xjr(Object obj, Object obj2, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = function0;
        this.f = o7lVar;
    }

    public /* synthetic */ xjr(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ xjr(Object obj, Function0 function0, Function0 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = function0;
        this.d = function1;
        this.f = o7lVar;
    }

    public /* synthetic */ xjr(Function0 function0, Function0 function1, cpy cpyVar, Function0 function2) {
        this.b = (byte) 0;
        this.c = function0;
        this.d = function1;
        this.f = cpyVar;
        this.e = function2;
    }
}
