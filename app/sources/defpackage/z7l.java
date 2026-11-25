package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z7l implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z7l(float f, owt owtVar, long j) {
        this.c = f;
        this.e = owtVar;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        float f;
        byte b = this.b;
        float f2 = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                final owt owtVar = (owt) obj2;
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                final float fB = jt3Var.b() * f2;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jt3Var.b.e() >> 32)) + fB)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jt3Var.b.e() & 4294967295L)) + fB)) & 4294967295L);
                float f3 = (-fB) / 2.0f;
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
                final long j = this.d;
                return jt3Var.c(new Function1() { // from class: x7l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        dvh dvhVar = (dvh) obj3;
                        dvhVar.getClass();
                        dvhVar.a();
                        m74 m74Var = dvhVar.b;
                        huh layoutDirection = dvhVar.getLayoutDirection();
                        owt owtVar2 = owtVar;
                        long j2 = jFloatToRawIntBits;
                        p45 p45VarA = owtVar2.a(j2, layoutDirection, dvhVar);
                        boolean z = p45VarA instanceof jeo;
                        long j3 = j;
                        long j4 = jFloatToRawIntBits2;
                        float f4 = fB;
                        if (z) {
                            yr9.o0(dvhVar, j3, j4, j2, 0.0f, new tdx(f4, 0.0f, 0, 0, null, 30), null, SyslogConstants.LOG_AUDIT);
                        } else if (p45VarA instanceof keo) {
                            yr9.t0(dvhVar, j3, j4, j2, ((keo) p45VarA).i.e, new tdx(f4, 0.0f, 0, 0, null, 30), 0.0f, 224);
                        } else {
                            if (!(p45VarA instanceof ieo)) {
                                k530.a();
                                return null;
                            }
                            rt60 rt60Var = m74Var.c;
                            rt60Var.k().q();
                            rt60Var.k().g(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
                            yr9.L(dvhVar, ((ieo) p45VarA).i, j3, 0.0f, new tdx(f4, 0.0f, 0, 0, null, 30), 52);
                            rt60Var.k().i();
                        }
                        return Unit.a;
                    }
                });
            case 1:
                ks ksVar = (ks) obj2;
                long j2 = this.d;
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fE = ksVar.e(f7w.Collapsed, f7w.Expanded);
                float fX0 = yr9Var.x0(f2) * fE;
                float fX1 = yr9Var.x0(24.0f) * fE;
                if (fE > 0.0f && ksVar.f() > 0.0f) {
                    float fG = ksVar.g.g() - ksVar.l();
                    ((s0f) yr9Var.B0().b).C(0.0f, fG);
                    try {
                        f = -0.0f;
                        try {
                            yr9.o0(yr9Var, j2, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fX0)) & 4294967295L), 0.0f, null, null, 122);
                            ((s0f) yr9Var.B0().b).C(0.0f, fX0);
                            try {
                                try {
                                    yr9.K(yr9Var, ofj.M(iz4.j(new vz4(j2), new vz4(vz4.c(j2, 0.0f))), 0.0f, fX1, 10), 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fX1)) & 4294967295L), 0.0f, null, 122);
                                    ((s0f) yr9Var.B0().b).C(-0.0f, -fX0);
                                    ((s0f) yr9Var.B0().b).C(-0.0f, -fG);
                                } catch (Throwable th) {
                                    th = th;
                                    yr9Var = yr9Var;
                                    ((s0f) yr9Var.B0().b).C(-0.0f, -fX0);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            ((s0f) yr9Var.B0().b).C(f, -fG);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        f = -0.0f;
                    }
                }
                return Unit.a;
            default:
                eny enyVar = (eny) obj2;
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                if (enyVar != null) {
                    tel telVar = enyVar.b;
                    int i = telVar.f;
                    for (int i2 = 0; i2 < i; i2++) {
                        float fG2 = enyVar.g(i2);
                        float fB2 = telVar.b(i2);
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & 4294967295L);
                        long jFloatToRawIntBits4 = Float.floatToRawIntBits(fG2);
                        long jFloatToRawIntBits5 = ((long) Float.floatToRawIntBits(fB2)) & 4294967295L;
                        yr9.O0(yr9Var2, this.d, jFloatToRawIntBits3, jFloatToRawIntBits5 | (jFloatToRawIntBits4 << 32), this.c, 0, null, 496);
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ z7l(ks ksVar, float f, long j) {
        this.e = ksVar;
        this.c = f;
        this.d = j;
    }

    public /* synthetic */ z7l(eny enyVar, long j, float f) {
        this.e = enyVar;
        this.d = j;
        this.c = f;
    }
}
