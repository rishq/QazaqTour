package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pk implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pk(zy4 zy4Var, String str, viy viyVar) {
        this.b = (byte) 6;
        l29 l29Var = l29.d;
        this.c = zy4Var;
        this.d = str;
        this.e = viyVar;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        lgl lglVar = (lgl) this.c;
        String str = (String) this.e;
        Function1 function1 = (Function1) this.d;
        o7l o7lVar = (o7l) obj;
        ((Integer) obj3).getClass();
        o7lVar.getClass();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(1243434991);
        lut lutVarA = kut.a(7, 0L, false);
        put putVar = new put(0);
        boolean zH = wceVar.h(function1);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new kp5(function1, (byte) 11);
            wceVar.R0(objO0);
        }
        o7l o7lVarB = b.b(o7lVar, lglVar, lutVarA, false, str, putVar, (Function0) objO0, 4);
        wceVar.w(false);
        return o7lVarB;
    }

    private final Object b(Object obj, Object obj2, Object obj3) throws Exception {
        caz cazVar;
        vzf vzfVar = (vzf) this.c;
        c cVar = (c) this.d;
        z7b z7bVar = (z7b) this.e;
        g9f g9fVar = (g9f) obj;
        Integer num = (Integer) obj2;
        num.getClass();
        Integer num2 = (Integer) obj3;
        int iIntValue = num2.intValue();
        g9fVar.getClass();
        String str = ((ExploreHeaderViewState) cVar.d.d.b.getValue()).b;
        es0 es0Var = (es0) z7bVar.invoke();
        long j = g9fVar.a;
        vzfVar.getClass();
        es0Var.getClass();
        x1v x1vVar = vzfVar.f;
        ks0 ks0Var = ks0.SearchSuggestion;
        ks0Var.getClass();
        ofy ofyVar = x1vVar.a;
        caz cazVar2 = x1v.c;
        ofyVar.f(cazVar2);
        try {
            laz lazVar = new laz(ofyVar, cazVar2);
            long j2 = iIntValue;
            String strValueOf = String.valueOf(j);
            cs0 cs0VarK0 = lwi.k0(dpb.GUIDE);
            long length = str != null ? str.length() : 0L;
            cazVar = cazVar2;
            try {
                lazVar.a(new tz0(new v4v(null, Long.valueOf(j2), strValueOf, cs0VarK0, es0Var, null, Long.valueOf(length), null, qy0.Unknown, ks0Var, 5857)));
                ofyVar.c(cazVar);
                vzfVar.D6(g9fVar.a, g9fVar.d, num, num2);
                return Unit.a;
            } catch (Exception e) {
                e = e;
                ofyVar.e(cazVar);
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
            cazVar = cazVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x010d A[PHI: r13
  0x010d: PHI (r13v13 vn9) = (r13v12 vn9), (r13v18 vn9), (r13v22 vn9), (r13v24 vn9) binds: [B:38:0x00b6, B:48:0x00d2, B:57:0x00ed, B:66:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object c(Object obj, Object obj2, Object obj3) {
        Object next;
        Object pm9Var;
        Object next2;
        Object next3;
        Object next4;
        tfg tfgVar = ((j5f) this.c).b;
        b53 b53Var = (b53) this.d;
        y2e y2eVar = (y2e) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((iwh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            List listF0 = CollectionsKt.F0(4, tfgVar);
            ArrayList arrayList = new ArrayList();
            Iterator it = tfgVar.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                jba jbaVarC = ((p5f) it.next()).b.c();
                gba gbaVar = jbaVarC instanceof gba ? (gba) jbaVarC : null;
                pm9Var = gbaVar != null ? gbaVar.a.b : null;
                if (pm9Var != null) {
                    arrayList.add(pm9Var);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : arrayList) {
                if (obj4 instanceof rn9) {
                    arrayList2.add(obj4);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    float f = ((rn9) next).a;
                    do {
                        Object next5 = it2.next();
                        float f2 = ((rn9) next5).a;
                        if (Float.compare(f, f2) < 0) {
                            next = next5;
                            f = f2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            vn9 vn9Var = (rn9) next;
            if (vn9Var == null) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!(((vn9) next2) instanceof sn9));
                vn9Var = (vn9) next2;
                if (vn9Var == null) {
                    Iterator it4 = arrayList.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!(((vn9) next3) instanceof qn9));
                    vn9Var = (vn9) next3;
                    if (vn9Var == null) {
                        Iterator it5 = arrayList.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next4 = null;
                                break;
                            }
                            next4 = it5.next();
                        } while (!(((vn9) next4) instanceof pn9));
                        vn9Var = (vn9) next4;
                        pm9Var = vn9Var != null ? new pm9(vn9Var, vn9Var) : null;
                    }
                }
            }
            pm9 pm9Var2 = pm9Var;
            boolean zH = wceVar.h(b53Var) | wceVar.h(y2eVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new y2e((Object) b53Var, (Object) y2eVar, (byte) 6);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean zH2 = wceVar.h(b53Var);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new b6f(b53Var, (byte) 1);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            function1.getClass();
            vzd.c(listF0, pm9Var2, function0, ln1.Z(l7l.b, new qk(function1, (byte) 2)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        e1i e1iVar = (e1i) this.c;
        r9f r9fVar = (r9f) this.d;
        v8f v8fVar = (v8f) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            String str = r9fVar.c;
            boolean zJ = wceVar.j(v8fVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                q2e q2eVar = new q2e(0, v8fVar, v8f.class, "onShareClick", "onShareClick()V", 0, (byte) 10);
                wceVar.R0(q2eVar);
                objO0 = q2eVar;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean zJ2 = wceVar.j(v8fVar);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new q2e(0, v8fVar, v8f.class, "onLeaveFeedbackClick", "onLeaveFeedbackClick()V", 0, (byte) 11);
                wceVar.R0(objO1);
            }
            zvz.m(e1iVar, str, function0, (Function0) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        bcf bcfVar = (bcf) this.c;
        r9f r9fVar = (r9f) this.e;
        Function1 function1 = (Function1) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            tb20.i((wbf) bcfVar, new o05(r9fVar.b.b).c(wceVar), function1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        lnh lnhVar = (lnh) this.c;
        Function1 function1 = (Function1) this.d;
        Function1 function2 = (Function1) this.e;
        th3 th3Var = (th3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        th3Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(th3Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (!wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            wceVar.w0();
        } else if (lnhVar instanceof knh) {
            wceVar.F0(-1427108440);
            Object obj4 = ((knh) lnhVar).a;
            uff uffVar = ((dgf) obj4).d;
            if (Intrinsics.f(uffVar, evg.k)) {
                wceVar.F0(-1427016432);
                cb60.m(function1, th3Var, ((dgf) obj4).b, wceVar, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else if (Intrinsics.f(uffVar, w2l.i)) {
                wceVar.F0(-1426700294);
                cb60.p(function2, th3Var, wceVar, (iIntValue << 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                if (!Intrinsics.f(uffVar, s2l.j)) {
                    throw yjx.p(wceVar, -1985698406, false);
                }
                wceVar.F0(-1426465004);
                wceVar.w(false);
                th3Var.b();
            }
            wceVar.w(false);
        } else {
            wceVar.F0(-1426386419);
            wceVar.w(false);
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        final nff nffVar = (nff) this.c;
        Function0 function0 = (Function0) this.d;
        uhl uhlVar = (uhl) this.e;
        final th3 th3Var = (th3) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        th3Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(th3Var) ? 4 : 2;
        }
        final byte b = 0;
        final byte b2 = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new Function0() { // from class: vef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object value;
                        lnh knhVar;
                        Object value2;
                        lnh knhVar2;
                        byte b3 = b;
                        String lowerCase = null;
                        th3 th3Var2 = th3Var;
                        nff nffVar2 = nffVar;
                        switch (b3) {
                            case 0:
                                qdf qdfVar = nffVar2.f;
                                cef cefVarG6 = nffVar2.G6(nffVar2.B6());
                                lowerCase = cefVarG6 != null ? cefVarG6.a : null;
                                if (lowerCase != null) {
                                    qdfVar.a.b(new x9f(lowerCase));
                                } else {
                                    qdfVar.getClass();
                                }
                                e6x e6xVar = nffVar2.g;
                                do {
                                    value = e6xVar.getValue();
                                    knhVar = (lnh) value;
                                    if (knhVar instanceof knh) {
                                        knhVar = new knh(dgf.a((dgf) ((knh) knhVar).a, null, null, evg.k, null, 23));
                                    }
                                } while (!e6xVar.k(value, knhVar));
                                th3Var2.c();
                                break;
                            default:
                                qdf qdfVar2 = nffVar2.f;
                                e6x e6xVar2 = nffVar2.g;
                                cef cefVarG7 = nffVar2.G6(nffVar2.B6());
                                String str = cefVarG7 != null ? cefVarG7.a : null;
                                lnh lnhVar = (lnh) e6xVar2.getValue();
                                tff tffVar = lnhVar instanceof knh ? ((dgf) ((knh) lnhVar).a).e : null;
                                if (tffVar != null) {
                                    lowerCase = tffVar.name().toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                }
                                qdfVar2.getClass();
                                if (str != null && lowerCase != null) {
                                    qdfVar2.a.b(new aaf(str, lowerCase));
                                }
                                do {
                                    value2 = e6xVar2.getValue();
                                    knhVar2 = (lnh) value2;
                                    if (knhVar2 instanceof knh) {
                                        knhVar2 = new knh(dgf.a((dgf) ((knh) knhVar2).a, null, null, w2l.i, null, 23));
                                    }
                                } while (!e6xVar2.k(value2, knhVar2));
                                th3Var2.c();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            Function0 function1 = (Function0) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new Function0() { // from class: vef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object value;
                        lnh knhVar;
                        Object value2;
                        lnh knhVar2;
                        byte b3 = b2;
                        String lowerCase = null;
                        th3 th3Var2 = th3Var;
                        nff nffVar2 = nffVar;
                        switch (b3) {
                            case 0:
                                qdf qdfVar = nffVar2.f;
                                cef cefVarG6 = nffVar2.G6(nffVar2.B6());
                                lowerCase = cefVarG6 != null ? cefVarG6.a : null;
                                if (lowerCase != null) {
                                    qdfVar.a.b(new x9f(lowerCase));
                                } else {
                                    qdfVar.getClass();
                                }
                                e6x e6xVar = nffVar2.g;
                                do {
                                    value = e6xVar.getValue();
                                    knhVar = (lnh) value;
                                    if (knhVar instanceof knh) {
                                        knhVar = new knh(dgf.a((dgf) ((knh) knhVar).a, null, null, evg.k, null, 23));
                                    }
                                } while (!e6xVar.k(value, knhVar));
                                th3Var2.c();
                                break;
                            default:
                                qdf qdfVar2 = nffVar2.f;
                                e6x e6xVar2 = nffVar2.g;
                                cef cefVarG7 = nffVar2.G6(nffVar2.B6());
                                String str = cefVarG7 != null ? cefVarG7.a : null;
                                lnh lnhVar = (lnh) e6xVar2.getValue();
                                tff tffVar = lnhVar instanceof knh ? ((dgf) ((knh) lnhVar).a).e : null;
                                if (tffVar != null) {
                                    lowerCase = tffVar.name().toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                }
                                qdfVar2.getClass();
                                if (str != null && lowerCase != null) {
                                    qdfVar2.a.b(new aaf(str, lowerCase));
                                }
                                do {
                                    value2 = e6xVar2.getValue();
                                    knhVar2 = (lnh) value2;
                                    if (knhVar2 instanceof knh) {
                                        knhVar2 = new knh(dgf.a((dgf) ((knh) knhVar2).a, null, null, w2l.i, null, 23));
                                    }
                                } while (!e6xVar2.k(value2, knhVar2));
                                th3Var2.c();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            Function0 function2 = (Function0) objO1;
            lnh lnhVar = (lnh) uhlVar.getValue();
            boolean zJ = wceVar.j(nffVar);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                q2e q2eVar = new q2e(0, nffVar, nff.class, "loadingGuidesLanding", "loadingGuidesLanding()V", 0, (byte) 16);
                wceVar.R0(q2eVar);
                objO2 = q2eVar;
            }
            Function0 function3 = (Function0) ((dfh) objO2);
            boolean zJ2 = wceVar.j(nffVar);
            Object objO3 = wceVar.o0();
            if (zJ2 || objO3 == pk5Var) {
                q2e q2eVar2 = new q2e(0, nffVar, nff.class, "onRetryLoadParks", "onRetryLoadParks()V", 0, (byte) 17);
                wceVar.R0(q2eVar2);
                objO3 = q2eVar2;
            }
            Function0 function4 = (Function0) ((dfh) objO3);
            boolean zJ3 = wceVar.j(nffVar);
            Object objO4 = wceVar.o0();
            if (zJ3 || objO4 == pk5Var) {
                q2e q2eVar3 = new q2e(0, nffVar, nff.class, "onShareClick", "onShareClick()V", 0, (byte) 18);
                wceVar.R0(q2eVar3);
                objO4 = q2eVar3;
            }
            Function0 function5 = (Function0) ((dfh) objO4);
            boolean zJ4 = wceVar.j(nffVar);
            Object objO5 = wceVar.o0();
            if (zJ4 || objO5 == pk5Var) {
                jv1 jv1Var = new jv1(2, nffVar, nff.class, "onParkClicked", "onParkClicked(JI)V", 0, (byte) 28);
                wceVar.R0(jv1Var);
                objO5 = jv1Var;
            }
            Function2 function6 = (Function2) ((dfh) objO5);
            boolean zJ5 = wceVar.j(nffVar);
            Object objO6 = wceVar.o0();
            if (zJ5 || objO6 == pk5Var) {
                yef yefVar = new yef(5, nffVar, nff.class, "onGuideCardClicked", "onGuideCardClicked-jsDwwAs(JLjava/lang/String;Lcom/qazaqtour/guides/landing/ui/GuidesLandingPageViewModel$GuideCardClickSource;Ljava/lang/Integer;Ljava/lang/Integer;)V", 0);
                wceVar.R0(yefVar);
                objO6 = yefVar;
            }
            c4e c4eVar = (c4e) ((dfh) objO6);
            boolean zJ6 = wceVar.j(nffVar);
            Object objO7 = wceVar.o0();
            if (zJ6 || objO7 == pk5Var) {
                q2e q2eVar4 = new q2e(0, nffVar, nff.class, "onGuideIndexViewed", "onGuideIndexViewed()V", 0, (byte) 19);
                wceVar.R0(q2eVar4);
                objO7 = q2eVar4;
            }
            ta20.m(lnhVar, function3, function4, function1, function2, function0, function5, function6, c4eVar, (Function0) ((dfh) objO7), wceVar, 27648);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        lnh lnhVar = (lnh) this.c;
        Function0 function0 = (Function0) this.d;
        c4e c4eVar = (c4e) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            ta20.i(lnhVar, function0, c4eVar, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        Function0 function0 = (Function0) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((agd) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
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
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mwr.v(R.string.hike_together_when, wceVar, 0);
            vlf.u.I(dpy.f(uq50.c0(R.string.hike_together_event_schedule, new Object[]{str, str2}, wceVar)), null, null, null, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            jy9.r.y(new bpy(R.string.hike_together_add_to_calendar), new bpy(R.string.hike_together_add_to_calendar), function0, null, xp3.SMALL, false, false, null, null, 0, 0, wceVar, 24576, 4072);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        zyu zyuVar = (zyu) this.c;
        erg ergVar = (erg) this.d;
        pog pogVar = (pog) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((s6w) obj).getClass();
        byte b = 0;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            o7l o7lVarV = szr.V(l7l.b, zyuVar, 14);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarV, y29.G);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            woy woyVar = ergVar.a;
            uiy uiyVar = uiy.Size200;
            boolean zJ = wceVar.j(pogVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new wog(pogVar, b);
                wceVar.R0(objO0);
            }
            vlfVar.z(woyVar, uiyVar, null, null, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1916);
            drg drgVar = ergVar.b;
            if (drgVar instanceof crg) {
                wceVar.F0(-2123958640);
                wceVar.w(false);
            } else {
                if (!(drgVar instanceof brg)) {
                    throw yjx.p(wceVar, -2123962249, false);
                }
                wceVar.F0(-1418075780);
                boolean z = ergVar.c;
                boolean zJ2 = wceVar.j(pogVar) | wceVar.j(ergVar);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new y2e((Object) pogVar, (Object) ergVar, (byte) 17);
                    wceVar.R0(objO1);
                }
                zvz.p(z, (Function0) objO1, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        kpf kpfVar = (kpf) this.c;
        pog pogVar = (pog) this.d;
        e1i e1iVar = (e1i) this.e;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((exh) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zJ = wceVar.j(pogVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                sog sogVar = new sog(0, pogVar, pog.class, "onVideoLoadSuccess", "onVideoLoadSuccess()V", 0, (byte) 9);
                wceVar.R0(sogVar);
                objO0 = sogVar;
            }
            dfh dfhVar = (dfh) objO0;
            boolean zJ2 = wceVar.j(pogVar);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new sog(0, pogVar, pog.class, "onVideoLoadFailure", "onVideoLoadFailure()V", 0, (byte) 10);
                wceVar.R0(objO1);
            }
            dfh dfhVar2 = (dfh) objO1;
            boolean zJ3 = wceVar.j(pogVar);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                sog sogVar2 = new sog(0, pogVar, pog.class, "onVideoPlay", "onVideoPlay()V", 0, (byte) 11);
                wceVar.R0(sogVar2);
                objO2 = sogVar2;
            }
            dfh dfhVar3 = (dfh) objO2;
            boolean zJ4 = wceVar.j(pogVar);
            Object objO3 = wceVar.o0();
            if (zJ4 || objO3 == pk5Var) {
                sog sogVar3 = new sog(0, pogVar, pog.class, "onVideoPause", "onVideoPause()V", 0, (byte) 12);
                wceVar.R0(sogVar3);
                objO3 = sogVar3;
            }
            tb20.k(kpfVar, e1iVar, (Function0) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function0) ((dfh) objO3), null, wceVar, 384);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        double d;
        CommunityFeedPagesFragment communityFeedPagesFragment;
        uy6 uy6Var;
        Function0 function0;
        gl7 gl7Var;
        wce wceVar;
        boolean z;
        float f;
        double d2;
        boolean z2;
        byte b = this.b;
        Unit unit = null;
        byte b2 = 2;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                nev nevVar = (nev) obj6;
                Function1 function1 = (Function1) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new k9(uhlVar, (byte) 2);
                        wceVar2.R0(objO0);
                    }
                    cm60.f(nevVar, function1, (Function0) objO0, wceVar2, 384);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 1:
                to6 to6Var = (to6) obj6;
                ks ksVar = (ks) obj5;
                Function2 function2 = (Function2) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    Object objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = u.d(wceVar3);
                    }
                    lgl lglVar = (lgl) objO1;
                    boolean zJ = wceVar3.j(to6Var) | wceVar3.h(ksVar);
                    Object objO2 = wceVar3.o0();
                    if (zJ || objO2 == pk5Var) {
                        objO2 = new pb(to6Var, ksVar, (byte) 3);
                        wceVar3.R0(objO2);
                    }
                    o7l o7lVarB = b.b(o7lVarD, lglVar, null, false, null, null, (Function0) objO2, 28);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarB);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    function2.invoke(wceVar3, 0);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 2:
                p90 p90Var = (p90) obj6;
                Function1 function3 = (Function1) obj5;
                Function0 function4 = (Function0) obj4;
                Function0 function5 = (Function0) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                function5.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).j(function5) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    pjf.b(p90Var, p90Var.e, function3, function4, function5, l7l.b, wceVar4, (iIntValue3 << 12) & 57344);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 3:
                Function2 function6 = (Function2) obj6;
                gh5 gh5Var = (gh5) obj5;
                y3e y3eVar = (y3e) obj4;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h42 h42Var = al6.b;
                ja3 ja3Var = jy9.m;
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).h(jduVar) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    if (function6 == null) {
                        wceVar5.F0(-1394361313);
                        e78.d(wceVar5, fk1.a);
                        wceVar5.w(false);
                        d = 0.5d;
                    } else {
                        wceVar5.F0(-1394295686);
                        o7l o7lVar = fk1.b;
                        idu iduVarA = hdu.a(h42Var, ja3Var, wceVar5, 48);
                        int iQ0 = al6.q0(wceVar5);
                        q2q q2qVarP2 = wceVar5.p();
                        o7l o7lVarF2 = e78.F(wceVar5, o7lVar);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar5.J0();
                        d = 0.5d;
                        if (wceVar5.S) {
                            wceVar5.o(vuhVar2);
                        } else {
                            wceVar5.U0();
                        }
                        h7z.f(wceVar5, iduVarA, ik5.g);
                        h7z.f(wceVar5, q2qVarP2, ik5.f);
                        wa1 wa1Var = ik5.j;
                        if (wceVar5.S || !Intrinsics.f(wceVar5.o0(), Integer.valueOf(iQ0))) {
                            u.z(iQ0, wceVar5, iQ0, wa1Var);
                        }
                        h7z.f(wceVar5, o7lVarF2, ik5.d);
                        bx9 bx9Var = ka6.a;
                        long j = ((vz4) wceVar5.n(wa6.a)).a;
                        isg.b(bx9Var.a(Float.valueOf((!((t05) wceVar5.n(u05.a)).g() ? ((double) uq50.R(j)) < 0.5d : ((double) uq50.R(j)) > 0.5d) ? 0.87f : 1.0f)), function6, wceVar5, 8);
                        wceVar5.w(true);
                        wceVar5.w(false);
                    }
                    o7l o7lVarA = jduVar.a(1.0f, phw.c(l7lVar, 1.0f), true);
                    idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar5, 48);
                    int iQ1 = al6.q0(wceVar5);
                    q2q q2qVarP3 = wceVar5.p();
                    o7l o7lVarF3 = e78.F(wceVar5, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar3);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, iduVarA2, ik5.g);
                    h7z.f(wceVar5, q2qVarP3, ik5.f);
                    wa1 wa1Var2 = ik5.j;
                    if (wceVar5.S || !Intrinsics.f(wceVar5.o0(), Integer.valueOf(iQ1))) {
                        u.z(iQ1, wceVar5, iQ1, wa1Var2);
                    }
                    h7z.f(wceVar5, o7lVarF3, ik5.d);
                    wmy.a(((q510) wceVar5.n(r510.b)).f, szr.K(1206983395, wceVar5, new ux(gh5Var, (byte) (1 == true ? 1 : 0))), wceVar5, 48);
                    wceVar5.w(true);
                    bx9 bx9Var2 = ka6.a;
                    long j2 = ((vz4) wceVar5.n(wa6.a)).a;
                    isg.b(bx9Var2.a(Float.valueOf((!((t05) wceVar5.n(u05.a)).g() ? ((double) uq50.R(j2)) < d : ((double) uq50.R(j2)) > d) ? 0.6f : 0.74f)), szr.K(-1033635954, wceVar5, new ek1(y3eVar, (byte) 0)), wceVar5, 56);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 4:
                Function1 function7 = (Function1) obj5;
                b42 b42Var = (b42) obj6;
                u22 u22Var = (u22) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar6, 0);
                    int iHashCode2 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP4 = wceVar6.p();
                    o7l o7lVarF4 = e78.F(wceVar6, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar4);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP4, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF4, ik5.d);
                    boolean zH = wceVar6.h(function7);
                    Object objO3 = wceVar6.o0();
                    if (zH || objO3 == pk5Var) {
                        objO3 = new qq(function7, (byte) 10);
                        wceVar6.R0(objO3);
                    }
                    o7l o7lVarF5 = eo1.F(l7lVar, (Function1) objO3);
                    zfx.b.getClass();
                    float f2 = y29.G;
                    o7l o7lVarF0 = ut3.F0(o7lVarF5, f2);
                    b32 b32Var = b42Var.d;
                    boolean zH2 = wceVar6.h(u22Var);
                    Object objO4 = wceVar6.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new ha(0, u22Var, u22.class, "onAreaDownloadClick", "onAreaDownloadClick()V", 0, (byte) 21);
                        wceVar6.R0(objO4);
                    }
                    d0f.c(b32Var, (Function0) ((dfh) objO4), o7lVarF0, wceVar6, 0);
                    j62.i(phw.e(l7lVar, 1.0f), gz8.d.d(wceVar6), 0.0f, wceVar6, 6, 12);
                    jwo.t(l7lVar, f2, wceVar6, true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 5:
                sm3 sm3Var = (sm3) obj5;
                wdv wdvVar = (wdv) obj4;
                if (obj6 != um3.l) {
                    rzi.B(sm3Var.c, obj6, wdvVar.b);
                }
                return Unit.a;
            case 6:
                zy4 zy4Var = (zy4) obj6;
                String str = (String) obj5;
                l29 l29Var = l29.d;
                viy viyVar = (viy) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    vlf.u.J(dpy.f(str), ut3.J0(l7l.b, 0.0f, 0.0f, zy4Var.m679getPaddingEndD9Ej5fM(), 0.0f, 11), new uhy(3), l29Var, viyVar, 0, 0, null, null, null, wceVar7, 0, 992);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                CommunityFeedPagesFragment communityFeedPagesFragment2 = (CommunityFeedPagesFragment) obj6;
                w5x w5xVar = (w5x) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                ((jdu) obj).getClass();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ja3 ja3Var2 = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA3 = hdu.a(new j42(y29.D, true, new b31((byte) 25)), ja3Var2, wceVar8, 48);
                    int iHashCode3 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP5 = wceVar8.p();
                    o7l o7lVarF6 = e78.F(wceVar8, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar5);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, iduVarA3, ik5.g);
                    h7z.f(wceVar8, q2qVarP5, ik5.f);
                    h7z.b(wceVar8, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar8, ik5.k);
                    h7z.f(wceVar8, o7lVarF6, ik5.d);
                    boolean z3 = ((j75) w5xVar.getValue()).a;
                    boolean zJ2 = wceVar8.j(communityFeedPagesFragment2);
                    Object objO5 = wceVar8.o0();
                    if (zJ2 || objO5 == pk5Var) {
                        communityFeedPagesFragment = communityFeedPagesFragment2;
                        jg2 jg2Var = new jg2(0, communityFeedPagesFragment, CommunityFeedPagesFragment.class, "onNotificationsClicked", "onNotificationsClicked()V", 0, (byte) 14);
                        wceVar8.R0(jg2Var);
                        objO5 = jg2Var;
                    } else {
                        communityFeedPagesFragment = communityFeedPagesFragment2;
                    }
                    rzi.i(0, wceVar8, null, (Function0) ((dfh) objO5), z3);
                    isg.b(c4z.a.a((q5z) communityFeedPagesFragment.A.getValue()), szr.K(1137635064, wceVar8, new v65(communityFeedPagesFragment, w5xVar2)), wceVar8, 48);
                    wceVar8.w(true);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                List list = (List) obj6;
                tfg tfgVar = (tfg) obj5;
                s80 s80Var = (s80) obj4;
                exh exhVar = (exh) obj;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                exhVar.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((wce) rk5Var8).h(exhVar) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    egc.j.r(tfgVar, exh.a(exhVar, l7lVar, null, 7), s80Var, isg.d0(list), c9g.b, wceVar9, 1769472, 4);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                uy6 uy6Var2 = (uy6) obj6;
                uhl uhlVar2 = (uhl) obj4;
                hqw hqwVar = (hqw) obj5;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    qx6 qx6Var = ((vy6) uhlVar2.getValue()).b;
                    boolean zJ3 = wceVar10.j(uy6Var2);
                    Object objO6 = wceVar10.o0();
                    if (zJ3 || objO6 == pk5Var) {
                        ft4 ft4Var = new ft4(1, uy6Var2, uy6.class, "onCropRangeChange", "onCropRangeChange(Lkotlin/ranges/ClosedFloatingPointRange;)V", 0, (byte) 17);
                        wceVar10.R0(ft4Var);
                        objO6 = ft4Var;
                    }
                    Function1 function8 = (Function1) ((dfh) objO6);
                    Object objO7 = wceVar10.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new g32(hqwVar, (byte) 7);
                        wceVar10.R0(objO7);
                    }
                    c0f.f(qx6Var, function8, cn3.n0(l7lVar, (Function1) objO7), wceVar10, 384);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                uy6 uy6Var3 = (uy6) obj6;
                w5x w5xVar3 = (w5x) obj5;
                uhl uhlVar3 = (uhl) obj4;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar11 = (wce) rk5Var10;
                if (wceVar11.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    guj gujVar = (guj) w5xVar3.getValue();
                    vx6 vx6Var = ((vy6) uhlVar3.getValue()).l;
                    boolean zJ4 = wceVar11.j(uy6Var3);
                    Object objO8 = wceVar11.o0();
                    if (zJ4 || objO8 == pk5Var) {
                        uy6Var = uy6Var3;
                        oy5 oy5Var = new oy5(0, uy6Var, uy6.class, "onErrorToastDismiss", "onErrorToastDismiss()V", 0, (byte) 29);
                        wceVar11.R0(oy5Var);
                        objO8 = oy5Var;
                    } else {
                        uy6Var = uy6Var3;
                    }
                    Function0 function9 = (Function0) ((dfh) objO8);
                    boolean zJ5 = wceVar11.j(uy6Var);
                    Object objO9 = wceVar11.o0();
                    if (zJ5 || objO9 == pk5Var) {
                        jy6 jy6Var = new jy6(0, uy6Var, uy6.class, "onRecenterClick", "onRecenterClick()V", 0, (byte) 0);
                        wceVar11.R0(jy6Var);
                        objO9 = jy6Var;
                    }
                    khg.f(gujVar, vx6Var, function9, (Function0) ((dfh) objO9), phw.e(l7lVar, 1.0f), wceVar11, 24576);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                w5x w5xVar4 = (w5x) obj6;
                rj7 rj7Var = (rj7) obj5;
                lf7 lf7Var = (lf7) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar12 = (wce) rk5Var11;
                if (wceVar12.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    ml6.g(w5xVar4, rj7Var.e, lf7Var, null, wceVar12, 0);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                e2v e2vVar = (e2v) obj6;
                o6v o6vVar = (o6v) obj5;
                Function0 function10 = (Function0) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar13 = (wce) rk5Var12;
                if (wceVar13.t0(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    r6v r6vVar = o6v.m;
                    wv7.e(e2vVar, o6vVar, function10, wceVar13, 72);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 13:
                ag7 ag7Var = (ag7) obj6;
                rj7 rj7Var2 = (rj7) obj5;
                hqw hqwVar2 = (hqw) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar14 = (wce) rk5Var13;
                if (wceVar14.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    tfg tfgVar2 = ag7Var.d;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    Object objO10 = wceVar14.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new g32(hqwVar2, (byte) 12);
                        wceVar14.R0(objO10);
                    }
                    gn1.z((Function1) objO10, tfgVar2, rj7Var2, o7lVarE, wceVar14, 3078);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 14:
                gl7 gl7Var2 = (gl7) obj6;
                owy owyVar = (owy) obj5;
                Function0 function11 = (Function0) obj4;
                od1 od1Var = (od1) obj;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                od1Var.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= (iIntValue14 & 8) == 0 ? ((wce) rk5Var14).h(od1Var) : ((wce) rk5Var14).j(od1Var) ? 4 : 2;
                }
                wce wceVar15 = (wce) rk5Var14;
                if (wceVar15.t0(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    Integer num = gl7Var2.c;
                    if (num == null) {
                        wceVar15.F0(582562210);
                        wceVar15.w(false);
                        function0 = function11;
                        gl7Var = gl7Var2;
                        wceVar = wceVar15;
                    } else {
                        wceVar15.F0(582562211);
                        function0 = function11;
                        gl7Var = gl7Var2;
                        wceVar = wceVar15;
                        j62.p(owyVar, gl7Var, num.intValue(), function0, wceVar, 8);
                        wceVar.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar.F0(582878194);
                        if (gl7Var instanceof dl7) {
                            wceVar.F0(-1791458681);
                            j62.r((dl7) gl7Var, owyVar, function0, wceVar, 64);
                            z = false;
                            wceVar.w(false);
                        } else {
                            z = false;
                            if (gl7Var instanceof zk7) {
                                wceVar.F0(299630988);
                                wceVar.w(false);
                            } else {
                                if (!(gl7Var instanceof sk7) && !(gl7Var instanceof uk7) && !(gl7Var instanceof vk7) && !(gl7Var instanceof wk7) && !(gl7Var instanceof xk7) && !(gl7Var instanceof yk7) && !(gl7Var instanceof al7) && !(gl7Var instanceof bl7) && !(gl7Var instanceof cl7) && !(gl7Var instanceof el7) && !(gl7Var instanceof fl7)) {
                                    throw yjx.p(wceVar, -1791461197, false);
                                }
                                wceVar.F0(-1791420605);
                                j62.u(gl7Var, owyVar, function0, wceVar, 64);
                                z = false;
                                wceVar.w(false);
                            }
                        }
                        wceVar.w(z);
                    } else {
                        wceVar.F0(1819908261);
                        wceVar.w(false);
                    }
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 15:
                final n89 n89Var = (n89) obj6;
                final Function1 function12 = (Function1) obj5;
                final Function1 function13 = (Function1) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue15 & 6) == 0) {
                    iIntValue15 |= ((wce) rk5Var15).h(ik3Var) ? 4 : 2;
                }
                wce wceVar16 = (wce) rk5Var15;
                if (wceVar16.t0(iIntValue15 & 1, (iIntValue15 & 19) != 18)) {
                    float fC = ik3Var.c() / 2.0f;
                    xp3 xp3Var = xp3.MEDIUM;
                    r89 r89Var = n89Var.a;
                    p89 p89Var = r89Var.b;
                    String strD0 = uq50.d0(wceVar16, p89Var.o);
                    mx8 mx8Var = zfx.a;
                    ioy ioyVarR = vlf.R(null, l29.d, ujy.b, xp3Var.getTextSize(), new tbi(0, qbi.b, 0), null, 1, wceVar16, 196998);
                    float fMo568getMeasurementD9Ej5fM = m8g.Small.mo568getMeasurementD9Ej5fM();
                    zfx.b.getClass();
                    float fM672getPaddingHorizontalD9Ej5fM = (xp3Var.m672getPaddingHorizontalD9Ej5fM() * 2.0f) + xp3Var.m672getPaddingHorizontalD9Ej5fM() + ((j39) wceVar16.n(lm5.h)).p0((int) (lny.a(f9j.z(wceVar16), strD0, ioyVarR, 0, 0L, 1020).c >> 32)) + fMo568getMeasurementD9Ej5fM + y29.D;
                    if (fp9.a(fM672getPaddingHorizontalD9Ej5fM, fC) > 0) {
                        fM672getPaddingHorizontalD9Ej5fM = fC;
                    }
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    idu iduVarA4 = hdu.a(new j42(y29.C, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar16, 48);
                    int iHashCode4 = Long.hashCode(wceVar16.T);
                    q2q q2qVarP6 = wceVar16.p();
                    o7l o7lVarF7 = e78.F(wceVar16, o7lVarE2);
                    jk5.j0.getClass();
                    vuh vuhVar6 = ik5.b;
                    wceVar16.J0();
                    if (wceVar16.S) {
                        wceVar16.o(vuhVar6);
                    } else {
                        wceVar16.U0();
                    }
                    h7z.f(wceVar16, iduVarA4, ik5.g);
                    h7z.f(wceVar16, q2qVarP6, ik5.f);
                    h7z.b(wceVar16, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar16, ik5.k);
                    h7z.f(wceVar16, o7lVarF7, ik5.d);
                    iym iymVar = r89Var.a;
                    if (iymVar instanceof p89) {
                        wceVar16.F0(1966872889);
                        p89 p89Var2 = (p89) iymVar;
                        boolean z4 = p89Var2.q;
                        o7l o7lVarS = phw.s(l7lVar, fC, ik3Var.c() - fM672getPaddingHorizontalD9Ej5fM);
                        boolean zH3 = wceVar16.h(function12) | wceVar16.h(n89Var);
                        f = Float.MAX_VALUE;
                        Object objO11 = wceVar16.o0();
                        if (zH3 || objO11 == pk5Var) {
                            z2 = false;
                            final Object[] objArr = null == true ? 1 : 0;
                            objO11 = new Function0() { // from class: l89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b3 = objArr;
                                    n89 n89Var2 = n89Var;
                                    Function1 function14 = function12;
                                    switch (b3) {
                                        case 0:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                        case 1:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                        default:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar16.R0(objO11);
                        } else {
                            z2 = false;
                        }
                        uwm.e(p89Var2, (Function0) objO11, o7lVarS, z4, wceVar16, 0, 0);
                        wceVar16.w(z2);
                        d2 = 0.0d;
                    } else {
                        f = Float.MAX_VALUE;
                        if (!(iymVar instanceof q89)) {
                            throw yjx.p(wceVar16, 617633864, false);
                        }
                        wceVar16.F0(1967481140);
                        d2 = 0.0d;
                        if (1.0f <= 0.0d) {
                            emg.a("invalid weight; must be greater than zero");
                        }
                        o7l o7lVarS2 = phw.s(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), fC, ik3Var.c() - fM672getPaddingHorizontalD9Ej5fM);
                        efr efrVar = new efr(new bpy(iymVar.A()), ((q89) iymVar).o, dx8.r, 24);
                        boolean zH4 = wceVar16.h(function12) | wceVar16.h(n89Var);
                        Object objO12 = wceVar16.o0();
                        if (zH4 || objO12 == pk5Var) {
                            final char c = 1 == true ? 1 : 0;
                            objO12 = new Function0() { // from class: l89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b3 = c;
                                    n89 n89Var2 = n89Var;
                                    Function1 function14 = function12;
                                    switch (b3) {
                                        case 0:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                        case 1:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                        default:
                                            function14.invoke(n89Var2.a.c);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar16.R0(objO12);
                        }
                        r2j.m(efrVar, (Function0) objO12, o7lVarS2, wceVar16, 8);
                        wceVar16.w(false);
                    }
                    boolean zH5 = wceVar16.h(function13) | wceVar16.h(n89Var);
                    Object objO13 = wceVar16.o0();
                    if (zH5 || objO13 == pk5Var) {
                        final byte b3 = 2;
                        objO13 = new Function0() { // from class: l89
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                n89 n89Var2 = n89Var;
                                Function1 function14 = function13;
                                switch (b4) {
                                    case 0:
                                        function14.invoke(n89Var2.a.c);
                                        break;
                                    case 1:
                                        function14.invoke(n89Var2.a.c);
                                        break;
                                    default:
                                        function14.invoke(n89Var2.a.c);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar16.R0(objO13);
                    }
                    Function0 function14 = (Function0) objO13;
                    o7l o7lVarS3 = phw.s(l7lVar, fM672getPaddingHorizontalD9Ej5fM, fC);
                    if (1.0f <= d2) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    uwm.e(p89Var, function14, o7lVarS3.d(new uvh(1.0f > f ? f : 1.0f, true)), false, wceVar16, 0, 8);
                    wceVar16.w(true);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 16:
                t600 t600Var = (t600) obj6;
                s600 s600Var = (s600) obj5;
                Function0 function15 = (Function0) obj4;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar17 = (wce) rk5Var16;
                if (wceVar17.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    o600 o600Var = t600Var.b;
                    Object objO14 = wceVar17.o0();
                    if (objO14 == pk5Var) {
                        objO14 = new y89(b2);
                        wceVar17.R0(objO14);
                    }
                    oo3.b(o600Var, null, (Function1) objO14, null, "UgcDifficultyAnimatedSheetContent", null, szr.K(-797550538, wceVar17, new nb((Object) t600Var, (Object) s600Var, (Object) function15, (byte) 5)), wceVar17, 1597832, 42);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 17:
                tfg tfgVar3 = (tfg) obj6;
                Integer num2 = (Integer) obj5;
                uab uabVar = (uab) obj4;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar18 = (wce) rk5Var17;
                if (wceVar18.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    hbb.l(tfgVar3, num2, uabVar, p45.X(l7lVar, hbb.b, null), wceVar18, 0, 0);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 18:
                return a(obj, obj2, obj3);
            case 19:
                return b(obj, obj2, obj3);
            case 20:
                return c(obj, obj2, obj3);
            case 21:
                return e(obj, obj2, obj3);
            case 22:
                return f(obj, obj2, obj3);
            case 23:
                return g(obj, obj2, obj3);
            case 24:
                return h(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return i(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return j(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return k(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return l(obj, obj2, obj3);
            default:
                pdi pdiVar = (pdi) obj5;
                o7l o7lVarX = (o7l) obj4;
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar19 = (wce) ((rk5) obj2);
                wceVar19.F0(-1592826597);
                long j3 = ((ufx) obj6).a(wceVar19, 0).a;
                j39 j39Var = (j39) wceVar19.n(lm5.h);
                float fX0 = j39Var.x0(1.0f);
                float fX1 = j39Var.x0(0.0f);
                if (pdiVar instanceof odi) {
                    wceVar19.F0(-1697992567);
                    wceVar19.w(false);
                } else {
                    if (!(pdiVar instanceof ndi)) {
                        throw yjx.p(wceVar19, -1697994379, false);
                    }
                    wceVar19.F0(-1098078199);
                    boolean zJ6 = wceVar19.j(pdiVar) | wceVar19.g(j3) | wceVar19.e(fX1) | wceVar19.e(fX0);
                    Object objO15 = wceVar19.o0();
                    if (zJ6 || objO15 == pk5Var) {
                        abc abcVar = new abc(pdiVar, j3, fX1, fX0);
                        wceVar19.R0(abcVar);
                        objO15 = abcVar;
                    }
                    o7lVarX = yg8.x(o7lVar2, (Function1) objO15);
                    wceVar19.w(false);
                }
                wceVar19.w(false);
                return o7lVarX;
        }
    }

    public /* synthetic */ pk(p90 p90Var, Function1 function1, Function0 function0) {
        this.b = (byte) 2;
        this.c = p90Var;
        this.d = function1;
        this.e = function0;
    }

    public /* synthetic */ pk(zyu zyuVar, erg ergVar, pog pogVar) {
        this.b = (byte) 27;
        this.c = zyuVar;
        this.d = ergVar;
        this.e = pogVar;
    }

    public /* synthetic */ pk(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ pk(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.d = obj3;
    }

    public /* synthetic */ pk(Function1 function1, b42 b42Var, u22 u22Var) {
        this.b = (byte) 4;
        this.d = function1;
        this.c = b42Var;
        this.e = u22Var;
    }
}
