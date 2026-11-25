package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cpk {
    public static final float a;

    static {
        y29 y29Var = y29.a;
        a = y29.I + 60.0f;
    }

    public static final void a(final ufx ufxVar, final float f, final float f2, rk5 rk5Var, final int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1787546348);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ufxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.e(f2) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            long j = ufxVar.a(wceVar, (i2 >> 3) & 14).a;
            long jC = vz4.c(j, 0.0f);
            o7l o7lVarB = fk3Var.b(l7l.b);
            boolean zG = ((i2 & 896) == 256) | wceVar.g(jC) | ((i2 & 7168) == 2048) | wceVar.g(j);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                g90 g90Var = new g90(f, jC, f2, j);
                wceVar.R0(g90Var);
                objO0 = g90Var;
            }
            rj3.a(yg8.x(o7lVarB, (Function1) objO0), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: bpk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    cpk.a(ufxVar, f, f2, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x011a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void b(o7l o7lVar, ufx ufxVar, float f, float f2, y3e y3eVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        ufx ufxVar2;
        int i4;
        int i5;
        y3e y3eVar2;
        int i6;
        y3e y3eVar3;
        boolean z;
        float f3;
        float f4;
        o7l o7lVar3;
        ufx ufxVar3;
        y3e y3eVar4;
        y3e y3eVar5;
        f6s f6sVarE;
        float f5;
        int i7;
        y3e y3eVar6;
        vuh vuhVar;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1623960881);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else if ((i & 6) == 0) {
            o7lVar2 = o7lVar;
            i3 = (wceVar.h(o7lVar2) ? 4 : 2) | i;
        } else {
            o7lVar2 = o7lVar;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                ufxVar2 = ufxVar;
                i3 |= wceVar.h(ufxVar2) ? 32 : 16;
            }
            i4 = i3 | 384;
            if ((i & 3072) == 0) {
                i4 = i3 | 1408;
            }
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                    y3eVar3 = y3eVar2;
                }
                if ((196608 & i) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    wceVar.y0();
                    if ((i & 1) != 0 || wceVar.R()) {
                        if (i9 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i10 != 0) {
                            ufxVar3 = null;
                        } else {
                            ufxVar3 = ufxVar2;
                        }
                        f5 = a;
                        f4 = f5 / 2.0f;
                        i7 = i4 & (-7169);
                        y3eVar6 = y3eVar3;
                        if (i5 != 0) {
                            y3eVar6 = cm60.c;
                        }
                    } else {
                        wceVar.w0();
                        f4 = f2;
                        i7 = i4 & (-7169);
                        o7lVar3 = o7lVar2;
                        ufxVar3 = ufxVar2;
                        f5 = f;
                        y3eVar6 = y3eVar3;
                    }
                    wceVar.x();
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVar3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    gh5Var.invoke(wceVar, Integer.valueOf((i7 >> 15) & 14));
                    if (ufxVar3 == null) {
                        wceVar.F0(-469165467);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-469165466);
                        a(ufxVar3, f5, f4, wceVar, (i7 & 896) | 6);
                        wceVar.w(false);
                    }
                    y3eVar6.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i7 >> 9) & SyslogConstants.LOG_ALERT)));
                    wceVar.w(true);
                    f3 = f5;
                    y3eVar4 = y3eVar6;
                } else {
                    wceVar.w0();
                    f3 = f;
                    f4 = f2;
                    o7lVar3 = o7lVar2;
                    ufxVar3 = ufxVar2;
                    y3eVar4 = y3eVar3;
                }
                y3eVar5 = y3eVar4;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new apk(o7lVar3, ufxVar3, f3, f4, y3eVar5, gh5Var, i, i2);
                }
            }
            i4 |= 24576;
            y3eVar3 = y3eVar;
            if ((196608 & i) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i10 != 0) {
                        ufxVar3 = null;
                    } else {
                        ufxVar3 = ufxVar2;
                    }
                    f5 = a;
                    f4 = f5 / 2.0f;
                    i7 = i4 & (-7169);
                    y3eVar6 = y3eVar3;
                    if (i5 != 0) {
                        y3eVar6 = cm60.c;
                    }
                } else {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i10 != 0) {
                        ufxVar3 = null;
                    } else {
                        ufxVar3 = ufxVar2;
                    }
                    f5 = a;
                    f4 = f5 / 2.0f;
                    i7 = i4 & (-7169);
                    y3eVar6 = y3eVar3;
                    if (i5 != 0) {
                        y3eVar6 = cm60.c;
                    }
                }
                wceVar.x();
                mok mokVarC2 = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                gh5Var.invoke(wceVar, Integer.valueOf((i7 >> 15) & 14));
                if (ufxVar3 == null) {
                    wceVar.F0(-469165467);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-469165466);
                    a(ufxVar3, f5, f4, wceVar, (i7 & 896) | 6);
                    wceVar.w(false);
                }
                y3eVar6.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i7 >> 9) & SyslogConstants.LOG_ALERT)));
                wceVar.w(true);
                f3 = f5;
                y3eVar4 = y3eVar6;
            } else {
                wceVar.w0();
                f3 = f;
                f4 = f2;
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                y3eVar4 = y3eVar3;
            }
            y3eVar5 = y3eVar4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new apk(o7lVar3, ufxVar3, f3, f4, y3eVar5, gh5Var, i, i2);
            }
        }
        i3 |= 48;
        ufxVar2 = ufxVar;
        i4 = i3 | 384;
        if ((i & 3072) == 0) {
            i4 = i3 | 1408;
        }
        i5 = i2 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar.j(y3eVar2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
                y3eVar3 = y3eVar2;
            }
            if ((196608 & i) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i10 != 0) {
                        ufxVar3 = null;
                    } else {
                        ufxVar3 = ufxVar2;
                    }
                    f5 = a;
                    f4 = f5 / 2.0f;
                    i7 = i4 & (-7169);
                    y3eVar6 = y3eVar3;
                    if (i5 != 0) {
                        y3eVar6 = cm60.c;
                    }
                } else {
                    if (i9 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i10 != 0) {
                        ufxVar3 = null;
                    } else {
                        ufxVar3 = ufxVar2;
                    }
                    f5 = a;
                    f4 = f5 / 2.0f;
                    i7 = i4 & (-7169);
                    y3eVar6 = y3eVar3;
                    if (i5 != 0) {
                        y3eVar6 = cm60.c;
                    }
                }
                wceVar.x();
                mok mokVarC3 = rj3.c(jy9.c, false);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                gh5Var.invoke(wceVar, Integer.valueOf((i7 >> 15) & 14));
                if (ufxVar3 == null) {
                    wceVar.F0(-469165467);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-469165466);
                    a(ufxVar3, f5, f4, wceVar, (i7 & 896) | 6);
                    wceVar.w(false);
                }
                y3eVar6.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i7 >> 9) & SyslogConstants.LOG_ALERT)));
                wceVar.w(true);
                f3 = f5;
                y3eVar4 = y3eVar6;
            } else {
                wceVar.w0();
                f3 = f;
                f4 = f2;
                o7lVar3 = o7lVar2;
                ufxVar3 = ufxVar2;
                y3eVar4 = y3eVar3;
            }
            y3eVar5 = y3eVar4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new apk(o7lVar3, ufxVar3, f3, f4, y3eVar5, gh5Var, i, i2);
            }
        }
        i4 |= 24576;
        y3eVar3 = y3eVar;
        if ((196608 & i) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i8;
        }
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i10 != 0) {
                    ufxVar3 = null;
                } else {
                    ufxVar3 = ufxVar2;
                }
                f5 = a;
                f4 = f5 / 2.0f;
                i7 = i4 & (-7169);
                y3eVar6 = y3eVar3;
                if (i5 != 0) {
                    y3eVar6 = cm60.c;
                }
            } else {
                if (i9 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i10 != 0) {
                    ufxVar3 = null;
                } else {
                    ufxVar3 = ufxVar2;
                }
                f5 = a;
                f4 = f5 / 2.0f;
                i7 = i4 & (-7169);
                y3eVar6 = y3eVar3;
                if (i5 != 0) {
                    y3eVar6 = cm60.c;
                }
            }
            wceVar.x();
            mok mokVarC4 = rj3.c(jy9.c, false);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVar3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            gh5Var.invoke(wceVar, Integer.valueOf((i7 >> 15) & 14));
            if (ufxVar3 == null) {
                wceVar.F0(-469165467);
                wceVar.w(false);
            } else {
                wceVar.F0(-469165466);
                a(ufxVar3, f5, f4, wceVar, (i7 & 896) | 6);
                wceVar.w(false);
            }
            y3eVar6.invoke(fk3.a, wceVar, Integer.valueOf(6 | ((i7 >> 9) & SyslogConstants.LOG_ALERT)));
            wceVar.w(true);
            f3 = f5;
            y3eVar4 = y3eVar6;
        } else {
            wceVar.w0();
            f3 = f;
            f4 = f2;
            o7lVar3 = o7lVar2;
            ufxVar3 = ufxVar2;
            y3eVar4 = y3eVar3;
        }
        y3eVar5 = y3eVar4;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new apk(o7lVar3, ufxVar3, f3, f4, y3eVar5, gh5Var, i, i2);
        }
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1227837863);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarG = phw.g(phw.e(l7l.b, 1.0f), 240.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, l29.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 9);
        }
    }
}
