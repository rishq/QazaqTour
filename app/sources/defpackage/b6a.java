package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.b;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b6a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b6a(t5b t5bVar, v4b v4bVar, cd20 cd20Var) {
        this.b = (byte) 3;
        this.c = t5bVar;
        this.d = cd20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [xnh] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        q4b p4bVar;
        Map map;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 1;
        ?? xnhVar = 0;
        xh00 xh00Var = null;
        xnhVar = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((hw6) obj).getClass();
                return ((t5a) obj3).c.a((EmbeddedUpsell.SelfManaged) obj2);
            case 1:
                eaz eazVar = (eaz) obj3;
                i7a i7aVar = (i7a) obj2;
                h7a h7aVar = (h7a) obj;
                h7aVar.getClass();
                LinkedHashMap linkedHashMap = h7aVar.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.f(((g7a) entry.getKey()).a, eazVar)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    i7aVar.s(h7aVar, (g7a) entry2.getKey(), true);
                    linkedHashMap.remove(entry2.getKey());
                }
                return Unit.a;
            case 2:
                tfg tfgVar = (tfg) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 11), new gh5(true, 2039820996, new g01(tfgVar, (a4e) obj2, (byte) 4)));
                return Unit.a;
            case 3:
                t5b t5bVar = (t5b) obj3;
                cd20 cd20Var = (cd20) obj2;
                l4b l4bVar = (l4b) obj;
                l4bVar.getClass();
                q4b q4bVar = l4bVar.d;
                if (q4bVar instanceof o4b) {
                    o4b o4bVar = (o4b) q4bVar;
                    List<p5b> list = o4bVar.a;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    for (p5b p5bVar : list) {
                        String str = p5bVar.a;
                        String key = cd20Var != null ? cd20Var.getKey() : null;
                        boolean zF = key == null ? Intrinsics.f(str, "Remote") : Intrinsics.f(str, key);
                        String str2 = p5bVar.a;
                        String str3 = p5bVar.c;
                        bah bahVar = p5bVar.d;
                        boolean z = p5bVar.e;
                        boolean z2 = p5bVar.f;
                        str2.getClass();
                        arrayList.add(new p5b(str2, zF, str3, bahVar, z, z2));
                    }
                    p4bVar = new o4b(arrayList, o4bVar.b);
                } else {
                    if (!(q4bVar instanceof p4b)) {
                        k530.a();
                        return null;
                    }
                    List list2 = t5bVar.d;
                    list2.getClass();
                    p4bVar = new p4b(list2);
                }
                q4b q4bVar2 = p4bVar;
                j4b j4bVar = l4bVar.a;
                boolean z3 = t5bVar.b;
                String str4 = t5bVar.g;
                String str5 = j4bVar.a;
                String str6 = j4bVar.b;
                String str7 = j4bVar.c;
                String str8 = j4bVar.d;
                String str9 = j4bVar.e;
                str5.getClass();
                str6.getClass();
                str7.getClass();
                str9.getClass();
                return l4b.a(l4bVar, new j4b(str5, str6, str7, str8, str9, str4, z3), null, q4bVar2, null, 22);
            case 4:
                String str10 = (String) obj;
                str10.getClass();
                dol.c((dol) obj3, new r6b(((o6b) obj2).a, str10), null, 6);
                return Unit.a;
            case 5:
                bmo bmoVar = (bmo) obj;
                bmoVar.getClass();
                ln1.f0((to6) obj3, null, null, new v6b((q3c) obj2, bmoVar, (Continuation) xnhVar, b3), 3);
                return Unit.a;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((uhl) obj2).setValue(bool);
                ((vi7) obj3).invoke(bool);
                return Unit.a;
            case 7:
                Function2 function2 = (Function2) obj2;
                String str11 = (String) obj;
                str11.getClass();
                rie rieVar = (rie) ((acb) obj3).invoke();
                if (rieVar != null) {
                    function2.invoke(str11, rieVar);
                }
                return Unit.a;
            case 8:
                ((Boolean) obj).getClass();
                ((Function1) obj3).invoke(Boolean.valueOf(!((jab) obj2).c));
                return Unit.a;
            case 9:
                Integer num = (Integer) obj;
                num.getClass();
                ((Function2) obj3).invoke(((rdv) obj2).a, num);
                return Unit.a;
            case 10:
                ExploreFragment exploreFragment = (ExploreFragment) obj3;
                qn10 qn10Var = (qn10) obj;
                dgh[] dghVarArr = ExploreFragment.O;
                qn10Var.getClass();
                tfj.i(exploreFragment.getTelemetry().a(), "ExploreFragment", "Upsell result " + qn10Var, null, 12);
                ((f7k) exploreFragment.n.getValue()).E6(new n6k((qlo) obj2, qn10Var, exploreFragment.c0().b()));
                return Unit.a;
            case 11:
                q3c q3cVar = (q3c) obj3;
                f9b f9bVar = (f9b) obj;
                f9bVar.getClass();
                q3cVar.getClass();
                ln1.f0(a930.G(q3cVar), null, null, new v6b((Object) q3cVar, (Object) f9bVar, (Continuation) xnhVar, (byte) 20), 3);
                ((uad) obj2).J4(z6d.a);
                return Unit.a;
            case 12:
                q3c q3cVar2 = (q3c) obj3;
                qhb qhbVar = (qhb) obj2;
                ror rorVar = (ror) obj;
                rorVar.getClass();
                String str12 = rorVar.a;
                String str13 = rorVar.b;
                String str14 = rorVar.c;
                String str15 = rorVar.d;
                zor zorVar = q3cVar2.i.c;
                if (str12 != null && zorVar != null) {
                    String str16 = (String) zorVar.e.get(str14);
                    if (str16 == null) {
                        str16 = "";
                    }
                    String str17 = (String) zorVar.f.get(str15);
                    if (str17 == null) {
                        str17 = "";
                    }
                    if (str13 == null) {
                        str13 = "";
                    }
                    xnhVar = new xnh(str13, str12, str16, str17);
                }
                ?? r0 = xnhVar;
                if (r0 != 0) {
                    String str18 = r0.b;
                    joh johVar = (joh) new adb(1, q3cVar2, q3c.class, "findManagerByCode", "findManagerByCode(Ljava/lang/String;)Lcom/qazaqtour/overlays/ui/landboundaries/LandManager;", 0, (byte) 8).invoke(str18);
                    String str19 = r0.a;
                    if (johVar != null) {
                        str18 = johVar.b;
                    }
                    qhbVar.e.invoke(new doh(str19, str18, r0.c, r0.d));
                }
                return Unit.a;
            case 13:
                tmw tmwVar = (tmw) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((ekb) obj3).h.b(gsv.B(new elw(zBooleanValue)));
                ln1.f0(a930.G(tmwVar), null, null, new ojb(tmwVar, zBooleanValue, xnhVar, b2), 3);
                if (!zBooleanValue) {
                    e6x e6xVar = tmwVar.i;
                    Boolean bool2 = Boolean.TRUE;
                    e6xVar.getClass();
                    e6xVar.m(null, bool2);
                }
                return Unit.a;
            case 14:
                tmw tmwVar2 = (tmw) obj3;
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                boolean zBooleanValue2 = ((Boolean) ((acb) obj2).invoke()).booleanValue();
                y1x y1xVar = tmwVar2.k;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                tmwVar2.k = ln1.f0(a930.G(tmwVar2), tmwVar2.g, null, new ojb(tmwVar2, zBooleanValue2, xnhVar, b3), 2);
                return new zjb(r8iVar, tmwVar2, (byte) 0);
            case 15:
                vzf vzfVar = (vzf) obj3;
                int iIntValue = ((Integer) obj).intValue();
                es0 es0Var = (es0) ((z7b) obj2).invoke();
                vzfVar.getClass();
                es0Var.getClass();
                vzfVar.f.c("", es0Var, ks0.TripPlanner, null, new w1v(iIntValue, null, 14), null, null);
                vzfVar.l.a(uh0.SearchResultClicked);
                dl20 dl20Var = vzfVar.c;
                qxa qxaVar = dl20Var.c;
                pzf pzfVar = pzf.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(pzfVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) pzfVar, (Continuation) xnhVar, (byte) 29), 3);
                return Unit.a;
            case 16:
                hvb hvbVar = (hvb) obj3;
                i7w i7wVar = (i7w) obj2;
                sx5 sx5Var = hvbVar.e;
                k7w k7wVarU4 = hvbVar.U4();
                sx5Var.getClass();
                k7wVarU4.getClass();
                i7wVar.getClass();
                aub aubVar = i7wVar.a;
                if (aubVar instanceof ytb) {
                    map = j7w.c;
                } else if (i7wVar.c) {
                    map = j7w.b;
                } else if (i7wVar.b) {
                    map = j7w.d;
                } else {
                    map = aubVar instanceof xtb ? j7w.e : j7w.a;
                }
                return k7w.c(k7wVarU4, null, map, 0, 0, 0, false, 123);
            case 17:
                ruc rucVar = (ruc) obj3;
                osc oscVar = (osc) obj2;
                p7b p7bVar = (p7b) obj;
                p7bVar.getClass();
                if (rucVar instanceof quc) {
                    xh00Var = ((quc) rucVar).c;
                } else if (oscVar instanceof nsc) {
                    xh00Var = xh00.RecentlyViewed;
                }
                p7bVar.l = xh00Var;
                return Unit.a;
            case 18:
                q3c q3cVar3 = (q3c) obj3;
                ((r3c) obj).getClass();
                return r3c.m(q3cVar3.U4(), null, null, null, null, false, null, null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, v6d.a(q3cVar3.U4().y, (se8) obj2, false, null, 6), 16777215);
            case 19:
                q3c q3cVar4 = (q3c) obj3;
                Map map2 = (Map) obj2;
                ug5 ug5Var = q3cVar4.l;
                r3c r3cVarU4 = q3cVar4.U4();
                ug5Var.getClass();
                r3cVarU4.getClass();
                map2.getClass();
                return r3c.m(r3cVarU4, null, null, null, null, false, null, null, false, false, null, map2, null, null, false, false, null, false, false, false, null, null, null, null, 33553407);
            case 20:
                q3c q3cVar5 = (q3c) obj3;
                return r3c.m(q3cVar5.U4(), null, null, null, null, false, null, null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, v6d.a(q3cVar5.U4().y, null, false, (mf00) obj2, 3), 16777215);
            case 21:
                q3c q3cVar6 = (q3c) obj3;
                ug5 ug5Var2 = q3cVar6.l;
                r3c r3cVarU5 = q3cVar6.U4();
                ug5Var2.getClass();
                r3cVarU5.getClass();
                return r3c.m(r3cVarU5, null, null, null, null, false, null, null, false, false, CollectionsKt.t0(r3cVarU5.k, (String) obj2), null, null, null, false, false, null, false, false, false, null, null, null, null, 33553919);
            case 22:
                ji6 ji6Var = (ji6) obj3;
                jpi jpiVar = ((pbc) obj2).a;
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                if (ji6Var instanceof li6) {
                    ksj ksjVar = ((li6) ji6Var).a;
                    return jpiVar.k0(fy10Var.getLocalId(), ksjVar.a.b(), ksjVar.p ? r020.b.Recording : r020.b.Map);
                }
                if (ji6Var instanceof ki6) {
                    return jpiVar.k0(fy10Var.getLocalId(), ((ki6) ji6Var).a.b.a.b(), r020.b.Recording);
                }
                return ji6Var instanceof mi6 ? jpiVar.j0(fy10Var.getLocalId(), ((mi6) ji6Var).a.b.a) : he5.b;
            case 23:
                Function2 function3 = (Function2) obj3;
                ca3 ca3Var = (ca3) obj2;
                bec becVar = (bec) obj;
                becVar.getClass();
                if (becVar instanceof aec) {
                    aa3 aa3Var = (aa3) function3.invoke(ca3Var, ((aec) becVar).b);
                    aa3Var.getClass();
                    return new aec(aa3Var);
                }
                if (becVar.equals(zdc.b)) {
                    return becVar;
                }
                k530.a();
                return null;
            case 24:
                List list3 = (List) obj3;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(list3.size(), null, new sk(list3, (byte) 14), new gh5(true, 2039820996, new g01(list3, (e1i) obj2, (byte) 5)));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                pkc pkcVar = (pkc) obj3;
                ((Integer) obj).getClass();
                pkcVar.g.z(((idg) obj2).b, Integer.valueOf(pkcVar.f), false);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                b8v b8vVar = (b8v) obj3;
                FirstPartyReviewsFragment firstPartyReviewsFragment = (FirstPartyReviewsFragment) obj2;
                xvh xvhVar = firstPartyReviewsFragment.n;
                qyi qyiVar = (qyi) obj;
                dgh[] dghVarArr2 = FirstPartyReviewsFragment.o;
                if (qyiVar != null) {
                    if (qyiVar instanceof nyi) {
                        b8vVar.x((List) firstPartyReviewsFragment.m.getValue(), true);
                    } else if (qyiVar instanceof myi) {
                        b8vVar.x(a.c((ien) xvhVar.getValue()), true);
                    } else if (qyiVar instanceof kyi) {
                        List list4 = (List) ((kyi) qyiVar).a;
                        if (list4.isEmpty()) {
                            b8vVar.x(a.c((ien) xvhVar.getValue()), true);
                        } else {
                            hnt hntVar = (hnt) firstPartyReviewsFragment.j.getValue();
                            omt omtVar = omt.FirstPartyReviews;
                            Context contextRequireContext = firstPartyReviewsFragment.requireContext();
                            contextRequireContext.getClass();
                            hntVar.B6(list4, omtVar, contextRequireContext);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                b bVar = (b) obj3;
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                ln1.f0(a930.G(bVar), null, null, new z1c((Object) bVar, (Object) b40Var, (Object) new n3l(((t60) obj2).l.b.a), (Continuation) null, (byte) 9), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((lgl) obj3).b((fvg) obj2);
                return Unit.a;
            default:
                ztd ztdVar = (ztd) obj3;
                q5z q5zVar = (q5z) obj2;
                r8i r8iVar2 = (r8i) obj;
                r8iVar2.getClass();
                zt9 zt9Var = ztdVar.g;
                zt9Var.getClass();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                zt9Var.f = aaaVar;
                zdk zdkVar = (zdk) zt9Var.c;
                zdkVar.c = jaa.b;
                ((LinkedHashMap) zdkVar.d).clear();
                ((LinkedHashMap) zdkVar.e).clear();
                ((duy) ((g4y) zt9Var.e)).getClass();
                zt9Var.g = Long.valueOf(SystemClock.elapsedRealtime());
                if (ztdVar.h) {
                    ztdVar.B6(ftd.a);
                }
                ztdVar.h = true;
                q5zVar.G6();
                return new psd(r8iVar2, ztdVar, b2);
        }
    }

    public /* synthetic */ b6a(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
