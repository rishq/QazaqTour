package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f51 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f51(tfg tfgVar, Function1 function1, float f) {
        this.b = (byte) 3;
        this.d = tfgVar;
        this.e = function1;
        this.c = f;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x016c  */
    /* JADX WARN: Code duplicated, block: B:31:0x016e A[PHI: r2
  0x016e: PHI (r2v19 float) = (r2v18 float), (r2v26 float) binds: [B:35:0x0184, B:29:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue;
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 3;
        float f = 0.0f;
        byte b4 = 1;
        Object obj2 = this.e;
        final float f2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                l61 l61Var = (l61) obj3;
                ee3 ee3Var = (ee3) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                rt60 rt60Var = dvhVar.b.c;
                long jO = rt60Var.o();
                rt60Var.k().q();
                try {
                    s0f s0fVar = (s0f) rt60Var.b;
                    s0fVar.C(f2, 0.0f);
                    s0fVar.z(0L, 45.0f);
                    yr9.j0(dvhVar, l61Var, 0L, 0.0f, ee3Var, 46);
                    return Unit.a;
                } finally {
                    u.D(rt60Var, jO);
                }
            case 1:
                w5x w5xVar = (w5x) obj3;
                w5x w5xVar2 = (w5x) obj2;
                dvh dvhVar2 = (dvh) obj;
                dvhVar2.getClass();
                dvhVar2.a();
                float fX0 = dvhVar2.x0(f2) / Float.intBitsToFloat((int) (dvhVar2.b.e() >> 32));
                if (fX0 > 0.5f) {
                    fX0 = 0.5f;
                }
                Float fValueOf = Float.valueOf(0.0f);
                long j = vz4.b;
                yr9.K(dvhVar2, ofj.C(new Pair[]{new Pair(fValueOf, new vz4(vz4.c(j, 1.0f - ((Number) w5xVar.getValue()).floatValue()))), new Pair(Float.valueOf(fX0), new vz4(j)), new Pair(Float.valueOf(1.0f - fX0), new vz4(j)), new Pair(Float.valueOf(1.0f), new vz4(vz4.c(j, 1.0f - ((Number) w5xVar2.getValue()).floatValue())))}), 0L, 0L, 0.0f, null, 62);
                return Unit.a;
            case 2:
                bls blsVar = (bls) obj3;
                u0i u0iVar = (u0i) obj2;
                se1 se1Var = (se1) obj;
                if (f2 > 0.0f) {
                    fFloatValue = ((Number) ((nqw) se1Var.e).getValue()).floatValue();
                    if (fFloatValue > f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                } else if (f2 < 0.0f) {
                    fFloatValue = ((Number) ((nqw) se1Var.e).getValue()).floatValue();
                    if (fFloatValue < f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                }
                float f3 = f - blsVar.b;
                if (f3 != u0iVar.a(f3) || f != ((Number) ((nqw) se1Var.e).getValue()).floatValue()) {
                    se1Var.a();
                }
                blsVar.b += f3;
                return Unit.a;
            case 3:
                tfg tfgVar = (tfg) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 23), new gh5(true, 802480018, new oho(tfgVar, (Function1) obj2, f2)));
                return Unit.a;
            case 4:
                irq irqVar = (irq) obj3;
                ypq ypqVar = (ypq) obj2;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                List list = irqVar.a;
                m0iVar2.f(list.size(), new z5(new v3q((byte) 14), list, (byte) 27), new dlp(list, (byte) 4), new gh5(true, 802480018, new oho(list, f2, ypqVar, b3)));
                hrq hrqVar = irqVar.c;
                if (hrqVar != null) {
                    m0i.e(m0iVar2, "overflow", null, new gh5(true, -353684902, new iy6(f2, hrqVar, ypqVar, b3)), 2);
                }
                return Unit.a;
            case 5:
                ge10 ge10Var = (ge10) obj3;
                Function1 function1 = (Function1) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j2 = ge10Var.b;
                if (j2 == Long.MIN_VALUE) {
                    ge10Var.b = jLongValue;
                    j2 = jLongValue;
                }
                float f4 = ge10Var.e;
                we1 we1Var = new we1(f4);
                we1 we1Var2 = ge10.f;
                long jC = f2 == 0.0f ? ge10Var.a.c(new we1(f4), we1Var2, ge10Var.c) : gmk.c((jLongValue - j2) / f2);
                float f5 = ((we1) ge10Var.a.u(jC, we1Var, we1Var2, ge10Var.c)).a;
                ge10Var.c = (we1) ge10Var.a.o(jC, we1Var, we1Var2, ge10Var.c);
                ge10Var.b = jLongValue;
                float f6 = ge10Var.e - f5;
                ge10Var.e = f5;
                function1.invoke(Float.valueOf(f6));
                return Unit.a;
            default:
                ej10 ej10Var = (ej10) obj3;
                Function1 function2 = (Function1) obj2;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                tfg tfgVar2 = ej10Var.c;
                m0iVar3.f(tfgVar2.b.size(), null, new dlp(tfgVar2, (byte) 19), new gh5(true, 802480018, new oho(tfgVar2, f2, function2, b4)));
                Pair pair = ej10Var.d;
                if (pair != null) {
                    final vl10 vl10Var = (vl10) pair.b;
                    tfg tfgVar3 = (tfg) pair.c;
                    m0i.i(m0iVar3, null, new gh5(true, -1859770338, new a4e() { // from class: fl10
                        @Override // defpackage.a4e
                        public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                            ((Integer) obj5).getClass();
                            rk5 rk5Var = (rk5) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            ((exh) obj4).getClass();
                            wce wceVar = (wce) rk5Var;
                            if (wceVar.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                                vl10 vl10Var2 = vl10Var;
                                szi.y(vl10Var2, f2, szr.K(1028891790, wceVar, new xj00(vl10Var2, (byte) 7)), wceVar, 384);
                            } else {
                                wceVar.w0();
                            }
                            return Unit.a;
                        }
                    }), 3);
                    m0iVar3.f(tfgVar3.b.size(), null, new dlp(tfgVar3, (byte) 20), new gh5(true, 802480018, new oho(tfgVar3, f2, function2, b2)));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ f51(float f, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = f;
        this.d = obj;
        this.e = obj2;
    }

    public /* synthetic */ f51(Object obj, float f, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
        this.e = obj2;
    }
}
