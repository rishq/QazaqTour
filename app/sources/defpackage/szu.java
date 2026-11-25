package defpackage;

import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class szu {
    public final /* synthetic */ uzu a;

    public szu(uzu uzuVar) {
        this.a = uzuVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:108:0x0200  */
    /* JADX WARN: Code duplicated, block: B:110:0x0208  */
    /* JADX WARN: Code duplicated, block: B:111:0x020c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0218  */
    /* JADX WARN: Code duplicated, block: B:116:0x021d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0225  */
    /* JADX WARN: Code duplicated, block: B:119:0x0229  */
    /* JADX WARN: Code duplicated, block: B:121:0x022c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x0232  */
    /* JADX WARN: Code duplicated, block: B:127:0x023a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0262  */
    /* JADX WARN: Code duplicated, block: B:143:0x027d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0283  */
    /* JADX WARN: Code duplicated, block: B:150:0x0291  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02db  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135 A[PHI: r8
  0x0135: PHI (r8v7 float) = (r8v6 float), (r8v10 float) binds: [B:78:0x015f, B:67:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0138  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final long a(int i, long j) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fG;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jH;
        long jH2;
        boolean z;
        boolean zM;
        boolean z2;
        EdgeEffect edgeEffectF;
        float fIntBitsToFloat3;
        EdgeEffect edgeEffectI;
        float fIntBitsToFloat4;
        EdgeEffect edgeEffectH;
        float fIntBitsToFloat5;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        uzu uzuVar = this.a;
        uzuVar.j = i;
        t51 t51Var = uzuVar.b;
        if (t51Var == null || !(uzuVar.a.d() || uzuVar.a.c())) {
            return uzuVar.c(uzuVar.k, j, i);
        }
        byte b = uzuVar.j;
        kiu kiuVar = uzuVar.m;
        ay9 ay9Var = t51Var.c;
        if (bhw.f(t51Var.g)) {
            return ((z1o) kiuVar.invoke(new z1o(j))).a;
        }
        if (!t51Var.f) {
            if (ay9Var.n()) {
                t51Var.f(0L);
            }
            if (ay9Var.p()) {
                t51Var.g(0L);
            }
            if (ay9Var.s()) {
                t51Var.h(0L);
            }
            if (ay9Var.l()) {
                t51Var.e(0L);
            }
            t51Var.f = true;
        }
        int i5 = n71.a;
        float f = aij.y(b, 2) ? 4.0f : 1.0f;
        long j3 = z1o.j(j, f);
        int i6 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i6) != 0.0f) {
            if (!ay9Var.s() || Float.intBitsToFloat(i6) >= 0.0f) {
                j2 = 4294967295L;
                if (ay9Var.l() && Float.intBitsToFloat(i6) > 0.0f) {
                    float fE = t51Var.e(j3);
                    if (!ay9Var.l()) {
                        ay9Var.f().finish();
                    }
                    fIntBitsToFloat = fE == Float.intBitsToFloat((int) (j3 & 4294967295L)) ? Float.intBitsToFloat(i6) : fE / f;
                }
            } else {
                float fH = t51Var.h(j3);
                if (!ay9Var.s()) {
                    ay9Var.i().finish();
                }
                j2 = 4294967295L;
                fIntBitsToFloat = fH == Float.intBitsToFloat((int) (j3 & 4294967295L)) ? Float.intBitsToFloat(i6) : fH / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!ay9Var.n() && Float.intBitsToFloat(i2) < 0.0f) {
                fG = t51Var.f(j3);
                if (!ay9Var.n()) {
                    ay9Var.g().finish();
                }
                if (fG == Float.intBitsToFloat((int) (j3 >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fG / f;
                }
            } else if (ay9Var.p() || Float.intBitsToFloat(i2) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fG = t51Var.g(j3);
                if (!ay9Var.p()) {
                    ay9Var.h().finish();
                }
                if (fG == Float.intBitsToFloat((int) (j3 >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fG / f;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
            if (!z1o.d(jFloatToRawIntBits, 0L)) {
                t51Var.d();
            }
            jH = z1o.h(j, jFloatToRawIntBits);
            long j4 = ((z1o) kiuVar.invoke(new z1o(jH))).a;
            jH2 = z1o.h(jH, j4);
            if ((Float.intBitsToFloat((int) (jH >> 32)) == 0.0f || Float.intBitsToFloat((int) (jH & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j4 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j4 & j2)) != 0.0f) && (ay9Var.n() || ay9Var.s() || ay9Var.p() || ay9Var.l()))) {
                t51Var.a();
            }
            if (aij.y(b, 1)) {
                i3 = (int) (jH2 >> 32);
                if (Float.intBitsToFloat(i3) > 0.5f) {
                    t51Var.f(jH2);
                } else {
                    if (Float.intBitsToFloat(i3) < -0.5f) {
                        t51Var.g(jH2);
                    } else {
                        z3 = false;
                    }
                    i4 = (int) (jH2 & j2);
                    if (Float.intBitsToFloat(i4) > 0.5f) {
                        t51Var.h(jH2);
                    } else {
                        if (Float.intBitsToFloat(i4) < -0.5f) {
                            t51Var.e(jH2);
                        } else {
                            z4 = false;
                        }
                        if (!z3 || z4) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z = true;
                }
                z3 = true;
                i4 = (int) (jH2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    t51Var.h(jH2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        t51Var.e(jH2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!z1o.d(jH, 0L)) {
                if (ay9Var.m() || Float.intBitsToFloat(i2) >= 0.0f) {
                    zM = false;
                } else {
                    EdgeEffect edgeEffectG = ay9Var.g();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    if (edgeEffectG instanceof c1f) {
                        ((c1f) edgeEffectG).a(fIntBitsToFloat6);
                    } else {
                        edgeEffectG.onRelease();
                    }
                    zM = ay9Var.m();
                }
                if (ay9Var.o() && Float.intBitsToFloat(i2) > 0.0f) {
                    edgeEffectH = ay9Var.h();
                    fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                    if (edgeEffectH instanceof c1f) {
                        ((c1f) edgeEffectH).a(fIntBitsToFloat5);
                    } else {
                        edgeEffectH.onRelease();
                    }
                    if (!zM || ay9Var.o()) {
                        zM = true;
                    } else {
                        zM = false;
                    }
                }
                if (ay9Var.r() && Float.intBitsToFloat(i6) < 0.0f) {
                    edgeEffectI = ay9Var.i();
                    fIntBitsToFloat4 = Float.intBitsToFloat(i6);
                    if (edgeEffectI instanceof c1f) {
                        ((c1f) edgeEffectI).a(fIntBitsToFloat4);
                    } else {
                        edgeEffectI.onRelease();
                    }
                    if (!zM || ay9Var.r()) {
                        zM = true;
                    } else {
                        zM = false;
                    }
                }
                if (ay9Var.k() && Float.intBitsToFloat(i6) > 0.0f) {
                    edgeEffectF = ay9Var.f();
                    fIntBitsToFloat3 = Float.intBitsToFloat(i6);
                    if (edgeEffectF instanceof c1f) {
                        ((c1f) edgeEffectF).a(fIntBitsToFloat3);
                    } else {
                        edgeEffectF.onRelease();
                    }
                    if (!zM || ay9Var.k()) {
                        zM = true;
                    } else {
                        zM = false;
                    }
                }
                if (!zM || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2;
            }
            if (z) {
                t51Var.d();
            }
            return z1o.i(jFloatToRawIntBits, j4);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!ay9Var.n()) {
            if (ay9Var.p()) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (ay9Var.p()) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        if (!z1o.d(jFloatToRawIntBits, 0L)) {
            t51Var.d();
        }
        jH = z1o.h(j, jFloatToRawIntBits);
        long j5 = ((z1o) kiuVar.invoke(new z1o(jH))).a;
        jH2 = z1o.h(jH, j5);
        if (Float.intBitsToFloat((int) (jH >> 32)) == 0.0f) {
            t51Var.a();
        } else {
            t51Var.a();
        }
        if (aij.y(b, 1)) {
            i3 = (int) (jH2 >> 32);
            if (Float.intBitsToFloat(i3) > 0.5f) {
                t51Var.f(jH2);
            } else {
                if (Float.intBitsToFloat(i3) < -0.5f) {
                    t51Var.g(jH2);
                } else {
                    z3 = false;
                }
                i4 = (int) (jH2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    t51Var.h(jH2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        t51Var.e(jH2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            i4 = (int) (jH2 & j2);
            if (Float.intBitsToFloat(i4) > 0.5f) {
                t51Var.h(jH2);
            } else {
                if (Float.intBitsToFloat(i4) < -0.5f) {
                    t51Var.e(jH2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!z1o.d(jH, 0L)) {
            if (ay9Var.m()) {
                zM = false;
            } else {
                zM = false;
            }
            if (ay9Var.o()) {
                edgeEffectH = ay9Var.h();
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                if (edgeEffectH instanceof c1f) {
                    ((c1f) edgeEffectH).a(fIntBitsToFloat5);
                } else {
                    edgeEffectH.onRelease();
                }
                if (zM) {
                    zM = true;
                } else {
                    zM = true;
                }
            }
            if (ay9Var.r()) {
                edgeEffectI = ay9Var.i();
                fIntBitsToFloat4 = Float.intBitsToFloat(i6);
                if (edgeEffectI instanceof c1f) {
                    ((c1f) edgeEffectI).a(fIntBitsToFloat4);
                } else {
                    edgeEffectI.onRelease();
                }
                if (zM) {
                    zM = true;
                } else {
                    zM = true;
                }
            }
            if (ay9Var.k()) {
                edgeEffectF = ay9Var.f();
                fIntBitsToFloat3 = Float.intBitsToFloat(i6);
                if (edgeEffectF instanceof c1f) {
                    ((c1f) edgeEffectF).a(fIntBitsToFloat3);
                } else {
                    edgeEffectF.onRelease();
                }
                if (zM) {
                    zM = true;
                } else {
                    zM = true;
                }
            }
            if (zM) {
                z2 = true;
            } else {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            t51Var.d();
        }
        return z1o.i(jFloatToRawIntBits, j5);
    }
}
