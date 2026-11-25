package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d5p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d5p(zjo zjoVar, lgl lglVar, String str, Function1 function1) {
        this.b = HttpConstants.CR;
        this.d = zjoVar;
        this.e = lglVar;
        this.c = str;
        this.f = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        cpy cpyVar;
        Object value;
        Integer numValueOf;
        int i;
        wce wceVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        final byte b2 = 1;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                qy qyVar = (qy) obj6;
                String str = (String) obj4;
                yy4 yy4Var = (yy4) obj3;
                Function0 function0 = (Function0) obj5;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zvz.f(str, yy4Var, function0, null, (!(qyVar instanceof py) || (cpyVar = ((py) qyVar).c) == null) ? null : cpyVar, wceVar2, 64, 8);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 1:
                String str2 = (String) obj4;
                o7l o7lVar = (o7l) obj6;
                uhl uhlVar = (uhl) obj3;
                Context context = (Context) obj5;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gjk gjkVar = gjk.g;
                    woy woyVar = new woy(str2);
                    bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    tiy tiyVar = tiy.Size200;
                    viy viyVar = viy.Size200;
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    o7l o7lVarE = phw.e(yg8.n(o7lVar, py8.d.d(wceVar3), bb20.k), 1.0f);
                    boolean zH = wceVar3.h(uhlVar);
                    Object objO0 = wceVar3.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new dmf(uhlVar, (byte) 28);
                        wceVar3.R0(objO0);
                    }
                    Function0 function1 = (Function0) objO0;
                    boolean zJ = wceVar3.j(context);
                    Object objO1 = wceVar3.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new k2k(context, (byte) 2);
                        wceVar3.R0(objO1);
                    }
                    gjkVar.T0(woyVar, bpyVar, zBooleanValue, function1, tiyVar, viyVar, o7lVarE, l29Var, null, null, 3, (Function2) objO1, wceVar3, 221184, 768);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                a3j.j((y7p) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ((elv) obj6).G((Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                baj.n((n1g) obj6, (String) obj4, (sxn) obj3, (f5p) obj5, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                baj.t((e1i) obj6, (tfg) obj4, (Function1) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                afp.c((b9p) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                chj.j((Function0) obj5, (Function1) obj6, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                thj.c((ypp) obj6, (String) obj4, (f5p) obj3, (Function0) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                nip nipVar = (nip) obj6;
                ozq ozqVar = nipVar.d;
                ukl uklVar = (ukl) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                uklVar.getClass();
                vie vieVar = uklVar.b;
                double d = vieVar.b;
                ((uhl) obj4).setValue(String.valueOf(d));
                double d2 = vieVar.c;
                ((uhl) obj3).setValue(String.valueOf(d2));
                ((uhl) obj5).setValue(num);
                e6x e6xVar = nipVar.e;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, kip.a((kip) value, Double.valueOf(d), Double.valueOf(d2), null, null, 12)));
                ozqVar.f(iip.ParkPassportLatitude, String.valueOf(d), kzq.Apply);
                ozqVar.f(iip.ParkPassportLongitude, String.valueOf(d2), kzq.Apply);
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((jip) obj6).f((tfg) obj4, (Function2) obj3, (Integer) obj5, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                mri.g((jkp) obj6, (Function1) obj4, (Function0) obj5, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                q2j.l((cpy) obj6, (y2e) obj4, (o7l) obj3, (gh5) obj5, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 13:
                zjo zjoVar = (zjo) obj6;
                lgl lglVar = (lgl) obj3;
                String str3 = (String) obj4;
                Function1 function2 = (Function1) obj5;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                List listJ = fhxVar.j(ghx.Measure, new gh5(true, -1432076510, new w5l(zjoVar, (byte) 26)));
                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((znk) it.next()).S(b96Var.a));
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                int i2 = 0;
                for (Object obj7 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList2.add(new snh(((yjo) zjoVar.c.b.get(i2)).b, (jdq) obj7));
                    i2 = i3;
                }
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((snh) it2.next()).b.b);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((snh) it2.next()).b.b);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                jdq jdqVarS = ((znk) fhxVar.j(ghx.Placement, new gh5(true, 109072835, new qqi((Object) zjoVar, fhxVar.p0(numValueOf != null ? numValueOf.intValue() : 0), (Object) lglVar, (Object) str3, (b4e) function2, (byte) 1))).get(0)).S(b96Var.a);
                return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 20));
            case 14:
                h0q h0qVar = (h0q) obj6;
                Function1 function3 = (Function1) obj4;
                Function2 function4 = (Function2) obj3;
                gyp gypVar = (gyp) obj5;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(j42Var, ia3Var, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf3 = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf3, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    float f = y29.C;
                    idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.l, wceVar4, 48);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarE2);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    uvh uvhVarC = sh5.c(wceVar4, o7lVarF2, wa1Var4, 1.0f, true);
                    x05 x05VarA2 = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar4, 0);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, uvhVarC);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, wa1Var);
                    h7z.f(wceVar4, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF3, wa1Var4);
                    LocalDate localDate = h0qVar.a;
                    DateTimeFormatter dateTimeFormatter = gypVar.b;
                    DateTimeFormatter dateTimeFormatter2 = gypVar.d;
                    String str4 = localDate.format(dateTimeFormatter);
                    str4.getClass();
                    qej.l(0, wceVar4, null, str4);
                    ZonedDateTime zonedDateTime = h0qVar.b;
                    ZonedDateTime zonedDateTime2 = h0qVar.c;
                    if (zonedDateTime == null || zonedDateTime2 == null) {
                        i = 0;
                        wceVar4.F0(-70289476);
                        wceVar4.w(false);
                    } else {
                        bpy bpyVarH = yjx.h(-70848778, R.string.permit_information_lottery_window, wceVar4);
                        String str5 = zonedDateTime.format(gypVar.c);
                        apy apyVarG = yjx.g(str5, str5);
                        String str6 = zonedDateTime.format(dateTimeFormatter2);
                        apy apyVarG2 = yjx.g(str6, str6);
                        String str7 = zonedDateTime2.format(dateTimeFormatter2);
                        i = 0;
                        qej.n(0, wceVar4, null, bpyVarH, dpy.e(R.string.permit_reminder_lottery_window_times, apyVarG, apyVarG2, yjx.g(str7, str7)));
                        wceVar4.w(false);
                    }
                    qej.n(i, wceVar4, null, new bpy(R.string.permit_reminder_label), new bpy(R.string.permit_reminder_push_one_hour));
                    wceVar4.w(true);
                    if (h0qVar.d != null) {
                        wceVar4.F0(670215179);
                        y8x y8xVar = y8x.a;
                        bpy bpyVar2 = new bpy(R.string.permit_reminder_set_badge);
                        j8x j8xVar = j8x.Strong;
                        m8x m8xVar = m8x.Sm;
                        mx8 mx8Var2 = mx8.a;
                        y8xVar.a(bpyVar2, v8x.a, null, j8xVar, m8xVar, bx8.t, false, wceVar4, 27696, 196);
                        wceVar = wceVar4;
                        wceVar.w(false);
                    } else {
                        wceVar = wceVar4;
                        wceVar.F0(670640902);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    if (h0qVar.f) {
                        wceVar.F0(-1606181344);
                        vlf.u.I(new bpy(R.string.permit_reminder_failed), null, null, d29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1605950270);
                        wceVar.w(false);
                    }
                    qej.k(h0qVar, function3, function4, null, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                qej.k((h0q) obj6, (Function1) obj4, (Function2) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                c1q c1qVar = (c1q) obj6;
                Function0 function5 = (Function0) obj5;
                Function0 function6 = (Function0) obj4;
                Function1 function7 = (Function1) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ayp aypVar = ((b1q) c1qVar).b;
                    if (aypVar == null) {
                        wceVar5.F0(1827654447);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(1827654448);
                        pgj.f(aypVar, function7, null, wceVar5, 0);
                        wceVar5.w(false);
                    }
                    pgj.g(0, wceVar5, null, function5);
                    pgj.e(0, wceVar5, null, function6);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                h1q.f((LocalDate) obj6, (Function0) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                uhj.k((p3q) obj6, (Function1) obj4, (Function0) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                saq.a((String) obj4, (y5q) obj6, (o7l) obj3, (gh5) obj5, (rk5) obj, p45.i0(3073));
                return Unit.a;
            case 20:
                final jaq jaqVar = (jaq) obj6;
                fbq fbqVar = (fbq) obj4;
                final Function1 function8 = (Function1) obj3;
                final Function1 function9 = (Function1) obj5;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    sxo sxoVar = jaqVar.e;
                    vok vokVar = fbqVar.c;
                    boolean z2 = jaqVar.f;
                    boolean zH2 = wceVar6.h(function8) | wceVar6.h(jaqVar);
                    Object objO2 = wceVar6.o0();
                    if (zH2 || objO2 == pk5Var) {
                        final byte b3 = z ? (byte) 1 : (byte) 0;
                        objO2 = new Function0() { // from class: bbq
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                jaq jaqVar2 = jaqVar;
                                Function1 function10 = function8;
                                switch (b4) {
                                    case 0:
                                        function10.invoke(jaqVar2);
                                        break;
                                    default:
                                        function10.invoke(Long.valueOf(jaqVar2.e.a));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar6.R0(objO2);
                    }
                    Function0 function10 = (Function0) objO2;
                    boolean zH3 = wceVar6.h(function9) | wceVar6.h(jaqVar);
                    Object objO3 = wceVar6.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new Function0() { // from class: bbq
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b2;
                                jaq jaqVar2 = jaqVar;
                                Function1 function11 = function9;
                                switch (b4) {
                                    case 0:
                                        function11.invoke(jaqVar2);
                                        break;
                                    default:
                                        function11.invoke(Long.valueOf(jaqVar2.e.a));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar6.R0(objO3);
                    }
                    u2j.j(sxoVar, vokVar, z2, function10, (Function0) objO3, null, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                z7j.i((String) obj4, (String) obj6, (String) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                lwi.p((jrq) obj6, (ypq) obj4, (oxz) obj3, (o7l) obj5, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                waj.s((sxq) obj6, (Function1) obj4, (Function0) obj5, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                waj.k((efo) obj6, (List) obj4, (Function1) obj3, (Function1) obj5, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                bpy bpyVar3 = (bpy) obj6;
                fx8 fx8Var = fx8.F;
                e9g e9gVar = (e9g) obj4;
                Function0 function11 = (Function0) obj5;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zH4 = wceVar7.h(function11);
                    Object objO4 = wceVar7.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new kw1(function11, uhlVar2, (byte) 12);
                        wceVar7.R0(objO4);
                    }
                    bti.g(bpyVar3, null, fx8Var, e9gVar, null, (Function0) objO4, wceVar7, 0, 18);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                efo efoVar = (efo) obj6;
                wxq wxqVar = (wxq) obj4;
                Function1 function12 = (Function1) obj3;
                Function1 function13 = (Function1) obj5;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    List list = wxqVar.b;
                    boolean zH5 = wceVar8.h(function12) | wceVar8.h(function13);
                    Object objO5 = wceVar8.o0();
                    if (zH5 || objO5 == pk5Var) {
                        objO5 = new i4g(function12, function13, (byte) 4);
                        wceVar8.R0(objO5);
                    }
                    waj.k(efoVar, list, (Function1) objO5, function12, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ghj.m((i1r) obj6, (bpy) obj4, (Function0) obj5, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                j2r.c((bpy) obj6, (Function0) obj5, (o7l) obj4, (gh5) obj3, (rk5) obj, p45.i0(3073));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                szi.j((ncr) obj6, (Function0) obj5, (o7l) obj4, (qw2) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ d5p(c1q c1qVar, Function0 function0, Function0 function1, Function1 function2) {
        this.b = (byte) 16;
        this.d = c1qVar;
        this.f = function0;
        this.c = function1;
        this.e = function2;
    }

    public /* synthetic */ d5p(bpy bpyVar, e9g e9gVar, Function0 function0, uhl uhlVar) {
        this.b = (byte) 25;
        this.d = bpyVar;
        this.c = e9gVar;
        this.f = function0;
        this.e = uhlVar;
    }

    public /* synthetic */ d5p(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ d5p(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ d5p(Object obj, Object obj2, Function0 function0, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.f = function0;
        this.e = obj3;
    }

    public /* synthetic */ d5p(Object obj, Function0 function0, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.f = function0;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ d5p(String str, o7l o7lVar, uhl uhlVar, Context context) {
        this.b = (byte) 1;
        this.c = str;
        this.d = o7lVar;
        this.e = uhlVar;
        this.f = context;
    }

    public /* synthetic */ d5p(String str, Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ d5p(Function0 function0, Function1 function1, Function0 function2, o7l o7lVar, int i) {
        this.b = (byte) 7;
        this.f = function0;
        this.d = function1;
        this.c = function2;
        this.e = o7lVar;
    }
}
