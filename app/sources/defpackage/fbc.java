package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fbc {
    public static final float a = y29.E;
    public static final float b = 5.0f;

    static {
        ArrayList arrayList = new ArrayList(8);
        for (int i = 0; i < 8; i++) {
            String strF = fbu.f(i, "preview-week-");
            apy apyVar = new apy(fbu.f(i, "Week "));
            vu9 vu9Var = wu9.c;
            long jG0 = bb20.G0(i * 7, cv9.DAYS);
            int i2 = xty.b;
            arrayList.add(new vnd(strF, apyVar, jG0));
        }
        isg.c0(arrayList);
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
    public static final void a(iac iacVar, final Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        final fqw fqwVar;
        Object obj;
        final float f;
        hb1 hb1Var;
        Continuation continuation;
        boolean z;
        Object obj2;
        tfg tfgVar = iacVar.a;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(193326954);
        int i2 = i | (wceVar.h(iacVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            final int i3 = iz4.i(tfgVar);
            final int iB = iacVar.b();
            float f2 = i3 == 0 ? 0.0f : iB / i3;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Object obj3 = objO0;
            if (objO0 == pk5Var) {
                hb1 hb1VarA = cn3.a(f2);
                wceVar.R0(hb1VarA);
                obj3 = hb1VarA;
            }
            hb1 hb1Var2 = (hb1) obj3;
            Float fValueOf = Float.valueOf(f2);
            Boolean boolValueOf = Boolean.valueOf(iacVar.c);
            boolean zJ = ((i2 & 14) == 4) | wceVar.j(hb1Var2) | wceVar.e(f2);
            Object objO1 = wceVar.o0();
            Object obj4 = objO1;
            if (zJ || objO1 == pk5Var) {
                cbc cbcVar = new cbc(iacVar, hb1Var2, f2, (Continuation) null);
                wceVar.R0(cbcVar);
                obj4 = cbcVar;
            }
            isg.m(fValueOf, boolValueOf, (Function2) obj4, wceVar);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            float f3 = a;
            float fX0 = j39Var.x0(f3);
            Object objO2 = wceVar.o0();
            Object obj5 = objO2;
            if (objO2 == pk5Var) {
                fqw fqwVarA = b.a(0.0f);
                wceVar.R0(fqwVarA);
                obj5 = fqwVarA;
            }
            fqw fqwVar2 = (fqw) obj5;
            Object objO3 = wceVar.o0();
            Object obj6 = objO3;
            if (objO3 == pk5Var) {
                fqw fqwVarA2 = b.a(0.0f);
                wceVar.R0(fqwVarA2);
                obj6 = fqwVarA2;
            }
            fqw fqwVar3 = (fqw) obj6;
            boolean zE = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.e(fX0) | wceVar.f(i3) | wceVar.f(iB);
            Object objO4 = wceVar.o0();
            if (zE || objO4 == pk5Var) {
                fqwVar = fqwVar2;
                f = fX0;
                hb1Var = hb1Var2;
                continuation = null;
                obj = new Function1() { // from class: yac
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        float fFloatValue = ((Float) obj7).floatValue();
                        float fG = fqwVar.g() - f;
                        if (fG < 0.0f) {
                            fG = 0.0f;
                        }
                        if (fG > 0.0f) {
                            float f4 = fFloatValue / fG;
                            int i4 = i3;
                            int iD = ixr.d(gmk.b(f4 * i4), 0, i4);
                            if (iD != iB) {
                                function1.invoke(new x9c(iD));
                            }
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(obj);
            } else {
                hb1Var = hb1Var2;
                fqwVar = fqwVar2;
                obj = objO4;
                f = fX0;
                continuation = null;
            }
            Function1 function2 = (Function1) obj;
            uhl uhlVarN0 = al6.N0(function2, wceVar);
            boolean zE2 = wceVar.e(f) | wceVar.h(function2);
            Object objO5 = wceVar.o0();
            Object obj7 = objO5;
            if (zE2 || objO5 == pk5Var) {
                d11 d11Var = new d11(f, function2, fqwVar, fqwVar3);
                wceVar.R0(d11Var);
                obj7 = d11Var;
            }
            qr9 qr9VarB = or9.b(wceVar, (Function1) obj7);
            float fG = fqwVar.g() - f;
            if (fG < 0.0f) {
                fG = 0.0f;
            }
            String strC0 = uq50.c0(R.string.accessibility_fall_foliage_week_slider, new Object[]{((vnd) tfgVar.b.get(iB)).b.b(wceVar)}, wceVar);
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), f3);
            Object objO6 = wceVar.o0();
            Object obj8 = objO6;
            if (objO6 == pk5Var) {
                rc1 rc1Var = new rc1(fqwVar, (byte) 2);
                wceVar.R0(rc1Var);
                obj8 = rc1Var;
            }
            o7l o7lVarN0 = cn3.n0(o7lVarG, (Function1) obj8);
            lbo lboVar = lbo.Horizontal;
            boolean zJ2 = wceVar.j(hb1Var) | wceVar.e(fG);
            Object objO7 = wceVar.o0();
            Object obj9 = objO7;
            if (zJ2 || objO7 == pk5Var) {
                z01 z01Var = new z01(hb1Var, fG, fqwVar3, continuation);
                wceVar.R0(z01Var);
                obj9 = z01Var;
            }
            o7l o7lVarA = or9.a(o7lVarN0, qr9VarB, lboVar, false, null, false, (y3e) obj9, null, false, 220);
            Float fValueOf2 = Float.valueOf(fG);
            boolean zE3 = wceVar.e(f) | wceVar.e(fG) | wceVar.h(uhlVarN0);
            Object objO8 = wceVar.o0();
            Object obj10 = objO8;
            if (zE3 || objO8 == pk5Var) {
                ebc ebcVar = new ebc(f, fG, fqwVar3, uhlVarN0);
                wceVar.R0(ebcVar);
                obj10 = ebcVar;
            }
            o7l o7lVarA2 = owx.a(o7lVarA, fValueOf2, (PointerInputEventHandler) obj10);
            boolean zH = wceVar.h(strC0);
            Object objO9 = wceVar.o0();
            if (zH || objO9 == pk5Var) {
                z = false;
                zac zacVar = new zac(strC0, false ? 1 : 0);
                wceVar.R0(zacVar);
                obj2 = zacVar;
            } else {
                z = false;
                obj2 = objO9;
            }
            o7l o7lVarC = yhv.c(o7lVarA2, z, (Function1) obj2);
            mok mokVarC = rj3.c(jy9.f, z);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mx8 mx8Var = zfx.a;
            long jD = e19.d.d(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f4 = b;
            o7l o7lVarI = hzg.i(phw.g(o7lVarE, f4), pwt.b(f4 / 2.0f));
            long jD2 = wy8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            o7l o7lVarN = yg8.n(o7lVarI, jD2, ejsVar);
            boolean zJ3 = wceVar.j(hb1Var) | wceVar.e(fG) | wceVar.e(f) | wceVar.g(jD);
            Object objO10 = wceVar.o0();
            if (zJ3 || objO10 == pk5Var) {
                objO10 = new abc(hb1Var, fG, f, jD);
                wceVar.R0(objO10);
            }
            byte b2 = 0;
            rj3.a(yg8.x(o7lVarN, (Function1) objO10), wceVar, 0);
            boolean zJ4 = wceVar.j(hb1Var) | wceVar.e(fG);
            Object objO11 = wceVar.o0();
            Object obj11 = objO11;
            if (zJ4 || objO11 == pk5Var) {
                bbc bbcVar = new bbc(hb1Var, fG, b2);
                wceVar.R0(bbcVar);
                obj11 = bbcVar;
            }
            rj3.a(yg8.n(hzg.i(phw.n(ln1.o0(l7lVar, (Function1) obj11), f3), pwt.a), my8.d.d(wceVar), ejsVar), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(iacVar, function1, o7lVar, i, (byte) 25);
        }
    }
}
