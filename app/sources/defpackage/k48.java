package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k48 {
    public static final List a = iz4.j(new vz4(uq50.c(4283164671L)), new vz4(uq50.c(4285780846L)), new vz4(uq50.c(4294953023L)), new vz4(uq50.c(4294912324L)), new vz4(uq50.c(4291035195L)), new vz4(uq50.c(4286128324L)));

    public static final void a(o48 o48Var, o7l o7lVar, rk5 rk5Var, int i) {
        o48 o48Var2;
        o48Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(193505992);
        int i2 = i | (wceVar.h(o48Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_conditions_weather_sheet_aqi_section_title);
            riy riyVar = riy.Size300;
            float f = y29.E;
            l7l l7lVar = l7l.b;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            float f2 = y29.m;
            o7l o7lVarI = hzg.i(yg8.n(l7lVar, jD, pwt.b(f2)), pwt.b(f2));
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarI, y29.G);
            x05 x05VarA2 = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o48Var2 = o48Var;
            vlfVar.y(o48Var2.a, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            b(o48Var2.b, 48, wceVar, phw.e(l7lVar, 1.0f));
            vlfVar.I(new bpy(R.string.trail_conditions_aqi_source), null, null, o29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            o48Var2 = o48Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(o48Var2, o7lVar, i, (byte) 3);
        }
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
    public static final void b(float f, int i, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1152338291);
        int i2 = (wceVar.e(f) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            final long jD = my8.d.d(wceVar);
            final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(u84.Q(8.0f, wceVar))) << 32) | (((long) Float.floatToRawIntBits(u84.Q(8.0f, wceVar))) & 4294967295L);
            final long jD2 = ry8.d.d(wceVar);
            final w5x w5xVarB = ub1.b(f / 5.0f, xww.a, "animatedAqiPercent", wceVar, 3072, 20);
            o7l o7lVarG = phw.g(o7lVar, 6.0f);
            boolean zG = wceVar.g(jFloatToRawIntBits) | wceVar.h(w5xVarB) | wceVar.g(jD2) | wceVar.g(jD);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                Function1 function1 = new Function1() { // from class: j48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        yr9.W(yr9Var, ofj.B(k48.a), 0L, yr9Var.e(), jFloatToRawIntBits, null, 242);
                        float fFloatValue = ((Number) w5xVarB.getValue()).floatValue();
                        zfx.b.getClass();
                        float fX0 = yr9Var.x0(y29.E);
                        float fIntBitsToFloat = ((Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - (fX0 * 2.0f)) * fFloatValue) + fX0;
                        float fC = ixr.c(fIntBitsToFloat, 0.0f, Float.intBitsToFloat((int) (yr9Var.e() >> 32)));
                        float f2 = (-(yr9Var.x0(10.0f) - yr9Var.x0(6.0f))) / 2.0f;
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        float fX1 = yr9Var.x0(2.0f) * 2.0f;
                        float fX2 = yr9Var.x0(10.0f);
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fX1)) << 32) | (((long) Float.floatToRawIntBits(fX2)) & 4294967295L);
                        yr9.o0(yr9Var, jD2, z1o.a(fIntBitsToFloat - (yr9Var.x0(2.0f) / 2.0f), -1.0f), jFloatToRawIntBits3, 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                        float fX3 = yr9Var.x0(2.0f);
                        float fX4 = yr9Var.x0(10.0f);
                        yr9.o0(yr9Var, jD, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fX3)) << 32) | (((long) Float.floatToRawIntBits(fX4)) & 4294967295L), 0.0f, null, null, SyslogConstants.LOG_CLOCK);
                        return Unit.a;
                    }
                };
                wceVar.R0(function1);
                objO0 = function1;
            }
            o41.a(0, wceVar, o7lVarG, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f, o7lVar, i, (byte) 2);
        }
    }
}
