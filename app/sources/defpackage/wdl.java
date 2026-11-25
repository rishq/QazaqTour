package defpackage;

import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class wdl {
    public static final e6x a = al6.O(pm9.c);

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
    public static final void a(gel gelVar, Function1 function1, Function1 function2, Function2 function3, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar;
        l7l l7lVar;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-159509292);
        int i2 = 2;
        int i3 = i | (wceVar2.h(gelVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | (wceVar2.j(function3) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | 196608;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            Function0 function4 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function4);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.multi_day_segments_section_title);
            riy riyVar = riy.Size300;
            float f = y29.H;
            l7l l7lVar3 = l7lVar2;
            vlfVar.y(bpyVar, ut3.H0(l7lVar2, f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            wce wceVar3 = wceVar2;
            fel felVar = gelVar.d;
            if (felVar.equals(ael.a)) {
                wceVar3.F0(267200890);
                d(ut3.H0(l7lVar3, f, 0.0f, 2), wceVar3, 0);
                wceVar3.w(false);
            } else {
                int i4 = 0;
                if (felVar instanceof eel) {
                    wceVar3.F0(267447681);
                    c((eel) felVar, function0, ut3.H0(l7lVar3, y29.G, 0.0f, 2), wceVar3, (i3 >> 9) & SyslogConstants.LOG_ALERT);
                    wceVar3.w(false);
                } else {
                    if (!(felVar instanceof bel)) {
                        throw yjx.p(wceVar3, 562806844, false);
                    }
                    wceVar3.F0(267779815);
                    o7l o7lVarH0 = ut3.H0(l7lVar3, f, 0.0f, 2);
                    bel belVar = (bel) felVar;
                    tfg tfgVar = belVar.a;
                    List list = tfgVar.b;
                    cc10 cc10Var = belVar.b;
                    Map map = gelVar.e;
                    Map map2 = gelVar.f;
                    Resources resources = (Resources) wceVar3.n(AndroidCompositionLocals_androidKt.c);
                    wceVar3.F0(244179004);
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    int i5 = 0;
                    for (Object obj : list) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            iz4.p();
                            throw null;
                        }
                        apy apyVarF = dpy.f(String.valueOf(i6));
                        apy apyVarF2 = dpy.f(((udl) obj).c);
                        int i7 = i4;
                        cpy[] cpyVarArr = new cpy[i2];
                        cpyVarArr[i7] = apyVarF;
                        cpyVarArr[1] = apyVarF2;
                        arrayList.add(dpy.e(R.string.multi_day_segment_card_title_with_prefix_num, cpyVarArr).c(wceVar3, i7));
                        i4 = i7;
                        i5 = i6;
                        i2 = 2;
                    }
                    wceVar3.w(i4);
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new v30(((udl) it.next()).a));
                        list = list;
                    }
                    List list2 = list;
                    boolean zH = wceVar3.h(arrayList2) | wceVar3.h(cc10Var) | wceVar3.h(map) | wceVar3.h(map2);
                    Object objO0 = wceVar3.o0();
                    if (zH || objO0 == qk5.a) {
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
                        Iterator it2 = list2.iterator();
                        int i8 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                iz4.p();
                                throw null;
                            }
                            udl udlVar = (udl) next;
                            String str = (String) arrayList.get(i8);
                            Iterator it3 = it2;
                            double d = udlVar.f;
                            l7l l7lVar4 = l7lVar3;
                            long j = udlVar.a;
                            String strF = cc10Var.f(resources, d, bc10.SINGLE_PLACE);
                            Boolean bool = (Boolean) map.get(new v30(j));
                            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                            c6x c6xVar = (c6x) map2.get(new v30(j));
                            if (c6xVar == null) {
                                c6xVar = a;
                            }
                            c6x c6xVar2 = c6xVar;
                            str.getClass();
                            strF.getClass();
                            c6xVar2.getClass();
                            arrayList3.add(new yhz(udlVar.a, Double.valueOf(udlVar.d), str, new apy(strF), dpy.f(udlVar.e.name()), null, null, zBooleanValue, udlVar.b, c6xVar2, true, true, null, 28672));
                            it2 = it3;
                            i8 = i9;
                            l7lVar3 = l7lVar4;
                        }
                        l7lVar = l7lVar3;
                        objO0 = isg.c0(arrayList3);
                        wceVar3.R0(objO0);
                    } else {
                        l7lVar = l7lVar3;
                    }
                    int i10 = i3 << 3;
                    q3b.b((tfg) objO0, function1, o7lVarH0, function2, function3, false, new k3b(new bpy(R.string.multi_day_show_all_segments), new bpy(R.string.multi_day_show_less_segments)), wceVar3, (i3 & SyslogConstants.LOG_ALERT) | 196608 | (i10 & 7168) | (i10 & 57344), 0);
                    wceVar3.w(false);
                }
                wceVar3.w(true);
                o7lVar2 = l7lVar;
                wceVar = wceVar3;
            }
            l7lVar = l7lVar3;
            wceVar3.w(true);
            o7lVar2 = l7lVar;
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(gelVar, function1, function2, function3, function0, o7lVar2, i, (byte) 15);
        }
    }

    public static final void b(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-57924330);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            chg chgVar = chg.v;
            chgVar.p(phw.n(o7lVar2, y29.J), wceVar, 0);
            e78.d(wceVar, phw.r(o7lVar2, y29.E));
            o7l o7lVarE2 = phw.e(o7lVar2, 1.0f);
            zfx.b.getClass();
            float f = y29.C;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            chgVar.s(phw.g(phw.e(o7lVar2, 0.3f), y29.D), wceVar, 0);
            chgVar.s(phw.g(phw.e(o7lVar2, 0.5f), f), wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar2, i, (byte) 29);
        }
    }

    public static final void c(eel eelVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2095438172);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(eelVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarE = phw.e(yg8.n(o7lVar, jD, pwt.b(y29.m)), 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            float f = y29.H;
            float f2 = y29.C;
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(l7lVar, f2, f);
            int i3 = i2;
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            oo3.h(cn3.o0(eelVar.a(), wceVar, 0), null, phw.n(l7lVar, y29.K), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            vlf vlfVar = vlf.u;
            vlfVar.y(eelVar.c(), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.I(eelVar.b(), null, new uhy(3), null, null, 0, 0, null, null, null, wceVar, 0, 0, 1018);
            wceVar = wceVar;
            if (eelVar instanceof cel) {
                wceVar.F0(155057772);
                jy9.r.y(new bpy(R.string.multi_day_segments_error_state_retry), new bpy(R.string.multi_day_segments_error_state_retry), function0, null, null, false, false, null, null, 0, 0, wceVar, (i3 << 3) & 896, 4088);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(155308066);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a(eelVar, function0, o7lVar, i, (byte) 28);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2075862895);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            wceVar.F0(-560171471);
            for (int i3 = 0; i3 < 3; i3++) {
                b(null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 28);
        }
    }
}
