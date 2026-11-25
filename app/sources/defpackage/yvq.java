package defpackage;

import android.view.ViewStructure;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yvq extends unh implements a4e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yvq(Object obj, byte b) {
        super(4);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                ((ViewStructure) obj5).setDimens(iIntValue, iIntValue2, 0, 0, ((Number) obj3).intValue() - iIntValue, ((Number) obj4).intValue() - iIntValue2);
                return Unit.a;
            default:
                final z2s z2sVar = (z2s) obj5;
                final float fFloatValue = ((Number) obj).floatValue();
                final long j = ((z1o) obj2).a;
                ((Number) obj3).floatValue();
                final long j2 = ((z1o) obj4).a;
                if (((j & 9223372034707292159L) == 9205357640488583168L || !hzg.E(j) || Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || (9223372034707292159L & j2) == 9205357640488583168L || !hzg.E(j2)) ? false : true) {
                    final qke qkeVarC = z2sVar.c();
                    if (qkeVarC != null) {
                        ((nqw) z2sVar.j).setValue(new rke() { // from class: x2s
                            @Override // defpackage.rke
                            public final qke a(ske skeVar) {
                                long j3 = skeVar.b;
                                qke qkeVar = qkeVarC;
                                float f = qkeVar.b;
                                pi6 pi6Var = new pi6(j3, f);
                                long jA = pi6Var.a();
                                float fA = fuu.a(jA);
                                boolean zIsInfinite = Float.isInfinite(fA);
                                z2s z2sVar2 = z2sVar;
                                if (!zIsInfinite && !Float.isNaN(fA) && fA >= 0.0f) {
                                    float fB = fuu.b(jA);
                                    if (!Float.isInfinite(fB) && !Float.isNaN(fB) && fB >= 0.0f) {
                                        float f2 = fFloatValue;
                                        boolean z = f2 < 1.0f;
                                        boolean z2 = f2 > 1.0f;
                                        hf30 hf30Var = z2sVar2.i().b;
                                        boolean z3 = cb60.D(fuu.c(j3, Math.max(hf30Var.a, hf30Var.a(j3)) / cb60.D(j3))) - cb60.D(pi6Var.a()) < 0.001f;
                                        boolean z4 = cb60.D(pi6Var.a()) - cb60.D(fuu.c(j3, z2sVar2.i().b.a(j3) / cb60.D(j3))) < 0.001f;
                                        z2sVar2.i().getClass();
                                        if (z2 && z3) {
                                            f2 = (f2 / 250.0f) + 1.0f;
                                        } else if (z && z4) {
                                            f2 = 1.0f - (f2 / 250.0f);
                                        }
                                        pi6 pi6Var2 = new pi6(j3, f * f2);
                                        z2sVar2.i().getClass();
                                        if (z4 || z3) {
                                            hf30 hf30Var2 = z2sVar2.i().b;
                                            long j4 = pi6Var2.a;
                                            pi6Var2 = new pi6(j4, ixr.c(pi6Var2.b, (1.0f - 0.1f) * (hf30Var2.a(j4) / cb60.D(j4)), (1.0f + 0.4f) * (Math.max(hf30Var2.a, hf30Var2.a(j4)) / cb60.D(j4))));
                                        }
                                        pi6 pi6Var3 = pi6Var2;
                                        long jA2 = pi6Var3.a();
                                        float fA2 = fuu.a(jA2);
                                        if (!Float.isInfinite(fA2) && !Float.isNaN(fA2) && fA2 >= 0.0f) {
                                            float fB2 = fuu.b(jA2);
                                            if (!Float.isInfinite(fB2) && !Float.isNaN(fB2) && fB2 >= 0.0f && Math.min(fuu.a(jA2), fuu.b(jA2)) > 0.0f) {
                                                long j5 = skeVar.c;
                                                long j6 = qkeVar.a;
                                                if (hzg.E(z1o.i(j5, j6))) {
                                                    long j7 = j2;
                                                    return new qke(pi6Var3.b, z2sVar2.f(new zg6(j5, z1o.h(((z1o) new w2s(j7, pi6Var, pi6Var3, j, z2sVar2).invoke(new z1o(z1o.i(j5, j6)))).a, j5)), pi6Var3, skeVar).b, j7);
                                                }
                                                k530.d("Can't center around an infinite offset ".concat(z2sVar2.g(new Pair[0])));
                                                return null;
                                            }
                                        }
                                        i1f.v("New zoom is invalid/infinite = ", pi6Var3, ". ", z2sVar2.g(new Pair("zoomDelta", Float.valueOf(f2))));
                                        return null;
                                    }
                                }
                                fzq fzqVar = z2s.o;
                                k530.d("Old zoom is invalid/infinite. ".concat(z2sVar2.g(new Pair[0])));
                                return null;
                            }
                        });
                    }
                    return Unit.a;
                }
                String strK = z1o.k(j);
                String strK2 = z1o.k(j2);
                String strG = z2sVar.g(new Pair[0]);
                StringBuilder sb = new StringBuilder("Can't transform with zoomDelta=");
                sb.append(fFloatValue);
                sb.append(", panDelta=");
                sb.append(strK);
                sb.append(", centroid=");
                k530.d(u.q(sb, strK2, ". ", strG));
                return null;
        }
    }
}
