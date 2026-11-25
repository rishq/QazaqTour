package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m2k implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ m2k(e1i e1iVar, cso csoVar, ptz ptzVar, hb1 hb1Var, xxu xxuVar, Function1 function1, aoz aozVar, o7l o7lVar, goz gozVar, boolean z, z340 z340Var, boolean z2, coz cozVar, doz dozVar, boz bozVar, xyz xyzVar, ypq ypqVar, hoz hozVar, w5x w5xVar, sqw sqwVar) {
        this.g = e1iVar;
        this.h = csoVar;
        this.i = ptzVar;
        this.j = hb1Var;
        this.k = xxuVar;
        this.c = function1;
        this.l = aozVar;
        this.d = o7lVar;
        this.m = gozVar;
        this.e = z;
        this.n = z340Var;
        this.f = z2;
        this.o = cozVar;
        this.p = dozVar;
        this.q = bozVar;
        this.r = xyzVar;
        this.s = ypqVar;
        this.t = hozVar;
        this.u = w5xVar;
        this.v = sqwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.s;
        Object obj7 = this.r;
        Object obj8 = this.q;
        Object obj9 = this.p;
        Object obj10 = this.o;
        Object obj11 = this.n;
        Object obj12 = this.m;
        Object obj13 = this.l;
        Object obj14 = this.k;
        Object obj15 = this.j;
        Object obj16 = this.i;
        Object obj17 = this.h;
        Object obj18 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                e9j.w((h4k) obj18, this.c, (Function1) obj17, (Function1) obj16, (Function1) obj15, (Function1) obj14, (Function0) obj12, this.e, this.f, (i1r) obj4, (Function0) obj11, (Function0) obj10, this.d, (u1o) obj3, (Function0) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function1) obj13, (rk5) obj, p45.i0(9));
                break;
            default:
                e1i e1iVar = (e1i) obj18;
                cso csoVar = (cso) obj17;
                final ptz ptzVar = (ptz) obj16;
                final hb1 hb1Var = (hb1) obj15;
                final xxu xxuVar = (xxu) obj14;
                final aoz aozVar = (aoz) obj13;
                final goz gozVar = (goz) obj12;
                final z340 z340Var = (z340) obj11;
                final coz cozVar = (coz) obj10;
                final doz dozVar = (doz) obj9;
                final boz bozVar = (boz) obj8;
                final xyz xyzVar = (xyz) obj7;
                final ypq ypqVar = (ypq) obj6;
                final hoz hozVar = (hoz) obj5;
                final w5x w5xVar = (w5x) obj4;
                final sqw sqwVar = (sqw) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    boolean zH = wceVar.h(ptzVar) | wceVar.j(hb1Var) | wceVar.j(xxuVar);
                    final Function1 function1 = this.c;
                    boolean zH2 = zH | wceVar.h(function1) | wceVar.j(aozVar);
                    final o7l o7lVar = this.d;
                    boolean zH3 = zH2 | wceVar.h(o7lVar) | wceVar.j(gozVar);
                    final boolean z = this.e;
                    boolean zI = zH3 | wceVar.i(z) | wceVar.h(z340Var);
                    final boolean z2 = this.f;
                    boolean zI2 = zI | wceVar.i(z2);
                    Object objO0 = wceVar.o0();
                    if (zI2 || objO0 == qk5.a) {
                        objO0 = new Function1() { // from class: ftz
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj19) {
                                m0i m0iVar = (m0i) obj19;
                                m0iVar.getClass();
                                final ptz ptzVar2 = ptzVar;
                                final tfg tfgVar = ptzVar2.a.d;
                                ptv ptvVar = new ptv();
                                if (!(ptzVar2.o instanceof rux)) {
                                    ptvVar.add(r100.a);
                                }
                                jrq jrqVar = ptzVar2.n;
                                if (!(jrqVar instanceof grq)) {
                                    jrqVar.getClass();
                                    if (!(jrqVar instanceof irq) || ((irq) jrqVar).a.isEmpty()) {
                                        ptvVar.add(j100.a);
                                    }
                                }
                                if (ptzVar2.g.a.b.isEmpty()) {
                                    ptvVar.add(e100.a);
                                }
                                if (!(ptzVar2.i instanceof a300) || !otz.j(ptzVar2)) {
                                    ptvVar.add(m100.a);
                                }
                                wra entries = s000.getEntries();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj20 : entries) {
                                    if (otz.h(ptzVar2, (s000) obj20) == null) {
                                        arrayList.add(obj20);
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ptvVar.add(new k100((s000) it.next()));
                                }
                                u52 u52VarT0 = CollectionsKt.T0(tfgVar);
                                List list = tfgVar.b;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = u52VarT0.iterator();
                                while (true) {
                                    s3 s3Var = (s3) it2;
                                    if (!((Iterator) s3Var.d).hasNext()) {
                                        ptvVar.addAll(arrayList2);
                                        final ptv ptvVarA = luv.a(ptvVar);
                                        int size = list.size();
                                        wl wlVar = new wl(tfgVar, (byte) 12);
                                        final hb1 hb1Var2 = hb1Var;
                                        final xxu xxuVar2 = xxuVar;
                                        final Function1 function2 = function1;
                                        final coz cozVar2 = cozVar;
                                        final aoz aozVar2 = aozVar;
                                        final doz dozVar2 = dozVar;
                                        final o7l o7lVar2 = o7lVar;
                                        final boz bozVar2 = bozVar;
                                        final goz gozVar2 = gozVar;
                                        final boolean z3 = z;
                                        final xyz xyzVar2 = xyzVar;
                                        final ypq ypqVar2 = ypqVar;
                                        final hoz hozVar2 = hozVar;
                                        final z340 z340Var2 = z340Var;
                                        final boolean z4 = z2;
                                        final w5x w5xVar2 = w5xVar;
                                        final sqw sqwVar2 = sqwVar;
                                        m0i.g(m0iVar, size, wlVar, new gh5(true, 1448203685, new a4e() { // from class: gtz
                                            /* JADX WARN: Code duplicated, block: B:23:0x0088  */
                                            @Override // defpackage.a4e
                                            public final Object invoke(Object obj21, Object obj22, Object obj23, Object obj24) {
                                                boolean z5;
                                                jux juxVar;
                                                float f;
                                                float f2;
                                                boolean z6;
                                                jy9 jy9Var;
                                                o7l o7lVar3;
                                                float f3;
                                                boolean z7;
                                                boolean z8;
                                                ejs ejsVar = bb20.k;
                                                ptz ptzVar3 = ptzVar2;
                                                da00 da00Var = ptzVar3.s;
                                                dnj dnjVar = ptzVar3.q;
                                                q7x q7xVar = ptzVar3.d;
                                                o500 o500Var = ptzVar3.a;
                                                int iIntValue2 = ((Integer) obj22).intValue();
                                                rk5 rk5Var2 = (rk5) obj23;
                                                int iIntValue3 = ((Integer) obj24).intValue();
                                                jy9 jy9Var2 = jy9.t;
                                                ((exh) obj21).getClass();
                                                if ((iIntValue3 & 48) == 0) {
                                                    iIntValue3 |= ((wce) rk5Var2).f(iIntValue2) ? 32 : 16;
                                                }
                                                wce wceVar2 = (wce) rk5Var2;
                                                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                                    tfg tfgVar2 = tfgVar;
                                                    v100 v100Var = (v100) CollectionsKt.W(iIntValue2, tfgVar2);
                                                    if (v100Var == null) {
                                                        wceVar2.F0(490375295);
                                                        wceVar2.w(false);
                                                    } else {
                                                        wceVar2.F0(490375296);
                                                        x000 x000Var = x000.a;
                                                        boolean zEquals = v100Var.equals(x000Var);
                                                        Set set = ptvVarA;
                                                        if (zEquals) {
                                                            if (CollectionsKt.O(CollectionsKt.W(iIntValue2 + 1, tfgVar2), set)) {
                                                                z5 = true;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        if (set.contains(v100Var) || z5) {
                                                            wceVar2.F0(-724741162);
                                                            wceVar2.w(false);
                                                            Unit unit = Unit.a;
                                                        } else {
                                                            wceVar2.F0(-723755517);
                                                            boolean zEquals2 = v100Var.equals(y000.a);
                                                            l7l l7lVar = l7l.b;
                                                            Function1 function3 = function2;
                                                            pk5 pk5Var = qk5.a;
                                                            if (zEquals2) {
                                                                wceVar2.F0(-724402053);
                                                                Object objO1 = wceVar2.o0();
                                                                if (objO1 == pk5Var) {
                                                                    objO1 = isg.y(h.b, wceVar2);
                                                                    wceVar2.R0(objO1);
                                                                }
                                                                to6 to6Var = (to6) objO1;
                                                                hpf hpfVar = ptzVar3.b;
                                                                boolean z9 = o500Var.e;
                                                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                                                Object objO2 = wceVar2.o0();
                                                                if (objO2 == pk5Var) {
                                                                    objO2 = new u03(w5xVar2, (byte) 22);
                                                                    wceVar2.R0(objO2);
                                                                }
                                                                o7l o7lVarZ = ln1.Z(o7lVarE, (Function1) objO2);
                                                                j210 j210Var = nmz.a;
                                                                hb1 hb1Var3 = hb1Var2;
                                                                hb1Var3.getClass();
                                                                o7l o7lVarS = vbh.S(phw.g(o7lVarZ, ((Number) hb1Var3.e()).floatValue() - (o500Var.o != null ? a200.a : 0.0f)), mwr.n);
                                                                boolean zJ = wceVar2.j(to6Var);
                                                                xxu xxuVar3 = xxuVar2;
                                                                boolean zJ2 = zJ | wceVar2.j(xxuVar3) | wceVar2.h(function3);
                                                                Object objO3 = wceVar2.o0();
                                                                if (zJ2 || objO3 == pk5Var) {
                                                                    objO3 = new htz(to6Var, xxuVar3, function3, (byte) 0);
                                                                    wceVar2.R0(objO3);
                                                                }
                                                                y3e y3eVar = (y3e) objO3;
                                                                boolean zH4 = wceVar2.h(function3);
                                                                Object objO4 = wceVar2.o0();
                                                                if (zH4 || objO4 == pk5Var) {
                                                                    objO4 = new s5p(function3, (byte) 17);
                                                                    wceVar2.R0(objO4);
                                                                }
                                                                Function2 function4 = (Function2) objO4;
                                                                boolean zH5 = wceVar2.h(function3);
                                                                Object objO5 = wceVar2.o0();
                                                                if (zH5 || objO5 == pk5Var) {
                                                                    objO5 = new vlx(function3, (byte) 27);
                                                                    wceVar2.R0(objO5);
                                                                }
                                                                Function0 function0 = (Function0) objO5;
                                                                boolean zH6 = wceVar2.h(function3);
                                                                Object objO6 = wceVar2.o0();
                                                                if (zH6 || objO6 == pk5Var) {
                                                                    objO6 = new vlx(function3, (byte) 28);
                                                                    wceVar2.R0(objO6);
                                                                }
                                                                doj.k(hpfVar, y3eVar, o7lVarS, null, function4, function0, (Function0) objO6, null, z9, szr.K(-705691441, wceVar2, new fr(ptzVar3, function3, (byte) 23)), wceVar2, 805306368, SyslogConstants.LOG_LOCAL1);
                                                                wceVar2.w(false);
                                                                Unit unit2 = Unit.a;
                                                            } else if (v100Var.equals(z000.a)) {
                                                                wceVar2.F0(-854560471);
                                                                o7l o7lVarE2 = phw.e(phw.g(l7lVar, 96.0f), 1.0f);
                                                                mx8 mx8Var = zfx.a;
                                                                e78.d(wceVar2, yg8.n(o7lVarE2, py8.d.d(wceVar2), ejsVar));
                                                                wceVar2.w(false);
                                                                Unit unit3 = Unit.a;
                                                            } else {
                                                                boolean zEquals3 = v100Var.equals(x000Var);
                                                                kxz kxzVar = kxz.a;
                                                                if (zEquals3) {
                                                                    wceVar2.F0(-721196095);
                                                                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                                                                    mx8 mx8Var2 = zfx.a;
                                                                    o7l o7lVarN = yg8.n(o7lVarE3, py8.d.d(wceVar2), ejsVar);
                                                                    zfx.b.getClass();
                                                                    o7l o7lVarH0 = ut3.H0(o7lVarN, 0.0f, y29.G, 1);
                                                                    oxz oxzVar = o500Var.c;
                                                                    oxzVar.getClass();
                                                                    if ((oxzVar instanceof jxz) || Intrinsics.f(oxzVar, kxzVar)) {
                                                                        z8 = false;
                                                                        wceVar2.F0(-720746936);
                                                                        j62.i(o7lVarH0, hz8.d.d(wceVar2), 6.0f, wceVar2, 384, 8);
                                                                        wceVar2 = wceVar2;
                                                                        wceVar2.w(false);
                                                                    } else {
                                                                        wceVar2.F0(-720406122);
                                                                        j62.i(o7lVarH0, 0L, 0.0f, wceVar2, 0, 14);
                                                                        z8 = false;
                                                                        wceVar2.w(false);
                                                                        wceVar2 = wceVar2;
                                                                    }
                                                                    wceVar2.w(z8);
                                                                    Unit unit4 = Unit.a;
                                                                } else if (v100Var instanceof o100) {
                                                                    wceVar2.F0(-854516302);
                                                                    o7l o7lVarE4 = phw.e(phw.g(l7lVar, ((o100) v100Var).a), 1.0f);
                                                                    mx8 mx8Var3 = zfx.a;
                                                                    e78.d(wceVar2, yg8.n(o7lVarE4, py8.d.d(wceVar2), ejsVar));
                                                                    wceVar2.w(false);
                                                                    Unit unit5 = Unit.a;
                                                                } else if (v100Var instanceof i000) {
                                                                    wceVar2.F0(-854504235);
                                                                    cv cvVar = ptzVar3.k;
                                                                    i000 i000Var = (i000) v100Var;
                                                                    boolean z10 = i000Var.a;
                                                                    boolean zH7 = wceVar2.h(function3);
                                                                    Object objO7 = wceVar2.o0();
                                                                    if (zH7 || objO7 == pk5Var) {
                                                                        objO7 = new vlx(function3, (byte) 29);
                                                                        wceVar2.R0(objO7);
                                                                    }
                                                                    Function0 function5 = (Function0) objO7;
                                                                    boolean zH8 = wceVar2.h(function3);
                                                                    Object objO8 = wceVar2.o0();
                                                                    if (zH8 || objO8 == pk5Var) {
                                                                        objO8 = new chy(function3, (byte) 7);
                                                                        wceVar2.R0(objO8);
                                                                    }
                                                                    Function1 function6 = (Function1) objO8;
                                                                    boolean zH9 = wceVar2.h(function3);
                                                                    Object objO9 = wceVar2.o0();
                                                                    if (zH9 || objO9 == pk5Var) {
                                                                        objO9 = new chy(function3, (byte) 8);
                                                                        wceVar2.R0(objO9);
                                                                    }
                                                                    c0f.b(cvVar, z10 ? 1 : 0, function5, function6, (Function1) objO9, null, i000Var.b, o500Var.c instanceof nxz, wceVar2, 0);
                                                                    wceVar2.w(false);
                                                                    Unit unit6 = Unit.a;
                                                                } else {
                                                                    boolean zEquals4 = v100Var.equals(g100.a);
                                                                    doz dozVar3 = dozVar2;
                                                                    if (zEquals4) {
                                                                        wceVar2.F0(-854478769);
                                                                        xqo xqoVar = ptzVar3.c;
                                                                        boolean z11 = o500Var.l instanceof gel;
                                                                        hlz hlzVar = ptzVar3.r.b;
                                                                        p900 p900VarG = otz.g(ptzVar3, nyz.OverviewTag);
                                                                        oxz oxzVar2 = o500Var.c;
                                                                        oxzVar2.getClass();
                                                                        lwi.C(xqoVar, z11, hlzVar, p900VarG, cozVar2, aozVar2, !(oxzVar2 instanceof nxz), dozVar3, null, wceVar2, 12607488);
                                                                        wceVar2.w(false);
                                                                        Unit unit7 = Unit.a;
                                                                    } else {
                                                                        boolean zEquals5 = v100Var.equals(q100.a);
                                                                        o7l o7lVar4 = o7lVar2;
                                                                        s100 s100Var = s100.a;
                                                                        byte b2 = 2;
                                                                        p7x p7xVar = null;
                                                                        if (zEquals5) {
                                                                            wceVar2.F0(-717934430);
                                                                            hel helVar = o500Var.l;
                                                                            q7xVar.getClass();
                                                                            helVar.getClass();
                                                                            gel gelVar = helVar instanceof gel ? (gel) helVar : null;
                                                                            p7x p7xVar2 = q7xVar instanceof p7x ? (p7x) q7xVar : null;
                                                                            if (gelVar != null && p7xVar2 != null) {
                                                                                x89 x89Var = new x89(w89.SegmentCount, new bpy(R.string.multi_day_segment_count_label), new u89(dpy.f(String.valueOf(gelVar.b)), (apy) null, 6));
                                                                                tfg tfgVar3 = p7xVar2.b.a;
                                                                                vei veiVarB = a.b();
                                                                                veiVarB.addAll(tfgVar3);
                                                                                ListIterator listIterator = veiVarB.listIterator(0);
                                                                                int i = 0;
                                                                                while (true) {
                                                                                    uei ueiVar = (uei) listIterator;
                                                                                    if (!ueiVar.hasNext()) {
                                                                                        i = -1;
                                                                                        break;
                                                                                    }
                                                                                    if (((x89) ueiVar.next()).a == w89.TimeToComplete) {
                                                                                        break;
                                                                                    }
                                                                                    i++;
                                                                                }
                                                                                if (i >= 0) {
                                                                                    veiVarB.set(i, x89Var);
                                                                                } else if (veiVarB.d() < 3) {
                                                                                    veiVarB.add(x89Var);
                                                                                } else {
                                                                                    veiVarB.add(2, x89Var);
                                                                                }
                                                                                i99 i99Var = new i99(isg.c0(a.a(veiVarB)));
                                                                                String str = p7xVar2.a;
                                                                                str.getClass();
                                                                                p7xVar = new p7x(str, i99Var);
                                                                            }
                                                                            if (p7xVar != null) {
                                                                                q7xVar = p7xVar;
                                                                            }
                                                                            if (tfgVar2.b.contains(s100Var)) {
                                                                                wceVar2.F0(-717469213);
                                                                                z7 = false;
                                                                                fti.D(r2j.Y(q7xVar), o7lVar4, wceVar2, 0, 0);
                                                                                wceVar2.w(false);
                                                                            } else {
                                                                                z7 = false;
                                                                                wceVar2.F0(-717180014);
                                                                                szi.q(q7xVar, o7lVar4, wceVar2, 0);
                                                                                wceVar2.w(false);
                                                                            }
                                                                            wceVar2.w(z7);
                                                                            Unit unit8 = Unit.a;
                                                                        } else if (v100Var.equals(s100Var)) {
                                                                            wceVar2.F0(-854406917);
                                                                            clz clzVarX = r2j.X(q7xVar);
                                                                            float f4 = a200.a;
                                                                            egj.N(clzVarX, ut3.J0(o7lVar4, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar2, 0);
                                                                            wceVar2.w(false);
                                                                            Unit unit9 = Unit.a;
                                                                        } else {
                                                                            a100 a100Var = a100.a;
                                                                            if (v100Var.equals(a100Var)) {
                                                                                wceVar2.F0(-716418220);
                                                                                boolean z12 = Intrinsics.f(CollectionsKt.W(iIntValue2 + 1, tfgVar2), u100.a) && dnjVar.b && !dnjVar.c;
                                                                                float f5 = a200.a;
                                                                                if (z12) {
                                                                                    f3 = 0.0f;
                                                                                } else {
                                                                                    zfx.b.getClass();
                                                                                    f3 = y29.I;
                                                                                }
                                                                                uuz.a(da00Var, bozVar2, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f3, 7), wceVar2, 48);
                                                                                wceVar2.w(false);
                                                                                Unit unit10 = Unit.a;
                                                                            } else {
                                                                                boolean z13 = v100Var instanceof u100;
                                                                                u000 u000Var = u000.a;
                                                                                if (z13) {
                                                                                    wceVar2.F0(-715256340);
                                                                                    if (!dnjVar.b || dnjVar.c) {
                                                                                        dnjVar = null;
                                                                                    }
                                                                                    if (dnjVar == null) {
                                                                                        wceVar2.F0(-715256341);
                                                                                        wceVar2.w(false);
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        wceVar2.F0(-715256340);
                                                                                        boolean z14 = Intrinsics.f(CollectionsKt.W(iIntValue2 + (-1), tfgVar2), a100Var) && !da00Var.b.isEmpty();
                                                                                        boolean zF = Intrinsics.f(CollectionsKt.W(iIntValue2 + 1, tfgVar2), u000Var);
                                                                                        mx8 mx8Var4 = zfx.a;
                                                                                        o7l o7lVarN2 = yg8.n(l7lVar, py8.d.d(wceVar2), ejsVar);
                                                                                        float f6 = a200.a;
                                                                                        o7l o7lVarH1 = ut3.H0(o7lVarN2, 24.0f, 0.0f, 2);
                                                                                        if (z14) {
                                                                                            f = 0.0f;
                                                                                        } else {
                                                                                            zfx.b.getClass();
                                                                                            f = y29.D;
                                                                                        }
                                                                                        if (zF) {
                                                                                            f2 = 0.0f;
                                                                                        } else {
                                                                                            zfx.b.getClass();
                                                                                            f2 = y29.D + 24.0f;
                                                                                        }
                                                                                        o7l o7lVarJ0 = ut3.J0(o7lVarH1, 0.0f, f, 0.0f, f2, 5);
                                                                                        z6 = false;
                                                                                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                                                                        int iHashCode = Long.hashCode(wceVar2.N());
                                                                                        q2q q2qVarP = wceVar2.p();
                                                                                        o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
                                                                                        jk5.j0.getClass();
                                                                                        vuh vuhVar = ik5.b;
                                                                                        wceVar2.J0();
                                                                                        if (wceVar2.S) {
                                                                                            wceVar2.o(vuhVar);
                                                                                        } else {
                                                                                            wceVar2.U0();
                                                                                        }
                                                                                        h7z.f(wceVar2, x05VarA, ik5.g);
                                                                                        h7z.f(wceVar2, q2qVarP, ik5.f);
                                                                                        h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                                                                                        h7z.e(wceVar2, ik5.k);
                                                                                        h7z.f(wceVar2, o7lVarF, ik5.d);
                                                                                        if (z14) {
                                                                                            jy9Var = jy9Var2;
                                                                                            o7lVar3 = null;
                                                                                            wceVar2.F0(1347455836);
                                                                                        } else {
                                                                                            wceVar2.F0(874749938);
                                                                                            jy9 jy9Var3 = jy9Var2;
                                                                                            o7lVar3 = null;
                                                                                            jy9Var3.C(null, null, 0.0f, wceVar2, 3072, 7);
                                                                                            jy9Var = jy9Var3;
                                                                                        }
                                                                                        wceVar2.w(z6);
                                                                                        f6j.q(z6, wceVar2, o7lVar3, function3);
                                                                                        jy9Var.C(null, null, 0.0f, wceVar2, 3072, 7);
                                                                                        wceVar2.w(true);
                                                                                        Unit unit11 = Unit.a;
                                                                                        wceVar2.w(z6);
                                                                                    }
                                                                                    wceVar2.w(z6);
                                                                                } else {
                                                                                    if (v100Var.equals(h100.a)) {
                                                                                        wceVar2.F0(-854295678);
                                                                                        p900 p900VarG2 = otz.g(ptzVar3, nyz.Row);
                                                                                        dnj dnjVar2 = ptzVar3.q;
                                                                                        float f7 = a200.a;
                                                                                        mx8 mx8Var5 = zfx.a;
                                                                                        swi.n(p900VarG2, dnjVar2, dozVar3, yg8.n(l7lVar, py8.d.d(wceVar2), ejsVar), wceVar2, 384);
                                                                                        wceVar2.w(false);
                                                                                        Unit unit12 = Unit.a;
                                                                                    } else if (v100Var instanceof r000) {
                                                                                        wceVar2.F0(-854276057);
                                                                                        r000 r000Var = (r000) v100Var;
                                                                                        mx8 mx8Var6 = zfx.a;
                                                                                        o7l o7lVarN3 = yg8.n(l7lVar, py8.d.d(wceVar2), ejsVar);
                                                                                        float f8 = a200.a;
                                                                                        otz.a(r000Var, function3, ut3.J0(ut3.H0(o7lVarN3, 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, r000Var.d, 7), wceVar2, 0);
                                                                                        wceVar2.w(false);
                                                                                        Unit unit13 = Unit.a;
                                                                                    } else if (v100Var instanceof r100) {
                                                                                        wceVar2.F0(-854259021);
                                                                                        sux suxVar = ptzVar3.o;
                                                                                        oxz oxzVar3 = o500Var.c;
                                                                                        oxzVar3.getClass();
                                                                                        if (oxzVar3 instanceof jxz) {
                                                                                            juxVar = jux.Condensed;
                                                                                        } else {
                                                                                            if (!Intrinsics.f(oxzVar3, gxz.a) && !(oxzVar3 instanceof nxz)) {
                                                                                                k530.a();
                                                                                                return null;
                                                                                            }
                                                                                            juxVar = jux.Full;
                                                                                        }
                                                                                        jux juxVar2 = juxVar;
                                                                                        boolean zH10 = wceVar2.h(function3);
                                                                                        Object objO10 = wceVar2.o0();
                                                                                        if (zH10 || objO10 == pk5Var) {
                                                                                            objO10 = new itz(function3, (byte) 0);
                                                                                            wceVar2.R0(objO10);
                                                                                        }
                                                                                        float f9 = a200.a;
                                                                                        d3j.t(suxVar, juxVar2, (Function0) objO10, ut3.H0(l7lVar, 24.0f, 0.0f, 2), wceVar2, 0);
                                                                                        wceVar2.w(false);
                                                                                        Unit unit14 = Unit.a;
                                                                                    } else {
                                                                                        boolean z15 = v100Var instanceof p100;
                                                                                        boolean z16 = z3;
                                                                                        if (z15) {
                                                                                            wceVar2.F0(-854231878);
                                                                                            l200 l200Var = ptzVar3.l;
                                                                                            jrq jrqVar2 = ptzVar3.n;
                                                                                            float f10 = a200.a;
                                                                                            oxz oxzVar4 = o500Var.c;
                                                                                            zfx.b.getClass();
                                                                                            t2j.L(l200Var, jrqVar2, gozVar2, oxzVar4, z16, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.E, 7), wceVar2, 0);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit15 = Unit.a;
                                                                                        } else if (v100Var.equals(l100.a)) {
                                                                                            wceVar2.F0(-854208224);
                                                                                            syi.s(ptzVar3.t, o500Var.g, xyzVar2, o500Var.c, o7lVar4, wceVar2, 384, 0);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit16 = Unit.a;
                                                                                        } else if (v100Var.equals(m100.a)) {
                                                                                            wceVar2.F0(-854188501);
                                                                                            cqt cqtVar = ptzVar3.j;
                                                                                            mx8 mx8Var7 = zfx.a;
                                                                                            o7l o7lVarN4 = yg8.n(l7lVar, py8.d.d(wceVar2), ejsVar);
                                                                                            float f11 = a200.a;
                                                                                            o7l o7lVarH2 = ut3.H0(o7lVarN4, 24.0f, 0.0f, 2);
                                                                                            zfx.b.getClass();
                                                                                            rzi.s(cqtVar, function3, ut3.J0(o7lVarH2, 0.0f, 0.0f, 0.0f, y29.D, 7), wceVar2, 0);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit17 = Unit.a;
                                                                                        } else if (v100Var.equals(j100.a)) {
                                                                                            wceVar2.F0(-854169949);
                                                                                            jrq jrqVar3 = ptzVar3.n;
                                                                                            float f12 = a200.a;
                                                                                            otz.c(jrqVar3, ypqVar2, o500Var.c, wceVar2, 48);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit18 = Unit.a;
                                                                                        } else if (v100Var.equals(u000Var)) {
                                                                                            wceVar2.F0(-708801613);
                                                                                            hel helVar2 = o500Var.l;
                                                                                            ydl ydlVar = helVar2 instanceof ydl ? (ydl) helVar2 : null;
                                                                                            if (ydlVar == null) {
                                                                                                wceVar2.F0(-708801614);
                                                                                                wceVar2.w(false);
                                                                                            } else {
                                                                                                wceVar2.F0(-708801613);
                                                                                                boolean zH11 = wceVar2.h(function3);
                                                                                                Object objO11 = wceVar2.o0();
                                                                                                if (zH11 || objO11 == pk5Var) {
                                                                                                    objO11 = new chy(function3, b2);
                                                                                                    wceVar2.R0(objO11);
                                                                                                }
                                                                                                d8j.c(ydlVar, (Function1) objO11, o7lVar4, wceVar2, 0);
                                                                                                Unit unit19 = Unit.a;
                                                                                                wceVar2.w(false);
                                                                                            }
                                                                                            wceVar2.w(false);
                                                                                        } else if (v100Var.equals(j000.a)) {
                                                                                            wceVar2.F0(-854119958);
                                                                                            boolean zH12 = wceVar2.h(function3);
                                                                                            Object objO12 = wceVar2.o0();
                                                                                            if (zH12 || objO12 == pk5Var) {
                                                                                                objO12 = new vlx(function3, (byte) 22);
                                                                                                wceVar2.R0(objO12);
                                                                                            }
                                                                                            shj.G(0, 0, wceVar2, o7lVar4, (Function0) objO12);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit20 = Unit.a;
                                                                                        } else if (v100Var.equals(w000.a)) {
                                                                                            wceVar2.F0(-854110198);
                                                                                            boolean zH13 = wceVar2.h(function3);
                                                                                            Object objO13 = wceVar2.o0();
                                                                                            if (zH13 || objO13 == pk5Var) {
                                                                                                objO13 = new vlx(function3, (byte) 23);
                                                                                                wceVar2.R0(objO13);
                                                                                            }
                                                                                            mri.r(0, 0, wceVar2, o7lVar4, (Function0) objO13);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit21 = Unit.a;
                                                                                        } else if (v100Var instanceof t000) {
                                                                                            wceVar2.F0(-854100405);
                                                                                            joz.d(((t000) v100Var).a.getTitle(), o500Var.c, o7lVar4, wceVar2, 0);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit22 = Unit.a;
                                                                                        } else if (v100Var.equals(k000.a)) {
                                                                                            wceVar2.F0(-854088924);
                                                                                            wmz.a.b(o7lVar4, wceVar2, 48);
                                                                                            wceVar2.w(false);
                                                                                            Unit unit23 = Unit.a;
                                                                                        } else if (v100Var instanceof k100) {
                                                                                            wceVar2.F0(-706647330);
                                                                                            n2r n2rVarH = otz.h(ptzVar3, ((k100) v100Var).a);
                                                                                            if (n2rVarH == null) {
                                                                                                wceVar2.F0(-706647331);
                                                                                                wceVar2.w(false);
                                                                                            } else {
                                                                                                wceVar2.F0(-706647330);
                                                                                                boolean zH14 = wceVar2.h(function3);
                                                                                                Object objO14 = wceVar2.o0();
                                                                                                if (zH14 || objO14 == pk5Var) {
                                                                                                    objO14 = new chy(function3, (byte) 3);
                                                                                                    wceVar2.R0(objO14);
                                                                                                }
                                                                                                j2r.a(n2rVarH, (Function1) objO14, o7lVar4, wceVar2, 0);
                                                                                                Unit unit24 = Unit.a;
                                                                                                wceVar2.w(false);
                                                                                            }
                                                                                            wceVar2.w(false);
                                                                                        } else if (v100Var.equals(b100.a)) {
                                                                                            wceVar2.F0(-706009195);
                                                                                            evg evgVar = evg.v;
                                                                                            o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                                                                                            zfx.b.getClass();
                                                                                            o7l o7lVarJ1 = ut3.J0(o7lVarE5, 0.0f, 0.0f, 0.0f, y29.G, 7);
                                                                                            float f13 = a200.a;
                                                                                            evgVar.g(140.0f, 3456, wceVar2, o7lVarJ1);
                                                                                            wceVar2.C();
                                                                                            Unit unit25 = Unit.a;
                                                                                        } else if (Intrinsics.f(v100Var, f100.a)) {
                                                                                            wceVar2.F0(-705300907);
                                                                                            hel helVar3 = o500Var.l;
                                                                                            gel gelVar2 = helVar3 instanceof gel ? (gel) helVar3 : null;
                                                                                            if (gelVar2 == null) {
                                                                                                wceVar2.F0(-705300908);
                                                                                                wceVar2.C();
                                                                                            } else {
                                                                                                wceVar2.F0(-705300907);
                                                                                                boolean zH15 = wceVar2.h(function3);
                                                                                                Object objO15 = wceVar2.o0();
                                                                                                if (zH15 || objO15 == pk5Var) {
                                                                                                    objO15 = new chy(function3, (byte) 4);
                                                                                                    wceVar2.R0(objO15);
                                                                                                }
                                                                                                Function1 function7 = (Function1) objO15;
                                                                                                boolean zH16 = wceVar2.h(function3);
                                                                                                Object objO16 = wceVar2.o0();
                                                                                                if (zH16 || objO16 == pk5Var) {
                                                                                                    objO16 = new chy(function3, (byte) 5);
                                                                                                    wceVar2.R0(objO16);
                                                                                                }
                                                                                                Function1 function8 = (Function1) objO16;
                                                                                                boolean zH17 = wceVar2.h(function3);
                                                                                                Object objO17 = wceVar2.o0();
                                                                                                if (zH17 || objO17 == pk5Var) {
                                                                                                    objO17 = new s5p(function3, (byte) 16);
                                                                                                    wceVar2.R0(objO17);
                                                                                                }
                                                                                                Function2 function9 = (Function2) objO17;
                                                                                                boolean zH18 = wceVar2.h(function3);
                                                                                                Object objO18 = wceVar2.o0();
                                                                                                if (zH18 || objO18 == pk5Var) {
                                                                                                    objO18 = new vlx(function3, (byte) 24);
                                                                                                    wceVar2.R0(objO18);
                                                                                                }
                                                                                                wdl.a(gelVar2, function7, function8, function9, (Function0) objO18, null, wceVar2, 0);
                                                                                                Unit unit26 = Unit.a;
                                                                                                wceVar2.C();
                                                                                            }
                                                                                            wceVar2.C();
                                                                                        } else if (Intrinsics.f(v100Var, c100.a)) {
                                                                                            wceVar2.F0(-853971219);
                                                                                            um umVar = ptzVar3.e;
                                                                                            float f14 = a200.a;
                                                                                            cd2.a(umVar, ut3.J0(o7lVar4, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit27 = Unit.a;
                                                                                        } else if (Intrinsics.f(v100Var, d100.a)) {
                                                                                            wceVar2.F0(-853961598);
                                                                                            mcj.e(ptzVar3.f, function3, o7lVar4, wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit28 = Unit.a;
                                                                                        } else if (Intrinsics.f(v100Var, e100.a)) {
                                                                                            wceVar2.F0(-702678059);
                                                                                            s2j.G(ptzVar3.g, function3, szr.L(wceVar2), null, wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit29 = Unit.a;
                                                                                        } else if (v100Var instanceof v000) {
                                                                                            wceVar2.F0(-702240990);
                                                                                            oxz oxzVar5 = o500Var.c;
                                                                                            dp5 dp5Var = ptzVar3.h;
                                                                                            boolean zH19 = wceVar2.h(function3);
                                                                                            Object objO19 = wceVar2.o0();
                                                                                            if (zH19 || objO19 == pk5Var) {
                                                                                                objO19 = new chy(function3, (byte) 6);
                                                                                                wceVar2.R0(objO19);
                                                                                            }
                                                                                            Function1 function10 = (Function1) objO19;
                                                                                            float f15 = a200.a;
                                                                                            oxzVar5.getClass();
                                                                                            boolean z17 = oxzVar5 instanceof jxz;
                                                                                            boolean z18 = !(z17 || Intrinsics.f(oxzVar5, kxzVar));
                                                                                            boolean z19 = !z17;
                                                                                            boolean z20 = !Intrinsics.f(oxzVar5, kxzVar);
                                                                                            boolean zF2 = Intrinsics.f(oxzVar5, kxzVar);
                                                                                            boolean zH20 = wceVar2.h(function3);
                                                                                            Object objO20 = wceVar2.o0();
                                                                                            if (zH20 || objO20 == pk5Var) {
                                                                                                objO20 = new vlx(function3, (byte) 25);
                                                                                                wceVar2.R0(objO20);
                                                                                            }
                                                                                            khg.e(dp5Var, function10, null, z18, z19, z20, zF2, (Function0) objO20, wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit30 = Unit.a;
                                                                                        } else if (Intrinsics.f(v100Var, t100.a)) {
                                                                                            wceVar2.F0(-853882957);
                                                                                            otz.f(ptzVar3.p, hozVar2, o500Var.c, wceVar2, 48);
                                                                                            wceVar2.C();
                                                                                            Unit unit31 = Unit.a;
                                                                                        } else if (v100Var instanceof i100) {
                                                                                            wceVar2.F0(-853869831);
                                                                                            i100 i100Var = (i100) v100Var;
                                                                                            long j = i100Var.a;
                                                                                            boolean zH21 = wceVar2.h(function3) | wceVar2.h(v100Var);
                                                                                            Object objO21 = wceVar2.o0();
                                                                                            if (zH21 || objO21 == pk5Var) {
                                                                                                objO21 = new hny((Object) function3, (Object) v100Var, (byte) 11);
                                                                                                wceVar2.R0(objO21);
                                                                                            }
                                                                                            Function0 function11 = (Function0) objO21;
                                                                                            boolean zH22 = wceVar2.h(function3);
                                                                                            Object objO22 = wceVar2.o0();
                                                                                            if (zH22 || objO22 == pk5Var) {
                                                                                                objO22 = new vlx(function3, (byte) 26);
                                                                                                wceVar2.R0(objO22);
                                                                                            }
                                                                                            wgj.n(j, function11, (Function0) objO22, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, i100Var.b, 7), wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit32 = Unit.a;
                                                                                        } else {
                                                                                            if (!Intrinsics.f(v100Var, n100.a)) {
                                                                                                wceVar2.F0(-854630945);
                                                                                                wceVar2.C();
                                                                                                k530.a();
                                                                                                return null;
                                                                                            }
                                                                                            wceVar2.F0(-699483385);
                                                                                            b300 b300Var = ptzVar3.i;
                                                                                            cqt cqtVar2 = ptzVar3.j;
                                                                                            boolean zJ3 = otz.j(ptzVar3);
                                                                                            boolean z21 = szi.X(o500Var.c).c;
                                                                                            ktt kttVar = ptzVar3.m;
                                                                                            boolean zH23 = wceVar2.h(v100Var);
                                                                                            Object objO23 = wceVar2.o0();
                                                                                            if (zH23 || objO23 == pk5Var) {
                                                                                                objO23 = new mdw(sqwVar2, v100Var, (byte) 25);
                                                                                                wceVar2.R0(objO23);
                                                                                            }
                                                                                            x2j.z(b300Var, cqtVar2, zJ3, kttVar, z16, z340Var2, function3, eo1.F(l7lVar, (Function1) objO23), z4, z21, wceVar2, 0);
                                                                                            wceVar2.C();
                                                                                            Unit unit33 = Unit.a;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            wceVar2.C();
                                                        }
                                                        Unit unit34 = Unit.a;
                                                        wceVar2.C();
                                                    }
                                                } else {
                                                    wceVar2.w0();
                                                }
                                                return Unit.a;
                                            }
                                        }), 4);
                                        return Unit.a;
                                    }
                                    IndexedValue indexedValue = (IndexedValue) s3Var.next();
                                    int i = indexedValue.a;
                                    v100 v100Var = (v100) indexedValue.b;
                                    t000 t000Var = null;
                                    if (v100Var instanceof t000) {
                                        List listSubList = list.subList(i + 1, list.size());
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj21 : listSubList) {
                                            v100 v100Var2 = (v100) obj21;
                                            if ((v100Var2 instanceof t000) || (v100Var2 instanceof i000)) {
                                                break;
                                            }
                                            arrayList3.add(obj21);
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj22 : arrayList3) {
                                            if (!Intrinsics.f((v100) obj22, x000.a)) {
                                                arrayList4.add(obj22);
                                            }
                                        }
                                        if (arrayList4.isEmpty()) {
                                            t000Var = (t000) v100Var;
                                            break;
                                        }
                                        Iterator it3 = arrayList4.iterator();
                                        do {
                                            if (!it3.hasNext()) {
                                                t000Var = (t000) v100Var;
                                                break;
                                            }
                                        } while (ptvVar.b.containsKey((v100) it3.next()));
                                    }
                                    if (t000Var != null) {
                                        arrayList2.add(t000Var);
                                    }
                                }
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    p45.d(o7lVarD, e1iVar, csoVar, null, null, null, false, null, (Function1) objO0, wceVar, 6, 504);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ m2k(h4k h4kVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function0 function0, boolean z, boolean z2, i1r i1rVar, Function0 function6, Function0 function7, o7l o7lVar, u1o u1oVar, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function1 function13, int i) {
        this.g = h4kVar;
        this.c = function1;
        this.h = function2;
        this.i = function3;
        this.j = function4;
        this.k = function5;
        this.m = function0;
        this.e = z;
        this.f = z2;
        this.u = i1rVar;
        this.n = function6;
        this.o = function7;
        this.d = o7lVar;
        this.v = u1oVar;
        this.p = function8;
        this.q = function9;
        this.r = function10;
        this.s = function11;
        this.t = function12;
        this.l = function13;
    }
}
