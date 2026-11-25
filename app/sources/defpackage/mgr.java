package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mgr {
    public static final uz6 a;

    static {
        new uz6(0.2f, 0.0f, 0.8f, 1.0f);
        new uz6(0.4f, 0.0f, 1.0f, 1.0f);
        new uz6(0.0f, 0.0f, 0.65f, 1.0f);
        new uz6(0.1f, 0.0f, 0.45f, 1.0f);
        a = new uz6(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public static final void a(final float f, final o7l o7lVar, final long j, final float f2, long j2, rk5 rk5Var, final int i) {
        final long j3;
        long j4;
        int i2;
        final long j5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1746618448);
        int i3 = i | (wceVar.e(f) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.g(j) ? 256 : 128) | 90112;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                j4 = vz4.i;
                i2 = i3 & (-458753);
            } else {
                wceVar.w0();
                i2 = i3 & (-458753);
                j4 = j2;
            }
            wceVar.x();
            float f3 = f < 0.0f ? 0.0f : f;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            final tdx tdxVar = new tdx(((j39) wceVar.n(lm5.h)).x0(f2), 0.0f, 0, 0, null, 26);
            Float fValueOf = Float.valueOf(f3);
            if (Float.isNaN(f3)) {
                fValueOf = null;
            }
            o7l o7lVarN = phw.n(yhv.c(o7lVar, true, new ugr(fValueOf != null ? fValueOf.floatValue() : 0.0f, new or4(0.0f, 1.0f), 0)), 40.0f);
            boolean zE = wceVar.e(f3) | wceVar.j(tdxVar) | ((((i2 & 896) ^ 384) > 256 && wceVar.g(j)) || (i2 & 384) == 256);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                final float f4 = f3;
                j5 = j4;
                Function1 function1 = new Function1() { // from class: hgr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        float f5 = 360.0f * f4;
                        long j6 = j5;
                        tdx tdxVar2 = tdxVar;
                        mgr.d(yr9Var, 0.0f, 360.0f, j6, tdxVar2);
                        mgr.d(yr9Var, 270.0f, f5, j, tdxVar2);
                        return Unit.a;
                    }
                };
                wceVar.R0(function1);
                objO0 = function1;
            } else {
                j5 = j4;
            }
            o41.a(0, wceVar, o7lVarN, (Function1) objO0);
            j3 = j5;
        } else {
            wceVar.w0();
            j3 = j2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(f, o7lVar, j, f2, j3, i) { // from class: jgr
                public final /* synthetic */ float b;
                public final /* synthetic */ o7l c;
                public final /* synthetic */ long d;
                public final /* synthetic */ float e;
                public final /* synthetic */ long f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(3073);
                    mgr.a(this.b, this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0129  */
    /* JADX WARN: Code duplicated, block: B:49:0x0180  */
    /* JADX WARN: Code duplicated, block: B:50:0x0182  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void b(final o7l o7lVar, final long j, float f, long j2, int i, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        float f2;
        int i5;
        boolean z;
        final long j3;
        final int i6;
        final float f3;
        f6s f6sVarE;
        int i7;
        int i8;
        long j4;
        int i9;
        float f4;
        final tdx tdxVar;
        final ekg ekgVarI;
        final ekg ekgVarH;
        Object objO0;
        pk5 pk5Var;
        final ekg ekgVarH2;
        Object objO1;
        final ekg ekgVarH3;
        boolean z2;
        boolean z3;
        Object objO2;
        final float f5;
        int i10;
        final long j5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1119119072);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i4 | (wceVar.g(j) ? 32 : 16);
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                f2 = f;
                i11 |= wceVar.e(f2) ? 256 : 128;
            }
            i5 = i11 | 11264;
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if (i12 != 0) {
                        f2 = 4.0f;
                    }
                    i7 = i5 & (-57345);
                    i8 = 2;
                    j4 = vz4.i;
                } else {
                    wceVar.w0();
                    i7 = i5 & (-57345);
                    j4 = j2;
                    i8 = i;
                }
                i9 = i7;
                f4 = f2;
                wceVar.x();
                tdxVar = new tdx(((j39) wceVar.n(lm5.h)).x0(f4), 0.0f, i8, 0, null, 26);
                gkg gkgVarU = yg8.U(null, wceVar, 1);
                o210 o210Var = szr.f;
                lr6 lr6Var = wx9.d;
                ekgVarI = yg8.i(gkgVarU, 0, 5, o210Var, uq50.M(uq50.o0(6660, 0, lr6Var, 2), null, 6), null, wceVar, 33208, 16);
                wceVar = wceVar;
                ekgVarH = yg8.h(gkgVarU, 0.0f, 286.0f, uq50.M(uq50.o0(1332, 0, lr6Var, 2), null, 6), null, wceVar, 4536, 8);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new exq((byte) 19);
                    wceVar.R0(objO0);
                }
                ekgVarH2 = yg8.h(gkgVarU, 0.0f, 290.0f, uq50.M(uq50.N((Function1) objO0), null, 6), null, wceVar, 4536, 8);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new exq((byte) 20);
                    wceVar.R0(objO1);
                }
                ekgVarH3 = yg8.h(gkgVarU, 0.0f, 290.0f, uq50.M(uq50.N((Function1) objO1), null, 6), null, wceVar, 4536, 8);
                o7l o7lVarN = phw.n(yhv.c(o7lVar, true, new exq((byte) 21)), 40.0f);
                boolean zJ = wceVar.j(tdxVar) | wceVar.h(ekgVarI) | wceVar.h(ekgVarH2) | wceVar.h(ekgVarH3) | wceVar.h(ekgVarH);
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zJ | ((((i9 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.g(j)) || (i9 & 48) == 32);
                objO2 = wceVar.o0();
                if (!z3 || objO2 == pk5Var) {
                    f5 = f4;
                    i10 = 0;
                    j5 = j4;
                    Function1 function1 = new Function1() { // from class: lgr
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            yr9 yr9Var = (yr9) obj;
                            long j6 = j5;
                            tdx tdxVar2 = tdxVar;
                            mgr.d(yr9Var, 0.0f, 360.0f, j6, tdxVar2);
                            float fIntValue = (((Number) ekgVarI.getValue()).intValue() * 216.0f) % 360.0f;
                            float fFloatValue = ((Number) ekgVarH2.getValue()).floatValue();
                            w5x w5xVar = ekgVarH3;
                            mgr.d(yr9Var, ((Number) w5xVar.getValue()).floatValue() + ((Number) ekgVarH.getValue()).floatValue() + (fIntValue - 90.0f) + (tdxVar2.i == 0 ? 0.0f : ((f5 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) w5xVar.getValue()).floatValue()), 0.1f), j, tdxVar2);
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function1);
                    objO2 = function1;
                } else {
                    f5 = f4;
                    j5 = j4;
                    i10 = 0;
                }
                o41.a(i10, wceVar, o7lVarN, (Function1) objO2);
                f3 = f5;
                j3 = j5;
                i6 = i8;
            } else {
                wceVar.w0();
                j3 = j2;
                i6 = i;
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: igr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        mgr.b(o7lVar, j, f3, j3, i6, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i11 |= 384;
        f2 = f;
        i5 = i11 | 11264;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i5 & 1, z)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    f2 = 4.0f;
                }
                i7 = i5 & (-57345);
                i8 = 2;
                j4 = vz4.i;
            } else {
                if (i12 != 0) {
                    f2 = 4.0f;
                }
                i7 = i5 & (-57345);
                i8 = 2;
                j4 = vz4.i;
            }
            i9 = i7;
            f4 = f2;
            wceVar.x();
            tdxVar = new tdx(((j39) wceVar.n(lm5.h)).x0(f4), 0.0f, i8, 0, null, 26);
            gkg gkgVarU2 = yg8.U(null, wceVar, 1);
            o210 o210Var2 = szr.f;
            lr6 lr6Var2 = wx9.d;
            ekgVarI = yg8.i(gkgVarU2, 0, 5, o210Var2, uq50.M(uq50.o0(6660, 0, lr6Var2, 2), null, 6), null, wceVar, 33208, 16);
            wceVar = wceVar;
            ekgVarH = yg8.h(gkgVarU2, 0.0f, 286.0f, uq50.M(uq50.o0(1332, 0, lr6Var2, 2), null, 6), null, wceVar, 4536, 8);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new exq((byte) 19);
                wceVar.R0(objO0);
            }
            ekgVarH2 = yg8.h(gkgVarU2, 0.0f, 290.0f, uq50.M(uq50.N((Function1) objO0), null, 6), null, wceVar, 4536, 8);
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new exq((byte) 20);
                wceVar.R0(objO1);
            }
            ekgVarH3 = yg8.h(gkgVarU2, 0.0f, 290.0f, uq50.M(uq50.N((Function1) objO1), null, 6), null, wceVar, 4536, 8);
            o7l o7lVarN2 = phw.n(yhv.c(o7lVar, true, new exq((byte) 21)), 40.0f);
            boolean zJ2 = wceVar.j(tdxVar) | wceVar.h(ekgVarI) | wceVar.h(ekgVarH2) | wceVar.h(ekgVarH3) | wceVar.h(ekgVarH);
            if ((i9 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zJ2 | ((((i9 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.g(j)) || (i9 & 48) == 32);
            objO2 = wceVar.o0();
            if (z3) {
                f5 = f4;
                i10 = 0;
                j5 = j4;
                Function1 function2 = new Function1() { // from class: lgr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        long j6 = j5;
                        tdx tdxVar2 = tdxVar;
                        mgr.d(yr9Var, 0.0f, 360.0f, j6, tdxVar2);
                        float fIntValue = (((Number) ekgVarI.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) ekgVarH2.getValue()).floatValue();
                        w5x w5xVar = ekgVarH3;
                        mgr.d(yr9Var, ((Number) w5xVar.getValue()).floatValue() + ((Number) ekgVarH.getValue()).floatValue() + (fIntValue - 90.0f) + (tdxVar2.i == 0 ? 0.0f : ((f5 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) w5xVar.getValue()).floatValue()), 0.1f), j, tdxVar2);
                        return Unit.a;
                    }
                };
                wceVar.R0(function2);
                objO2 = function2;
            } else {
                f5 = f4;
                i10 = 0;
                j5 = j4;
                Function1 function3 = new Function1() { // from class: lgr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        long j6 = j5;
                        tdx tdxVar2 = tdxVar;
                        mgr.d(yr9Var, 0.0f, 360.0f, j6, tdxVar2);
                        float fIntValue = (((Number) ekgVarI.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) ekgVarH2.getValue()).floatValue();
                        w5x w5xVar = ekgVarH3;
                        mgr.d(yr9Var, ((Number) w5xVar.getValue()).floatValue() + ((Number) ekgVarH.getValue()).floatValue() + (fIntValue - 90.0f) + (tdxVar2.i == 0 ? 0.0f : ((f5 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) w5xVar.getValue()).floatValue()), 0.1f), j, tdxVar2);
                        return Unit.a;
                    }
                };
                wceVar.R0(function3);
                objO2 = function3;
            }
            o41.a(i10, wceVar, o7lVarN2, (Function1) objO2);
            f3 = f5;
            j3 = j5;
            i6 = i8;
        } else {
            wceVar.w0();
            j3 = j2;
            i6 = i;
            f3 = f2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: igr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mgr.b(o7lVar, j, f3, j3, i6, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final float f, final o7l o7lVar, final long j, final long j2, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-531984864);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.g(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            int i3 = i2 & (-57345);
            wceVar.x();
            float f2 = f < 0.0f ? 0.0f : f;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            o7l o7lVarH0 = ut3.H0(yhv.c(vbh.S(o7lVar, new o1r(b)), true, new exq((byte) 18)), 0.0f, 10.0f, 1);
            Float fValueOf = Float.valueOf(f2);
            if (Float.isNaN(f2)) {
                fValueOf = null;
            }
            o7l o7lVarO = phw.o(yhv.c(o7lVarH0, true, new ugr(fValueOf != null ? fValueOf.floatValue() : 0.0f, new or4(0.0f, 1.0f), 0)), 240.0f, 4.0f);
            boolean z = ((((((i3 & 7168) ^ 3072) <= 2048 || !wceVar.g(j2)) && (i3 & 3072) != 2048) ? (char) 0 : (char) 1) | (wceVar.f(0) ? 1 : 0) ? 1 : 0) | (wceVar.e(f2) ? 1 : 0);
            if ((((i3 & 896) ^ 384) <= 256 || !wceVar.g(j)) && (i3 & 384) != 256) {
                b = 0;
            }
            boolean z2 = z | b;
            Object objO0 = wceVar.o0();
            if (z2 != 0 || objO0 == qk5.a) {
                nk4 nk4Var = new nk4(j2, f2, j, (byte) 3);
                wceVar.R0(nk4Var);
                objO0 = nk4Var;
            }
            o41.a(0, wceVar, o7lVarO, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: kgr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mgr.c(f, o7lVar, j, j2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(yr9 yr9Var, float f, float f2, long j, tdx tdxVar) {
        float f3 = tdxVar.g / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - (2.0f * f3);
        yr9.g0(yr9Var, j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, tdxVar, 832);
    }

    public static final void e(yr9 yr9Var, float f, long j, float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / 2.0f;
        boolean z = yr9Var.getLayoutDirection() == huh.Ltr;
        float f3 = (z ? 0.0f : 1.0f - f) * fIntBitsToFloat;
        yr9.O0(yr9Var, j, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits((z ? f : 1.0f) * fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), f2, 0, null, 496);
    }
}
