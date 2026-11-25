package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k71 {
    public static final fwq a = new fwq(14, 0);

    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    /* JADX WARN: Code duplicated, block: B:79:0x013c  */
    /* JADX WARN: Code duplicated, block: B:82:0x015c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final boolean z, final Function0 function0, o7l o7lVar, long j, zyu zyuVar, fwq fwqVar, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        int i3;
        Function0 function1;
        o7l o7lVar2;
        int i4;
        long jFloatToRawIntBits;
        int i5;
        int i6;
        gh5 gh5Var2;
        boolean z2;
        final zyu zyuVar2;
        final fwq fwqVar2;
        final o7l o7lVar3;
        final long j2;
        f6s f6sVarE;
        int i7;
        zyu zyuVarL;
        fwq fwqVar3;
        Object objO0;
        pk5 pk5Var;
        zhl zhlVar;
        Object objO1;
        uhl uhlVar;
        Object objO2;
        boolean z3;
        fwq fwqVar4;
        o7l o7lVar4;
        int i8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1275450738);
        if ((i & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i3 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
                jFloatToRawIntBits = j;
            } else {
                jFloatToRawIntBits = j;
                if ((i & 3072) == 0) {
                    if (wceVar.g(jFloatToRawIntBits)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
            }
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = i3 | 196608;
            if ((1572864 & i) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((599187 & i6) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i6 & 1, z2)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    if (i9 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i4 != 0) {
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
                    }
                    i7 = i6 & (-57345);
                    zyuVarL = szr.L(wceVar);
                    fwqVar3 = a;
                } else {
                    wceVar.w0();
                    zyuVarL = zyuVar;
                    i7 = i6 & (-57345);
                    fwqVar3 = fwqVar;
                }
                jFloatToRawIntBits = jFloatToRawIntBits;
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new zhl(Boolean.FALSE);
                    wceVar.R0(objO0);
                }
                zhlVar = (zhl) objO0;
                zhlVar.q0(Boolean.valueOf(z));
                if (!((Boolean) ((nqw) zhlVar.d).getValue()).booleanValue() || ((Boolean) ((nqw) zhlVar.e).getValue()).booleanValue()) {
                    wceVar.F0(-622294666);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(new fo00(fo00.b), vlf.t);
                        wceVar.R0(objO1);
                    }
                    uhlVar = (uhl) objO1;
                    j39 j39Var = (j39) wceVar.n(lm5.h);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        z3 = false;
                        objO2 = new g71(uhlVar, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
                        wceVar.R0(objO2);
                    } else {
                        z3 = false;
                    }
                    fwqVar4 = fwqVar3;
                    nu9 nu9Var = new nu9(jFloatToRawIntBits, j39Var, (Function2) objO2);
                    o7lVar4 = o7lVar2;
                    o81.a(nu9Var, function1, fwqVar4, szr.K(1788768427, wceVar, new h71(zhlVar, uhlVar, zyuVarL, o7lVar4, gh5Var2, (byte) 0)), wceVar, ((i7 >> 9) & 896) | (i7 & SyslogConstants.LOG_ALERT) | 3072, 0);
                    wceVar.w(z3);
                } else {
                    wceVar.F0(-621500880);
                    wceVar.w(false);
                    fwqVar4 = fwqVar3;
                    o7lVar4 = o7lVar2;
                }
                zyuVar2 = zyuVarL;
                o7lVar3 = o7lVar4;
                fwqVar2 = fwqVar4;
            } else {
                wceVar.w0();
                zyuVar2 = zyuVar;
                fwqVar2 = fwqVar;
                o7lVar3 = o7lVar2;
            }
            j2 = jFloatToRawIntBits;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: i71
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        k71.a(z, function0, o7lVar3, j2, zyuVar2, fwqVar2, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            jFloatToRawIntBits = j;
        } else {
            jFloatToRawIntBits = j;
            if ((i & 3072) == 0) {
                if (wceVar.g(jFloatToRawIntBits)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        i6 = i3 | 196608;
        if ((1572864 & i) == 0) {
            gh5Var2 = gh5Var;
            if (wceVar.j(gh5Var2)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i6 |= i8;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((599187 & i6) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i6 & 1, z2)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i4 != 0) {
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
                }
                i7 = i6 & (-57345);
                zyuVarL = szr.L(wceVar);
                fwqVar3 = a;
            } else {
                if (i9 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i4 != 0) {
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32);
                }
                i7 = i6 & (-57345);
                zyuVarL = szr.L(wceVar);
                fwqVar3 = a;
            }
            jFloatToRawIntBits = jFloatToRawIntBits;
            wceVar.x();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new zhl(Boolean.FALSE);
                wceVar.R0(objO0);
            }
            zhlVar = (zhl) objO0;
            zhlVar.q0(Boolean.valueOf(z));
            if (((Boolean) ((nqw) zhlVar.d).getValue()).booleanValue()) {
                wceVar.F0(-622294666);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(new fo00(fo00.b), vlf.t);
                    wceVar.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                j39 j39Var2 = (j39) wceVar.n(lm5.h);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    z3 = false;
                    objO2 = new g71(uhlVar, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
                    wceVar.R0(objO2);
                } else {
                    z3 = false;
                }
                fwqVar4 = fwqVar3;
                nu9 nu9Var2 = new nu9(jFloatToRawIntBits, j39Var2, (Function2) objO2);
                o7lVar4 = o7lVar2;
                o81.a(nu9Var2, function1, fwqVar4, szr.K(1788768427, wceVar, new h71(zhlVar, uhlVar, zyuVarL, o7lVar4, gh5Var2, (byte) 0)), wceVar, ((i7 >> 9) & 896) | (i7 & SyslogConstants.LOG_ALERT) | 3072, 0);
                wceVar.w(z3);
            } else {
                wceVar.F0(-622294666);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(new fo00(fo00.b), vlf.t);
                    wceVar.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                j39 j39Var3 = (j39) wceVar.n(lm5.h);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    z3 = false;
                    objO2 = new g71(uhlVar, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
                    wceVar.R0(objO2);
                } else {
                    z3 = false;
                }
                fwqVar4 = fwqVar3;
                nu9 nu9Var3 = new nu9(jFloatToRawIntBits, j39Var3, (Function2) objO2);
                o7lVar4 = o7lVar2;
                o81.a(nu9Var3, function1, fwqVar4, szr.K(1788768427, wceVar, new h71(zhlVar, uhlVar, zyuVarL, o7lVar4, gh5Var2, (byte) 0)), wceVar, ((i7 >> 9) & 896) | (i7 & SyslogConstants.LOG_ALERT) | 3072, 0);
                wceVar.w(z3);
            }
            zyuVar2 = zyuVarL;
            o7lVar3 = o7lVar4;
            fwqVar2 = fwqVar4;
        } else {
            wceVar.w0();
            zyuVar2 = zyuVar;
            fwqVar2 = fwqVar;
            o7lVar3 = o7lVar2;
        }
        j2 = jFloatToRawIntBits;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: i71
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k71.a(z, function0, o7lVar3, j2, zyuVar2, fwqVar2, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void b(Function0 function0, o7l o7lVar, boolean z, aso asoVar, lgl lglVar, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        aso asoVar2;
        int i4;
        lgl lglVar2;
        int i5;
        y3e y3eVar2;
        boolean z2;
        o7l o7lVar2;
        boolean z3;
        aso asoVar3;
        lgl lglVar3;
        f6s f6sVarE;
        int i6;
        aso asoVar4;
        lgl lglVar4;
        int i7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(670540513);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i9 = i3 | 384;
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                asoVar2 = asoVar;
                i9 |= wceVar.h(asoVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    lglVar2 = lglVar;
                    if (wceVar.h(lglVar2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i9 |= i5;
                }
                if ((196608 & i) == 0) {
                    y3eVar2 = y3eVar;
                    if (wceVar.j(y3eVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i9 |= i7;
                } else {
                    y3eVar2 = y3eVar;
                }
                if ((74899 & i9) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i9 & 1, z2)) {
                    if (i8 != 0) {
                        o7lVar = l7l.b;
                    }
                    o7l o7lVar3 = o7lVar;
                    if (i10 != 0) {
                        int i11 = i9;
                        asoVar4 = ezk.a;
                        i6 = i11;
                    } else {
                        i6 = i9;
                        asoVar4 = asoVar2;
                    }
                    if (i4 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    zti.e(function0, o7lVar3, asoVar4, lglVar4, y3eVar2, wceVar, i6 & 524286);
                    asoVar3 = asoVar4;
                    o7lVar2 = o7lVar3;
                    lglVar3 = lglVar4;
                    z3 = true;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    z3 = z;
                    asoVar3 = asoVar2;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j71(function0, o7lVar2, z3, asoVar3, lglVar3, y3eVar, i, i2);
                }
            }
            i9 |= 24576;
            lglVar2 = lglVar;
            if ((196608 & i) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar.j(y3eVar2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i9 |= i7;
            } else {
                y3eVar2 = y3eVar;
            }
            if ((74899 & i9) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i9 & 1, z2)) {
                if (i8 != 0) {
                    o7lVar = l7l.b;
                }
                o7l o7lVar4 = o7lVar;
                if (i10 != 0) {
                    int i12 = i9;
                    asoVar4 = ezk.a;
                    i6 = i12;
                } else {
                    i6 = i9;
                    asoVar4 = asoVar2;
                }
                if (i4 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                zti.e(function0, o7lVar4, asoVar4, lglVar4, y3eVar2, wceVar, i6 & 524286);
                asoVar3 = asoVar4;
                o7lVar2 = o7lVar4;
                lglVar3 = lglVar4;
                z3 = true;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z3 = z;
                asoVar3 = asoVar2;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(function0, o7lVar2, z3, asoVar3, lglVar3, y3eVar, i, i2);
            }
        }
        i9 = i3 | 3456;
        asoVar2 = asoVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                lglVar2 = lglVar;
                if (wceVar.h(lglVar2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i9 |= i5;
            }
            if ((196608 & i) == 0) {
                y3eVar2 = y3eVar;
                if (wceVar.j(y3eVar2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i9 |= i7;
            } else {
                y3eVar2 = y3eVar;
            }
            if ((74899 & i9) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i9 & 1, z2)) {
                if (i8 != 0) {
                    o7lVar = l7l.b;
                }
                o7l o7lVar5 = o7lVar;
                if (i10 != 0) {
                    int i13 = i9;
                    asoVar4 = ezk.a;
                    i6 = i13;
                } else {
                    i6 = i9;
                    asoVar4 = asoVar2;
                }
                if (i4 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                zti.e(function0, o7lVar5, asoVar4, lglVar4, y3eVar2, wceVar, i6 & 524286);
                asoVar3 = asoVar4;
                o7lVar2 = o7lVar5;
                lglVar3 = lglVar4;
                z3 = true;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z3 = z;
                asoVar3 = asoVar2;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(function0, o7lVar2, z3, asoVar3, lglVar3, y3eVar, i, i2);
            }
        }
        i9 |= 24576;
        lglVar2 = lglVar;
        if ((196608 & i) == 0) {
            y3eVar2 = y3eVar;
            if (wceVar.j(y3eVar2)) {
                i7 = 131072;
            } else {
                i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i9 |= i7;
        } else {
            y3eVar2 = y3eVar;
        }
        if ((74899 & i9) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i9 & 1, z2)) {
            if (i8 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar6 = o7lVar;
            if (i10 != 0) {
                int i14 = i9;
                asoVar4 = ezk.a;
                i6 = i14;
            } else {
                i6 = i9;
                asoVar4 = asoVar2;
            }
            if (i4 != 0) {
                lglVar4 = null;
            } else {
                lglVar4 = lglVar2;
            }
            zti.e(function0, o7lVar6, asoVar4, lglVar4, y3eVar2, wceVar, i6 & 524286);
            asoVar3 = asoVar4;
            o7lVar2 = o7lVar6;
            lglVar3 = lglVar4;
            z3 = true;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z3 = z;
            asoVar3 = asoVar2;
            lglVar3 = lglVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(function0, o7lVar2, z3, asoVar3, lglVar3, y3eVar, i, i2);
        }
    }
}
