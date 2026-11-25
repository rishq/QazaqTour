package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nb implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nb(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        f5p f5pVar = (f5p) this.d;
        aqu aquVar = (aqu) this.e;
        el20 el20Var = (el20) this.c;
        nml nmlVar = (nml) obj2;
        rk5 rk5Var = (rk5) obj3;
        sh5.v((Integer) obj4, (ic1) obj, nmlVar);
        ivf ivfVar = nmlVar.i;
        ll20 ll20VarH = ivfVar.h();
        zpu zpuVar = new zpu(nmlVar, ivfVar.b(), aquVar);
        fw6 fw6Var = fw6.b;
        s9e s9eVar = (s9e) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(skp.class));
        Bundle bundleB = ivfVar.b();
        if (bundleB != null) {
            j61.h(s9eVar, null, f5pVar, aquVar, el20Var, new c8e(bundleB.getLong("parkIdArg")), rk5Var, 56);
            return Unit.a;
        }
        k530.f("Missing parkId");
        return null;
    }

    private final Object b(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        fbq fbqVar = (fbq) this.d;
        rdq rdqVar = (rdq) this.e;
        Function1 function1 = (Function1) this.c;
        rbx rbxVar = (rbx) obj;
        int iIntValue = ((Integer) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        rbxVar.getClass();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(rbxVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            jaq jaqVar = (jaq) fbqVar.b.b.get(iIntValue);
            boolean z = rdqVar != null && jaqVar.a == rdqVar.a;
            String str = jaqVar.b;
            if (z) {
                str = null;
            }
            String str2 = str;
            long j = jaqVar.a;
            int i2 = i & 14;
            boolean zH = (i2 == 4) | wceVar.h(function1) | wceVar.h(jaqVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new ijd(rbxVar, function1, jaqVar, (byte) 25);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i2 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new abq(rbxVar, (byte) 0);
                wceVar.R0(objO1);
            }
            Function0 function2 = (Function0) objO1;
            o7l o7lVarQ = yg8.Q(phw.d(l7l.b, 1.0f), !z, new ti5((byte) 28), wceVar, 6);
            boolean z3 = i2 == 4;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new abq(rbxVar, (byte) 1);
                wceVar.R0(objO2);
            }
            Function0 function3 = (Function0) objO2;
            ugh ughVar = ugh.GRAPHICS_LAYER;
            o7lVarQ.getClass();
            function3.getClass();
            ughVar.getClass();
            q2j.m(str2, j, function0, function2, ln1.Z(o7lVarQ, new uxd((Object) function3, (Object) ughVar, (byte) 20)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3, Object obj4) {
        mfr mfrVar = (mfr) this.d;
        rfr rfrVar = mfrVar.b;
        Integer num = (Integer) this.e;
        Function2 function2 = (Function2) this.c;
        int iIntValue = ((Integer) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((wzo) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            int i = mfrVar.d;
            l7l l7lVar = l7l.b;
            if (iIntValue == i) {
                wceVar.F0(1768733510);
                lfr lfrVar = mfrVar.a;
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                lfr lfrVar2 = lfr.c;
                rgr.a(lfrVar, rfrVar, num, function2, o7lVarD, wceVar, 24576);
                wceVar.w(false);
            } else {
                wceVar.F0(1769012789);
                rgr.a(lfr.c, rfrVar, null, function2, phw.d(l7lVar, 1.0f), wceVar, 24960);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        Function0 function0 = (Function0) this.d;
        dol dolVar = (dol) this.e;
        el20 el20Var = (el20) this.c;
        nml nmlVar = (nml) obj2;
        sh5.v((Integer) obj4, (ic1) obj, nmlVar);
        ll20 ll20VarH = nmlVar.i.h();
        fw6 fw6Var = fw6.b;
        drs drsVar = (drs) euw.m(yjx.d(fw6Var, ll20VarH, el20Var, fw6Var), tos.a.b(drs.class));
        wce wceVar = (wce) ((rk5) obj3);
        boolean zJ = wceVar.j(dolVar);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new tj2(dolVar, (byte) 11);
            wceVar.R0(objO0);
        }
        s9j.k(drsVar, function0, (Function0) objO0, wceVar, 8);
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        dol dolVar = (dol) this.d;
        fvs fvsVar = (fvs) this.e;
        w5x w5xVar = (w5x) this.c;
        ((Integer) obj4).getClass();
        ((ic1) obj).getClass();
        ((nml) obj2).getClass();
        d030 d030Var = (d030) w5xVar.getValue();
        wce wceVar = (wce) ((rk5) obj3);
        boolean zJ = wceVar.j(dolVar) | wceVar.j(fvsVar);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new yyq(dolVar, fvsVar, (byte) 25);
            wceVar.R0(objO0);
        }
        x2j.C(d030Var, (Function1) objO0, wceVar, 0);
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3, Object obj4) {
        lf7 lf7Var = (lf7) this.d;
        Function1 function1 = (Function1) this.c;
        w5x w5xVar = (w5x) this.e;
        v5u v5uVar = (v5u) obj2;
        rk5 rk5Var = (rk5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        ((ic1) obj).getClass();
        v5uVar.getClass();
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((wce) rk5Var).h(v5uVar) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (!wceVar.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
            wceVar.w0();
        } else if (v5uVar instanceof r5u) {
            wceVar.F0(1164079769);
            wceVar.w(false);
        } else if (v5uVar instanceof u5u) {
            wceVar.F0(1164082031);
            qej.E(((u5u) v5uVar).a, lf7Var, null, function1, wceVar, 0);
            wceVar.w(false);
        } else if (v5uVar instanceof t5u) {
            wceVar.F0(1164090800);
            wgj.s((o5u) w5xVar.getValue(), lf7Var, null, function1, wceVar, 0);
            wceVar.w(false);
        } else {
            if (!(v5uVar instanceof s5u)) {
                throw yjx.p(wceVar, 1164078486, false);
            }
            wceVar.F0(1164099866);
            c8j.m(((s5u) v5uVar).a, lf7Var, null, function1, wceVar, 0);
            wceVar.w(false);
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        j4y j4yVar = (j4y) this.d;
        osu osuVar = (osu) this.e;
        lse lseVar = (lse) this.c;
        rk5 rk5Var = (rk5) obj3;
        sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
        e1i e1iVarA = h1i.a(0, 0, rk5Var, 3);
        mcj.o(j4yVar, e1iVarA, rk5Var, 0);
        gfj.D(osuVar, lseVar, phw.d(l7l.b, 1.0f), null, null, null, e1iVarA, rk5Var, 392);
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        tfg tfgVar = (tfg) this.d;
        lse lseVar = (lse) this.e;
        mmu mmuVar = (mmu) this.c;
        exh exhVar = (exh) obj;
        int iIntValue = ((Integer) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        exhVar.getClass();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            v6p v6pVar = (v6p) tfgVar.b.get(iIntValue);
            j210 j210VarO0 = uq50.o0(300, 0, null, 6);
            l7l l7lVar = l7l.b;
            j740.g(true, exh.a(exhVar, l7lVar, j210VarO0, 6), null, null, null, szr.K(-500436705, wceVar, new ggm(v6pVar, lseVar, mmuVar, (byte) 21)), wceVar, 196614, 28);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7lVar, y29.G));
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        r9x r9xVar = (r9x) this.d;
        m1i m1iVar = (m1i) this.e;
        Function1 function1 = (Function1) this.c;
        int iIntValue = ((Integer) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((exh) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            d8j.b((q9x) r9xVar.b.get(iIntValue), m1iVar, function1, wceVar, 64);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3, Object obj4) {
        Function1 function1 = (Function1) this.c;
        qbx qbxVar = (qbx) this.d;
        gh5 gh5Var = (gh5) this.e;
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((wzo) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            Object objInvoke = function1.invoke(num);
            boolean zH = wceVar.h(qbxVar);
            int i = iIntValue2 & SyslogConstants.LOG_ALERT;
            boolean zH2 = zH | (i == 32) | wceVar.h(objInvoke);
            Object objO0 = wceVar.o0();
            if (zH2 || objO0 == qk5.a) {
                objO0 = new rbx(iIntValue, objInvoke, qbxVar);
                wceVar.R0(objO0);
            }
            gh5Var.invoke((rbx) objO0, num, wceVar, Integer.valueOf(i));
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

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
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rk5 rk5Var;
        int i2;
        String string;
        int i3;
        byte b = this.b;
        byte b2 = 25;
        final byte b3 = 4;
        l7l l7lVar = l7l.b;
        byte b4 = 6;
        final byte b5 = 2;
        Function0 function0 = null;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.c;
        Object obj6 = this.e;
        final byte b6 = 3;
        Object obj7 = this.d;
        byte b7 = 14;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj7;
                ufx ufxVar = (ufx) obj6;
                Function1 function1 = (Function1) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var2;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    za zaVar = (za) tfgVar.b.get(iIntValue);
                    boolean zH = wceVar.h(zaVar);
                    Object objO0 = wceVar.o0();
                    Object obj8 = objO0;
                    if (zH || objO0 == pk5Var) {
                        pb pbVar = new pb(function1, zaVar, false ? 1 : 0);
                        wceVar.R0(pbVar);
                        obj8 = pbVar;
                    }
                    k4q.a(zaVar, ufxVar, (Function0) obj8, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                uy1 uy1Var = (uy1) obj7;
                final Function1 function2 = (Function1) obj5;
                final Function1 function3 = (Function1) obj6;
                int iIntValue3 = ((Integer) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((wce) rk5Var3).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var3;
                if (wceVar2.t0(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    final k4l k4lVar = (k4l) uy1Var.a.b.get(iIntValue3);
                    o7l o7lVarU0 = ut3.u0(phw.e(l7lVar, 1.0f), czg.Min);
                    owt owtVarB = pwt.b(y29.p);
                    o7lVarU0.getClass();
                    o7l o7lVarX = isg.X(o7lVarU0, 12.0f, owtVarB, false, 28);
                    mx8 mx8Var = zfx.a;
                    long jD = py8.d.d(wceVar2);
                    ejs ejsVar = bb20.k;
                    o7l o7lVarN = yg8.n(o7lVarX, jD, ejsVar);
                    boolean zH2 = wceVar2.h(function2) | wceVar2.j(k4lVar);
                    Object objO1 = wceVar2.o0();
                    Object obj9 = objO1;
                    if (zH2 || objO1 == pk5Var) {
                        final boolean z = false ? 1 : 0;
                        Function0 function4 = new Function0() { // from class: wv1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b8 = z;
                                k4l k4lVar2 = k4lVar;
                                Function1 function5 = function2;
                                switch (b8) {
                                    case 0:
                                        function5.invoke(new gz1(k4lVar2.a));
                                        break;
                                    default:
                                        function5.invoke(new gz1(k4lVar2.a));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(function4);
                        obj9 = function4;
                    }
                    o7l o7lVarC = b.c(o7lVarN, false, null, null, (Function0) obj9, 15);
                    idu iduVarA = hdu.a(new j42(0.0f, true, new e42(jy9.o, false ? 1 : 0)), jy9.l, wceVar2, 6);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                    boolean zH3 = wceVar2.h(k4lVar.f.a);
                    Object objO2 = wceVar2.o0();
                    Object obj10 = objO2;
                    if (zH3 || objO2 == pk5Var) {
                        pcg pcgVar = new pcg(context);
                        pcgVar.c = k4lVar.f.a;
                        pcgVar.e = new chg(b2);
                        rcg rcgVarA = pcgVar.a();
                        wceVar2.R0(rcgVarA);
                        obj10 = rcgVarA;
                    }
                    thj.s((rcg) obj10, null, yg8.n(phw.o(l7lVar, 80.0f, 120.0f), ey8.d.d(wceVar2), ejsVar), null, null, szr.K(-1789022731, wceVar2, new zf(k4lVar, (byte) 2)), null, null, null, ofj.g, wceVar2, 1572912, 48, 112568);
                    o7l o7lVarX2 = phw.x(new uvh(1.0f, true), 3);
                    boolean zH4 = wceVar2.h(function3) | wceVar2.j(k4lVar);
                    Object objO3 = wceVar2.o0();
                    Object obj11 = objO3;
                    if (zH4 || objO3 == pk5Var) {
                        final byte b8 = true ? (byte) 1 : (byte) 0;
                        Function0 function5 = new Function0() { // from class: wv1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b9 = b8;
                                k4l k4lVar2 = k4lVar;
                                Function1 function6 = function3;
                                switch (b9) {
                                    case 0:
                                        function6.invoke(new gz1(k4lVar2.a));
                                        break;
                                    default:
                                        function6.invoke(new gz1(k4lVar2.a));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(function5);
                        obj11 = function5;
                    }
                    zi3.h(k4lVar, o7lVarX2, (Function0) obj11, wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                tfg tfgVar2 = (tfg) obj7;
                Function2 function6 = (Function2) obj6;
                hqw hqwVar = (hqw) obj5;
                int iIntValue5 = ((Integer) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((wce) rk5Var4).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var4;
                if (wceVar3.t0(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    rd4 rd4Var = (rd4) tfgVar2.b.get(iIntValue5);
                    boolean zH5 = wceVar3.h(function6) | wceVar3.j(rd4Var);
                    Object objO4 = wceVar3.o0();
                    Object obj12 = objO4;
                    if (zH5 || objO4 == pk5Var) {
                        pb pbVar2 = new pb(function6, rd4Var, b2);
                        wceVar3.R0(pbVar2);
                        obj12 = pbVar2;
                    }
                    Function0 function7 = (Function0) obj12;
                    np4 np4Var = rd4Var.i;
                    if (np4Var == null) {
                        wceVar3.F0(1407973580);
                    } else {
                        wceVar3.F0(1407973581);
                        boolean zH6 = wceVar3.h(function6) | wceVar3.j(np4Var) | wceVar3.j(rd4Var);
                        Object objO5 = wceVar3.o0();
                        Object obj13 = objO5;
                        if (zH6 || objO5 == pk5Var) {
                            ga gaVar = new ga(function6, np4Var, rd4Var, HttpConstants.CR);
                            wceVar3.R0(gaVar);
                            obj13 = gaVar;
                        }
                        function0 = (Function0) obj13;
                    }
                    wceVar3.w(false);
                    Function0 function8 = function0;
                    boolean zH7 = wceVar3.h(hqwVar);
                    Object objO6 = wceVar3.o0();
                    Object obj14 = objO6;
                    if (zH7 || objO6 == pk5Var) {
                        be4 be4Var = new be4(hqwVar, false ? 1 : 0);
                        wceVar3.R0(be4Var);
                        obj14 = be4Var;
                    }
                    xd4.b(rd4Var, function7, function8, vbh.S(l7lVar, (y3e) obj14), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                oz5 oz5Var = (oz5) obj7;
                final nz5 nz5Var = (nz5) obj6;
                final dol dolVar = (dol) obj5;
                rk5 rk5Var5 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                sao.v(oz5Var.e, rk5Var5, 0);
                Unit unit = Unit.a;
                wce wceVar4 = (wce) rk5Var5;
                boolean zJ = wceVar4.j(nz5Var);
                Object objO7 = wceVar4.o0();
                if (zJ || objO7 == pk5Var) {
                    objO7 = new py5(nz5Var, false ? 1 : 0, false ? 1 : 0);
                    wceVar4.R0(objO7);
                }
                isg.k(wceVar4, unit, (Function2) objO7);
                sb9 sb9Var = oz5Var.a;
                boolean zJ2 = wceVar4.j(nz5Var) | wceVar4.j(dolVar);
                Object objO8 = wceVar4.o0();
                if (zJ2 || objO8 == pk5Var) {
                    final boolean z2 = false ? 1 : 0;
                    objO8 = new Function0() { // from class: my5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b9 = z2;
                            dol dolVar2 = dolVar;
                            nz5 nz5Var2 = nz5Var;
                            switch (b9) {
                                case 0:
                                    vi viVar = nz5Var2.i;
                                    iy5 iy5Var = iy5.Garmin;
                                    viVar.b(iy5Var);
                                    nz5Var2.I6(iy5Var);
                                    ln1.f0(a930.G(nz5Var2), null, null, new dz5(nz5Var2, null, (byte) 9), 3);
                                    dolVar2.b(tb9.INSTANCE, new oi5((byte) 10));
                                    break;
                                default:
                                    nz5Var2.D6();
                                    dolVar2.b(tb9.INSTANCE, new oi5((byte) 11));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar4.R0(objO8);
                }
                Function0 function9 = (Function0) objO8;
                boolean zJ3 = wceVar4.j(nz5Var) | wceVar4.j(dolVar);
                Object objO9 = wceVar4.o0();
                if (zJ3 || objO9 == pk5Var) {
                    final byte b9 = true ? (byte) 1 : (byte) 0;
                    objO9 = new Function0() { // from class: my5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b10 = b9;
                            dol dolVar2 = dolVar;
                            nz5 nz5Var2 = nz5Var;
                            switch (b10) {
                                case 0:
                                    vi viVar = nz5Var2.i;
                                    iy5 iy5Var = iy5.Garmin;
                                    viVar.b(iy5Var);
                                    nz5Var2.I6(iy5Var);
                                    ln1.f0(a930.G(nz5Var2), null, null, new dz5(nz5Var2, null, (byte) 9), 3);
                                    dolVar2.b(tb9.INSTANCE, new oi5((byte) 10));
                                    break;
                                default:
                                    nz5Var2.D6();
                                    dolVar2.b(tb9.INSTANCE, new oi5((byte) 11));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar4.R0(objO9);
                }
                Function0 function10 = (Function0) objO9;
                boolean zJ4 = wceVar4.j(nz5Var);
                Object objO10 = wceVar4.o0();
                if (zJ4 || objO10 == pk5Var) {
                    objO10 = new oy5(0, nz5Var, nz5.class, "onHealthConnectClick", "onHealthConnectClick()V", 0, (byte) 4);
                    wceVar4.R0(objO10);
                }
                sao.i(sb9Var, function9, function10, (Function0) ((dfh) objO10), wceVar4, 0);
                return unit;
            case 4:
                oz5 oz5Var2 = (oz5) obj7;
                Function0 function11 = (Function0) obj6;
                nz5 nz5Var2 = (nz5) obj5;
                rk5 rk5Var6 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, (nml) obj2);
                int i4 = qy5.a[oz5Var2.b.a().ordinal()];
                if (i4 == 1) {
                    i = R.string.preference_title_garmin_connect;
                } else {
                    if (i4 != 2) {
                        k530.a();
                        return null;
                    }
                    i = R.string.preference_title_coros_connect;
                }
                sao.v(i, rk5Var6, 0);
                x05 x05VarA = v05.a(al6.d, jy9.o, rk5Var6, 0);
                wce wceVar5 = (wce) rk5Var6;
                int iHashCode2 = Long.hashCode(wceVar5.T);
                q2q q2qVarP2 = wceVar5.p();
                l7l l7lVar2 = l7l.b;
                o7l o7lVarF2 = e78.F(rk5Var6, l7lVar2);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wce wceVar6 = (wce) rk5Var6;
                wceVar6.J0();
                if (wceVar6.S) {
                    wceVar6.o(vuhVar2);
                } else {
                    wceVar6.U0();
                }
                h7z.f(rk5Var6, x05VarA, ik5.g);
                h7z.f(rk5Var6, q2qVarP2, ik5.f);
                h7z.b(rk5Var6, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(rk5Var6, ik5.k);
                h7z.f(rk5Var6, o7lVarF2, ik5.d);
                if (function11 == null) {
                    wceVar6.F0(1385895195);
                    wceVar6.w(false);
                    rk5Var = rk5Var6;
                } else {
                    wceVar6.F0(1385895196);
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    vlfVar.r(bx8.D, uq50.d0(rk5Var6, R.string.send_to_device_accessibility_close_content_description), uq50.d0(rk5Var6, R.string.send_to_device_accessibility_close_on_click_label), ut3.J0(l7lVar2, y29.D, y29.J, 0.0f, 0.0f, 12), false, a8g.SMALL, null, null, function11, rk5Var6, 196608, 208);
                    rk5Var = rk5Var6;
                    wceVar6.w(false);
                }
                sao.h(oz5Var2.b, nz5Var2, rk5Var, 64);
                wceVar6.w(true);
                return Unit.a;
            case 5:
                t600 t600Var = (t600) obj7;
                final s600 s600Var = (s600) obj6;
                Function0 function12 = (Function0) obj5;
                rk5 rk5Var7 = (rk5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((o600) obj2).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 129) != 128)) {
                    o600 o600Var = t600Var.b;
                    if (o600Var instanceof m600) {
                        wceVar7.F0(-68822081);
                        String str = t600Var.d;
                        qa5 qa5Var = t600Var.c;
                        boolean zJ5 = wceVar7.j(s600Var);
                        Object objO11 = wceVar7.o0();
                        if (zJ5 || objO11 == pk5Var) {
                            objO11 = new ui7(0, s600Var, s600.class, "addYourRatingClicked", "addYourRatingClicked()V", 0, (byte) 24);
                            wceVar7.R0(objO11);
                        }
                        dfh dfhVar = (dfh) objO11;
                        z7j z7jVar = t600Var.h;
                        boolean zJ6 = wceVar7.j(s600Var);
                        Object objO12 = wceVar7.o0();
                        if (zJ6 || objO12 == pk5Var) {
                            objO12 = new ui7(0, s600Var, s600.class, "dismissOfflineDialog", "dismissOfflineDialog()V", 0, (byte) 25);
                            wceVar7.R0(objO12);
                        }
                        dfh dfhVar2 = (dfh) objO12;
                        zi00 zi00Var = t600Var.g;
                        boolean zJ7 = wceVar7.j(s600Var);
                        Object objO13 = wceVar7.o0();
                        if (zJ7 || objO13 == pk5Var) {
                            objO13 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b10 = b6;
                                    s600 s600Var2 = s600Var;
                                    switch (b10) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO13);
                        }
                        Function0 function13 = (Function0) objO13;
                        Function0 function14 = (Function0) dfhVar;
                        boolean zJ8 = wceVar7.j(s600Var);
                        Object objO14 = wceVar7.o0();
                        if (zJ8 || objO14 == pk5Var) {
                            objO14 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b10 = b3;
                                    s600 s600Var2 = s600Var;
                                    switch (b10) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO14);
                        }
                        s7j.x(str, qa5Var, function13, function14, z7jVar, zi00Var, (Function0) objO14, (Function0) dfhVar2, wceVar7, 32768);
                        wceVar7.w(false);
                    } else if (o600Var instanceof n600) {
                        wceVar7.F0(-67801871);
                        boolean zJ9 = wceVar7.j(s600Var);
                        Object objO15 = wceVar7.o0();
                        if (zJ9 || objO15 == pk5Var) {
                            final byte b10 = 5;
                            objO15 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b11 = b10;
                                    s600 s600Var2 = s600Var;
                                    switch (b11) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO15);
                        }
                        Function0 function15 = (Function0) objO15;
                        boolean zJ10 = wceVar7.j(s600Var) | wceVar7.h(function12);
                        Object objO16 = wceVar7.o0();
                        if (zJ10 || objO16 == pk5Var) {
                            objO16 = new bp5((Object) s600Var, (Object) function12, (byte) 26);
                            wceVar7.R0(objO16);
                        }
                        l3j.m(0, wceVar7, function15, (Function0) objO16, false);
                        boolean zJ11 = wceVar7.j(s600Var);
                        Object objO17 = wceVar7.o0();
                        if (zJ11 || objO17 == pk5Var) {
                            final boolean z3 = false ? 1 : 0;
                            objO17 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b11 = z3;
                                    s600 s600Var2 = s600Var;
                                    switch (b11) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO17);
                        }
                        yg8.b(0, 1, wceVar7, (Function0) objO17, false);
                        wceVar7.w(false);
                    } else {
                        if (!(o600Var instanceof l600)) {
                            throw yjx.p(wceVar7, -1941885155, false);
                        }
                        wceVar7.F0(-67110757);
                        boolean zJ12 = wceVar7.j(s600Var);
                        Object objO18 = wceVar7.o0();
                        if (zJ12 || objO18 == pk5Var) {
                            final byte b11 = true ? (byte) 1 : (byte) 0;
                            objO18 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b12 = b11;
                                    s600 s600Var2 = s600Var;
                                    switch (b12) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO18);
                        }
                        Function0 function16 = (Function0) objO18;
                        boolean zJ13 = wceVar7.j(s600Var);
                        Object objO19 = wceVar7.o0();
                        if (zJ13 || objO19 == pk5Var) {
                            objO19 = new jv1(2, s600Var, s600.class, "addReviewClicked", "addReviewClicked(ILjava/util/List;)V", 0, (byte) 18);
                            wceVar7.R0(objO19);
                        }
                        u8o.a(function16, (Function2) ((dfh) objO19), t600Var.g, wceVar7, 0);
                        boolean zJ14 = wceVar7.j(s600Var);
                        Object objO20 = wceVar7.o0();
                        if (zJ14 || objO20 == pk5Var) {
                            objO20 = new Function0() { // from class: tf9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object value;
                                    Object value2;
                                    byte b12 = b5;
                                    s600 s600Var2 = s600Var;
                                    switch (b12) {
                                        case 0:
                                            s600Var2.C6();
                                            break;
                                        case 1:
                                            s600Var2.C6();
                                            break;
                                        case 2:
                                            s600Var2.C6();
                                            break;
                                        case 3:
                                            e6x e6xVar = s600Var2.g;
                                            v30 v30Var = ((t600) e6xVar.getValue()).e;
                                            if (v30Var != null) {
                                                long j = v30Var.a;
                                                lmz lmzVar = s600Var2.c;
                                                gr0 gr0Var = ((t600) e6xVar.getValue()).f;
                                                lmzVar.getClass();
                                                gr0Var.getClass();
                                                lmzVar.a.b(new tal(j, gr0Var));
                                            }
                                            e6x e6xVar2 = s600Var2.f;
                                            do {
                                                value = e6xVar2.getValue();
                                            } while (!e6xVar2.k(value, t600.a((t600) value, f7w.Expanded, new n600(), null, null, null, null, null, null, 252)));
                                            break;
                                        case 4:
                                            e6x e6xVar3 = s600Var2.f;
                                            do {
                                                value2 = e6xVar3.getValue();
                                            } while (!e6xVar3.k(value2, t600.a((t600) value2, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                                            break;
                                        default:
                                            s600Var2.C6();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar7.R0(objO20);
                        }
                        yg8.b(0, 1, wceVar7, (Function0) objO20, false);
                        wceVar7.w(false);
                    }
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var8 = (rk5) obj3;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                keh.m((ist) obj7, cn1.b0(rk5Var8, ((Number) ((Function0) obj6).invoke()).intValue()), (h0x) obj5, rk5Var8, 0);
                return Unit.a;
            case 7:
                lnq lnqVar = (lnq) obj7;
                Function0 function17 = (Function0) obj6;
                Function0 function18 = (Function0) obj5;
                ((Integer) obj2).getClass();
                rk5 rk5Var9 = (rk5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                wce wceVar8 = (wce) rk5Var9;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 129) != 128)) {
                    ml6.a((jnq) lnqVar, function17, function18, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                m1i m1iVar = (m1i) obj7;
                gh5 gh5Var = (gh5) obj6;
                w5x w5xVar = (w5x) obj5;
                int iIntValue9 = ((Integer) obj2).intValue();
                rk5 rk5Var10 = (rk5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= ((wce) rk5Var10).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar9 = (wce) rk5Var10;
                if (wceVar9.t0(iIntValue10 & 1, (iIntValue10 & 145) != 144)) {
                    gqf gqfVar = (gqf) m1iVar.b(iIntValue9);
                    if (gqfVar == null) {
                        wceVar9.F0(-1249295889);
                        wceVar9.w(false);
                    } else {
                        wceVar9.F0(-1249295888);
                        Integer num = (Integer) w5xVar.getValue();
                        gh5Var.invoke(gqfVar, Boolean.valueOf(num != null && num.intValue() == iIntValue9), wceVar9, 0);
                        wceVar9.w(false);
                    }
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                Function1 function19 = (Function1) obj5;
                aqu aquVar = (aqu) obj7;
                tj2 tj2Var = (tj2) obj6;
                nml nmlVar = (nml) obj2;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                nmlVar.getClass();
                ivf ivfVar = nmlVar.i;
                Unit unit2 = Unit.a;
                wce wceVar10 = (wce) ((rk5) obj3);
                boolean zH8 = wceVar10.h(function19);
                Object objO21 = wceVar10.o0();
                Object obj15 = objO21;
                if (zH8 || objO21 == pk5Var) {
                    hv1 hv1Var = new hv1((byte) 8, null, function19);
                    wceVar10.R0(hv1Var);
                    obj15 = hv1Var;
                }
                isg.k(wceVar10, unit2, (Function2) obj15);
                bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                Context context2 = (Context) wceVar10.n(bx9Var);
                ll20 ll20VarH = ivfVar.h();
                Bundle bundleB = ivfVar.b();
                aquVar.getClass();
                zpu zpuVar = new zpu(nmlVar, bundleB, aquVar);
                fw6 fw6Var = fw6.b;
                eqh eqhVar = (eqh) euw.m(cy3.e(fw6Var, ll20VarH, zpuVar, fw6Var), tos.a.b(eqh.class));
                e1s e1sVar = eqhVar.g;
                boolean zJ15 = wceVar10.j(eqhVar) | wceVar10.j(context2);
                Object objO22 = wceVar10.o0();
                Object obj16 = objO22;
                if (zJ15 || objO22 == pk5Var) {
                    c2f c2fVar = new c2f((Object) eqhVar, (Object) context2, (Continuation) (false ? 1 : 0), b2);
                    wceVar10.R0(c2fVar);
                    obj16 = c2fVar;
                }
                isg.k(wceVar10, e1sVar, (Function2) obj16);
                b39.a(sao.z((Context) wceVar10.n(bx9Var)), true, null, szr.K(-1684995712, wceVar10, new zfc(eqhVar, tj2Var, ut3.d0(eqhVar.e, wceVar10, 0), b7)), wceVar10, 3120, 4);
                return unit2;
            case 10:
                Activity activity = (Activity) obj7;
                xji xjiVar = (xji) obj6;
                to6 to6Var = (to6) obj5;
                fj fjVar = (fj) obj2;
                rk5 rk5Var11 = (rk5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                ((od1) obj).getClass();
                fjVar.getClass();
                if ((iIntValue11 & 48) == 0) {
                    iIntValue11 |= ((wce) rk5Var11).h(fjVar) ? 32 : 16;
                }
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 145) != 144)) {
                    o7l o7lVarZ = o41.Z(l7lVar);
                    zfx.b.getClass();
                    float f = y29.E;
                    o7l o7lVarJ0 = ut3.J0(o7lVarZ, f, 0.0f, f, f, 2);
                    boolean zJ16 = wceVar11.j(activity);
                    Object objO23 = wceVar11.o0();
                    if (zJ16 || objO23 == pk5Var) {
                        objO23 = new ali(activity, true ? (byte) 1 : (byte) 0);
                        wceVar11.R0(objO23);
                    }
                    Function1 function20 = (Function1) objO23;
                    boolean zJ17 = wceVar11.j(xjiVar) | wceVar11.j(activity);
                    Object objO24 = wceVar11.o0();
                    if (zJ17 || objO24 == pk5Var) {
                        objO24 = new nwh(xjiVar, activity, b4);
                        wceVar11.R0(objO24);
                    }
                    Function1 function21 = (Function1) objO24;
                    boolean zJ18 = wceVar11.j(xjiVar) | wceVar11.j(to6Var);
                    Object objO25 = wceVar11.o0();
                    if (zJ18 || objO25 == pk5Var) {
                        objO25 = new nwh((Object) xjiVar, (Object) to6Var, (byte) 7);
                        wceVar11.R0(objO25);
                    }
                    e250.a(fjVar, function20, o7lVarJ0, function21, (Function1) objO25, wceVar11, (iIntValue11 >> 3) & 14, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                exh exhVar = (exh) obj7;
                Function1 function22 = (Function1) obj5;
                vun vunVar = (vun) obj6;
                rk5 rk5Var12 = (rk5) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                ((k72) obj2).getClass();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 129) != 128)) {
                    o7l o7lVarI = phw.i(jq6.n(0.75f, exhVar.b(l7lVar, 1.0f), false), 0.0f, 633.0f, 1);
                    zfx.b.getClass();
                    o7l o7lVarN2 = yg8.n(hzg.i(ut3.J0(o7lVarI, 0.0f, 0.0f, 0.0f, y29.D, 7), pwt.b(y29.m)), ry8.d.d(wceVar12), bb20.k);
                    String strD0 = uq50.d0(wceVar12, R.string.observation_result_image_click_action);
                    boolean zH9 = wceVar12.h(function22) | wceVar12.j(vunVar);
                    Object objO26 = wceVar12.o0();
                    if (zH9 || objO26 == pk5Var) {
                        objO26 = new drn(function22, vunVar, (byte) 1);
                        wceVar12.R0(objO26);
                    }
                    o7l o7lVarC2 = b.c(o7lVarN2, false, strD0, null, (Function0) objO26, 13);
                    pcg pcgVar2 = new pcg((Context) wceVar12.n(AndroidCompositionLocals_androidKt.b));
                    pcgVar2.c = vunVar.a;
                    p45.c(pcgVar2.a(), uq50.d0(wceVar12, R.string.observation_reference_image_content_description), o7lVarC2, null, ofj.h, wceVar12, 1572864, 4024);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                List list = (List) obj7;
                Function1 function23 = (Function1) obj5;
                Function1 function24 = (Function1) obj6;
                exh exhVar2 = (exh) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                rk5 rk5Var13 = (rk5) obj3;
                int iIntValue14 = ((Integer) obj4).intValue();
                exhVar2.getClass();
                if ((iIntValue14 & 6) == 0) {
                    i2 = (((wce) rk5Var13).h(exhVar2) ? (byte) 4 : (byte) 2) | iIntValue14;
                } else {
                    i2 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i2 |= ((wce) rk5Var13).f(iIntValue13) ? 32 : 16;
                }
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(i2 & 1, (i2 & 147) != 146)) {
                    vun vunVar2 = (vun) list.get(iIntValue13 % list.size());
                    Context context3 = (Context) wceVar13.n(AndroidCompositionLocals_androidKt.b);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar13, 0);
                    int iHashCode3 = Long.hashCode(wceVar13.T);
                    q2q q2qVarP3 = wceVar13.p();
                    o7l o7lVarF3 = e78.F(wceVar13, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar13.J0();
                    if (wceVar13.S) {
                        wceVar13.o(vuhVar3);
                    } else {
                        wceVar13.U0();
                    }
                    h7z.f(wceVar13, x05VarA2, ik5.g);
                    h7z.f(wceVar13, q2qVarP3, ik5.f);
                    h7z.b(wceVar13, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar13, ik5.k);
                    h7z.f(wceVar13, o7lVarF3, ik5.d);
                    pcg pcgVar3 = new pcg(context3);
                    pcgVar3.c = vunVar2.a;
                    thj.s(pcgVar3.a(), context3.getString(R.string.observation_reference_image_content_description), null, nw4.c, szr.K(973512999, wceVar13, new nb((Object) exhVar2, function24, (Object) vunVar2, (byte) 11)), nw4.d, null, null, null, null, wceVar13, 1794048, 0, 130956);
                    boolean zJ19 = wceVar13.j(vunVar2) | wceVar13.h(function23);
                    Object objO27 = wceVar13.o0();
                    Object obj17 = objO27;
                    if (zJ19 || objO27 == pk5Var) {
                        drn drnVar = new drn(vunVar2, function23, (byte) 0);
                        wceVar13.R0(drnVar);
                        obj17 = drnVar;
                    }
                    gfj.e(vunVar2, (Function0) obj17, wceVar13, 0);
                    wceVar13.w(true);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 13:
                f5p f5pVar = (f5p) obj7;
                aqu aquVar2 = (aqu) obj6;
                el20 el20Var = (el20) obj5;
                nml nmlVar2 = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar2);
                ivf ivfVar2 = nmlVar2.i;
                ll20 ll20VarH2 = ivfVar2.h();
                fw6 fw6Var2 = fw6.b;
                el20Var.getClass();
                fw6Var2.getClass();
                euw euwVar = new euw(ll20VarH2, el20Var, fw6Var2);
                uos uosVar = tos.a;
                b8z b8zVar = (b8z) euw.m(euwVar, uosVar.b(b8z.class));
                j7i j7iVar = j7i.ON_CREATE;
                wce wceVar14 = (wce) ((rk5) obj3);
                boolean zJ20 = wceVar14.j(b8zVar);
                Object objO28 = wceVar14.o0();
                if (zJ20 || objO28 == pk5Var) {
                    objO28 = new pdp(b8zVar, (byte) 0);
                    wceVar14.R0(objO28);
                }
                d0f.h(j7iVar, null, (Function0) objO28, wceVar14, 6);
                zdp zdpVar = (zdp) euw.m(new euw(ivfVar2.h(), new zpu(nmlVar2, ivfVar2.b(), aquVar2), fw6Var2), uosVar.b(zdp.class));
                glp glpVar = (glp) euw.m(new euw(ivfVar2.h(), el20Var, fw6Var2), uosVar.b(glp.class));
                Bundle bundleB2 = ivfVar2.b();
                if (bundleB2 != null) {
                    j61.h(zdpVar, glpVar, f5pVar, aquVar2, el20Var, new c8e(bundleB2.getLong("parkIdArg")), wceVar14, 72);
                    return Unit.a;
                }
                k530.f("Missing parkId");
                return null;
            case 14:
                sxn sxnVar = (sxn) obj7;
                f5p f5pVar2 = (f5p) obj6;
                nml nmlVar3 = (nml) obj2;
                rk5 rk5Var14 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar3);
                ivf ivfVar3 = nmlVar3.i;
                ll20 ll20VarH3 = ivfVar3.h();
                zpu zpuVar2 = new zpu(nmlVar3, ivfVar3.b(), (aqu) obj5);
                fw6 fw6Var3 = fw6.b;
                n1g n1gVar = (n1g) euw.m(cy3.e(fw6Var3, ll20VarH3, zpuVar2, fw6Var3), tos.a.b(n1g.class));
                Bundle bundleB3 = ivfVar3.b();
                if (bundleB3 == null || (string = bundleB3.getString("pageTitle")) == null) {
                    k530.f("Missing page title");
                    return null;
                }
                baj.n(n1gVar, string, sxnVar, f5pVar2, rk5Var14, 8);
                return Unit.a;
            case 15:
                return a(obj, obj2, obj3, obj4);
            case 16:
                return b(obj, obj2, obj3, obj4);
            case 17:
                return c(obj, obj2, obj3, obj4);
            case 18:
                return e(obj, obj2, obj3, obj4);
            case 19:
                return f(obj, obj2, obj3, obj4);
            case 20:
                return g(obj, obj2, obj3, obj4);
            case 21:
                return h(obj, obj2, obj3, obj4);
            case 22:
                return i(obj, obj2, obj3, obj4);
            case 23:
                return j(obj, obj2, obj3, obj4);
            case 24:
                return k(obj, obj2, obj3, obj4);
            default:
                tfg tfgVar3 = (tfg) obj7;
                cpy cpyVar = (cpy) obj6;
                fqw fqwVar = (fqw) obj5;
                rbx rbxVar = (rbx) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                rk5 rk5Var15 = (rk5) obj3;
                int iIntValue16 = ((Integer) obj4).intValue();
                rbxVar.getClass();
                if ((iIntValue16 & 6) == 0) {
                    i3 = (((wce) rk5Var15).h(rbxVar) ? 4 : 2) | iIntValue16;
                } else {
                    i3 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i3 |= ((wce) rk5Var15).f(iIntValue15) ? 32 : 16;
                }
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(i3 & 1, (i3 & 147) != 146)) {
                    de30 de30Var = (de30) tfgVar3.b.get(iIntValue15);
                    ce30 ce30VarB = de30Var.b();
                    float fA0 = cn1.a0(fqwVar.g(), wceVar15);
                    boolean z4 = (i3 & 14) == 4;
                    Object objO29 = wceVar15.o0();
                    if (z4 || objO29 == pk5Var) {
                        objO29 = new abq(rbxVar, (byte) 2);
                        wceVar15.R0(objO29);
                    }
                    s7j.v(ce30VarB, cpyVar, fA0, (Function0) objO29, null, szr.K(1079455203, wceVar15, new x4u(de30Var, (byte) 12)), wceVar15, 196608);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ nb(Object obj, Function1 function1, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = function1;
        this.e = obj2;
    }

    public /* synthetic */ nb(Function1 function1, Object obj, b4e b4eVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = obj;
        this.e = b4eVar;
    }
}
