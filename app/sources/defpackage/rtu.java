package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rtu {
    public static final bx9 a = new bx9(new a8j((byte) 11), (byte) 1);
    public static final float b = 16.0f;

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void a(o7l o7lVar, ttu ttuVar, final gh5 gh5Var, Function2 function2, y3e y3eVar, Function2 function3, int i, boolean z, rwv rwvVar, float f, long j, long j2, long j3, long j4, long j5, final gh5 gh5Var2, rk5 rk5Var, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        Function2 function4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j6;
        int i10;
        boolean z2;
        wce wceVar;
        final ttu ttuVar2;
        final Function2 function5;
        final y3e y3eVar2;
        final boolean z3;
        final rwv rwvVar2;
        final float f2;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        final o7l o7lVar3;
        final Function2 function6;
        final int i11;
        final long j11;
        f6s f6sVarE;
        int i12;
        o7l o7lVar4;
        ft9 ft9VarA;
        Object objO0;
        pk5 pk5Var;
        pow powVar;
        Object objO1;
        bx9 bx9Var;
        int i13;
        long jA;
        int i14;
        long jB;
        float f3;
        long j12;
        long j13;
        long j14;
        long j15;
        int i15;
        rwv rwvVar3;
        o7l o7lVar5;
        int i16;
        Function2 function7;
        Function2 function8;
        y3e y3eVar3;
        boolean z4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1135600301);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2 | (wceVar2.h(o7lVar2) ? 4 : 2);
        }
        int i18 = i4 | 27664;
        int i19 = i3 & 32;
        int i20 = 131072;
        if (i19 == 0) {
            if ((i2 & 196608) == 0) {
                function4 = function3;
                i18 |= wceVar2.j(function4) ? 131072 : 65536;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                i8 = i18 | 1572864;
                i6 = i;
            } else {
                i6 = i;
                if (wceVar2.f(i6)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i8 = i18 | i7;
            }
            i9 = i8 | 918552576;
            if ((i3 & 32768) == 0) {
                j6 = j4;
                if (!wceVar2.g(j6)) {
                }
                i10 = i20 | 13116594;
                if ((306783379 & i9) == 306783378 || (4793491 & i10) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar2.t0(i9 & 1, z2)) {
                    wceVar2.y0();
                    i12 = 13107248;
                    if ((i2 & 1) != 0 || wceVar2.R()) {
                        if (i17 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        ft9VarA = ss9.a(gt9.Closed, wceVar2);
                        objO0 = wceVar2.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = new pow();
                            wceVar2.R0(objO0);
                        }
                        powVar = (pow) objO0;
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new ttu(ft9VarA, powVar);
                            wceVar2.R0(objO1);
                        }
                        ttu ttuVar3 = (ttu) objO1;
                        int i21 = i9 & (-113);
                        gh5 gh5Var3 = j740.c;
                        gh5 gh5Var4 = j740.d;
                        if (i19 != 0) {
                            function4 = j740.e;
                        }
                        if (i5 != 0) {
                            i6 = 2;
                        }
                        sn6 sn6Var = ((vxv) wceVar2.n(wxv.a)).c;
                        float f4 = qs9.a;
                        bx9Var = u05.a;
                        long jF = ((t05) wceVar2.n(bx9Var)).f();
                        long jB2 = u05.b(jF, wceVar2);
                        o7l o7lVar6 = o7lVar4;
                        ttuVar = ttuVar3;
                        long jC = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                        i13 = i10 & (-65423);
                        if ((i3 & 32768) != 0) {
                            jA = ((t05) wceVar2.n(bx9Var)).a();
                        } else {
                            i12 = i13;
                            jA = j6;
                        }
                        i14 = i6;
                        jB = u05.b(jA, wceVar2);
                        f3 = f4;
                        j12 = jA;
                        j13 = jF;
                        j14 = jB2;
                        j15 = jC;
                        i15 = i12 & (-3670017);
                        rwvVar3 = sn6Var;
                        o7lVar5 = o7lVar6;
                        i16 = i21;
                        function7 = function4;
                        function8 = gh5Var3;
                        y3eVar3 = gh5Var4;
                        z4 = true;
                    } else {
                        wceVar2.w0();
                        int i22 = i9 & (-113);
                        o7l o7lVar7 = o7lVar2;
                        i16 = i22;
                        o7lVar5 = o7lVar7;
                        y3eVar3 = y3eVar;
                        z4 = z;
                        rwvVar3 = rwvVar;
                        j15 = j3;
                        jB = j5;
                        i15 = ((i3 & 32768) == 0 ? i10 & (-65423) : 13107248) & (-3670017);
                        function7 = function4;
                        i14 = i6;
                        j12 = j6;
                        function8 = function2;
                        f3 = f;
                        j13 = j;
                        j14 = j2;
                    }
                    ttu ttuVar4 = ttuVar;
                    wceVar2.x();
                    wceVar = wceVar2;
                    b(new f5d(), o7lVar5, ttuVar4, gh5Var, function8, y3eVar3, function7, i14, z4, rwvVar3, f3, j13, j14, j15, j12, jB, gh5Var2, wceVar, (i16 << 3) & 2147483632, ((i15 << 3) & 3670016) | 100663686);
                    o7lVar3 = o7lVar5;
                    ttuVar2 = ttuVar4;
                    function5 = function8;
                    y3eVar2 = y3eVar3;
                    function6 = function7;
                    i11 = i14;
                    z3 = z4;
                    rwvVar2 = rwvVar3;
                    f2 = f3;
                    j7 = j13;
                    j8 = j14;
                    j9 = j15;
                    j11 = j12;
                    j10 = jB;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    ttuVar2 = ttuVar;
                    function5 = function2;
                    y3eVar2 = y3eVar;
                    z3 = z;
                    rwvVar2 = rwvVar;
                    f2 = f;
                    j7 = j;
                    j8 = j2;
                    j9 = j3;
                    j10 = j5;
                    o7lVar3 = o7lVar2;
                    function6 = function4;
                    i11 = i6;
                    j11 = j6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: mtu
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            rtu.a(o7lVar3, ttuVar2, gh5Var, function5, y3eVar2, function6, i11, z3, rwvVar2, f2, j7, j8, j9, j11, j10, gh5Var2, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            j6 = j4;
            i20 = 65536;
            i10 = i20 | 13116594;
            if ((306783379 & i9) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar2.t0(i9 & 1, z2)) {
                wceVar2.y0();
                i12 = 13107248;
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    ft9VarA = ss9.a(gt9.Closed, wceVar2);
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new pow();
                        wceVar2.R0(objO0);
                    }
                    powVar = (pow) objO0;
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ttu(ft9VarA, powVar);
                        wceVar2.R0(objO1);
                    }
                    ttu ttuVar5 = (ttu) objO1;
                    int i23 = i9 & (-113);
                    gh5 gh5Var5 = j740.c;
                    gh5 gh5Var6 = j740.d;
                    if (i19 != 0) {
                        function4 = j740.e;
                    }
                    if (i5 != 0) {
                        i6 = 2;
                    }
                    sn6 sn6Var2 = ((vxv) wceVar2.n(wxv.a)).c;
                    float f5 = qs9.a;
                    bx9Var = u05.a;
                    long jF2 = ((t05) wceVar2.n(bx9Var)).f();
                    long jB3 = u05.b(jF2, wceVar2);
                    o7l o7lVar8 = o7lVar4;
                    ttuVar = ttuVar5;
                    long jC2 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                    i13 = i10 & (-65423);
                    if ((i3 & 32768) != 0) {
                        jA = ((t05) wceVar2.n(bx9Var)).a();
                    } else {
                        i12 = i13;
                        jA = j6;
                    }
                    i14 = i6;
                    jB = u05.b(jA, wceVar2);
                    f3 = f5;
                    j12 = jA;
                    j13 = jF2;
                    j14 = jB3;
                    j15 = jC2;
                    i15 = i12 & (-3670017);
                    rwvVar3 = sn6Var2;
                    o7lVar5 = o7lVar8;
                    i16 = i23;
                    function7 = function4;
                    function8 = gh5Var5;
                    y3eVar3 = gh5Var6;
                    z4 = true;
                } else {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    ft9VarA = ss9.a(gt9.Closed, wceVar2);
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new pow();
                        wceVar2.R0(objO0);
                    }
                    powVar = (pow) objO0;
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ttu(ft9VarA, powVar);
                        wceVar2.R0(objO1);
                    }
                    ttu ttuVar6 = (ttu) objO1;
                    int i24 = i9 & (-113);
                    gh5 gh5Var7 = j740.c;
                    gh5 gh5Var8 = j740.d;
                    if (i19 != 0) {
                        function4 = j740.e;
                    }
                    if (i5 != 0) {
                        i6 = 2;
                    }
                    sn6 sn6Var3 = ((vxv) wceVar2.n(wxv.a)).c;
                    float f6 = qs9.a;
                    bx9Var = u05.a;
                    long jF3 = ((t05) wceVar2.n(bx9Var)).f();
                    long jB4 = u05.b(jF3, wceVar2);
                    o7l o7lVar9 = o7lVar4;
                    ttuVar = ttuVar6;
                    long jC3 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                    i13 = i10 & (-65423);
                    if ((i3 & 32768) != 0) {
                        jA = ((t05) wceVar2.n(bx9Var)).a();
                    } else {
                        i12 = i13;
                        jA = j6;
                    }
                    i14 = i6;
                    jB = u05.b(jA, wceVar2);
                    f3 = f6;
                    j12 = jA;
                    j13 = jF3;
                    j14 = jB4;
                    j15 = jC3;
                    i15 = i12 & (-3670017);
                    rwvVar3 = sn6Var3;
                    o7lVar5 = o7lVar9;
                    i16 = i24;
                    function7 = function4;
                    function8 = gh5Var7;
                    y3eVar3 = gh5Var8;
                    z4 = true;
                }
                ttu ttuVar7 = ttuVar;
                wceVar2.x();
                wceVar = wceVar2;
                b(new f5d(), o7lVar5, ttuVar7, gh5Var, function8, y3eVar3, function7, i14, z4, rwvVar3, f3, j13, j14, j15, j12, jB, gh5Var2, wceVar, (i16 << 3) & 2147483632, ((i15 << 3) & 3670016) | 100663686);
                o7lVar3 = o7lVar5;
                ttuVar2 = ttuVar7;
                function5 = function8;
                y3eVar2 = y3eVar3;
                function6 = function7;
                i11 = i14;
                z3 = z4;
                rwvVar2 = rwvVar3;
                f2 = f3;
                j7 = j13;
                j8 = j14;
                j9 = j15;
                j11 = j12;
                j10 = jB;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                ttuVar2 = ttuVar;
                function5 = function2;
                y3eVar2 = y3eVar;
                z3 = z;
                rwvVar2 = rwvVar;
                f2 = f;
                j7 = j;
                j8 = j2;
                j9 = j3;
                j10 = j5;
                o7lVar3 = o7lVar2;
                function6 = function4;
                i11 = i6;
                j11 = j6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: mtu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        rtu.a(o7lVar3, ttuVar2, gh5Var, function5, y3eVar2, function6, i11, z3, rwvVar2, f2, j7, j8, j9, j11, j10, gh5Var2, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i18 = 224272 | i4;
        function4 = function3;
        i5 = i3 & 64;
        if (i5 != 0) {
            i8 = i18 | 1572864;
            i6 = i;
        } else {
            i6 = i;
            if (wceVar2.f(i6)) {
                i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i7 = 524288;
            }
            i8 = i18 | i7;
        }
        i9 = i8 | 918552576;
        if ((i3 & 32768) == 0) {
            j6 = j4;
            if (!wceVar2.g(j6)) {
            }
            i10 = i20 | 13116594;
            if ((306783379 & i9) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar2.t0(i9 & 1, z2)) {
                wceVar2.y0();
                i12 = 13107248;
                if ((i2 & 1) != 0) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    ft9VarA = ss9.a(gt9.Closed, wceVar2);
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new pow();
                        wceVar2.R0(objO0);
                    }
                    powVar = (pow) objO0;
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ttu(ft9VarA, powVar);
                        wceVar2.R0(objO1);
                    }
                    ttu ttuVar8 = (ttu) objO1;
                    int i25 = i9 & (-113);
                    gh5 gh5Var9 = j740.c;
                    gh5 gh5Var10 = j740.d;
                    if (i19 != 0) {
                        function4 = j740.e;
                    }
                    if (i5 != 0) {
                        i6 = 2;
                    }
                    sn6 sn6Var4 = ((vxv) wceVar2.n(wxv.a)).c;
                    float f7 = qs9.a;
                    bx9Var = u05.a;
                    long jF4 = ((t05) wceVar2.n(bx9Var)).f();
                    long jB5 = u05.b(jF4, wceVar2);
                    o7l o7lVar10 = o7lVar4;
                    ttuVar = ttuVar8;
                    long jC4 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                    i13 = i10 & (-65423);
                    if ((i3 & 32768) != 0) {
                        jA = ((t05) wceVar2.n(bx9Var)).a();
                    } else {
                        i12 = i13;
                        jA = j6;
                    }
                    i14 = i6;
                    jB = u05.b(jA, wceVar2);
                    f3 = f7;
                    j12 = jA;
                    j13 = jF4;
                    j14 = jB5;
                    j15 = jC4;
                    i15 = i12 & (-3670017);
                    rwvVar3 = sn6Var4;
                    o7lVar5 = o7lVar10;
                    i16 = i25;
                    function7 = function4;
                    function8 = gh5Var9;
                    y3eVar3 = gh5Var10;
                    z4 = true;
                } else {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    ft9VarA = ss9.a(gt9.Closed, wceVar2);
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new pow();
                        wceVar2.R0(objO0);
                    }
                    powVar = (pow) objO0;
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new ttu(ft9VarA, powVar);
                        wceVar2.R0(objO1);
                    }
                    ttu ttuVar9 = (ttu) objO1;
                    int i26 = i9 & (-113);
                    gh5 gh5Var11 = j740.c;
                    gh5 gh5Var12 = j740.d;
                    if (i19 != 0) {
                        function4 = j740.e;
                    }
                    if (i5 != 0) {
                        i6 = 2;
                    }
                    sn6 sn6Var5 = ((vxv) wceVar2.n(wxv.a)).c;
                    float f8 = qs9.a;
                    bx9Var = u05.a;
                    long jF5 = ((t05) wceVar2.n(bx9Var)).f();
                    long jB6 = u05.b(jF5, wceVar2);
                    o7l o7lVar11 = o7lVar4;
                    ttuVar = ttuVar9;
                    long jC5 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                    i13 = i10 & (-65423);
                    if ((i3 & 32768) != 0) {
                        jA = ((t05) wceVar2.n(bx9Var)).a();
                    } else {
                        i12 = i13;
                        jA = j6;
                    }
                    i14 = i6;
                    jB = u05.b(jA, wceVar2);
                    f3 = f8;
                    j12 = jA;
                    j13 = jF5;
                    j14 = jB6;
                    j15 = jC5;
                    i15 = i12 & (-3670017);
                    rwvVar3 = sn6Var5;
                    o7lVar5 = o7lVar11;
                    i16 = i26;
                    function7 = function4;
                    function8 = gh5Var11;
                    y3eVar3 = gh5Var12;
                    z4 = true;
                }
                ttu ttuVar10 = ttuVar;
                wceVar2.x();
                wceVar = wceVar2;
                b(new f5d(), o7lVar5, ttuVar10, gh5Var, function8, y3eVar3, function7, i14, z4, rwvVar3, f3, j13, j14, j15, j12, jB, gh5Var2, wceVar, (i16 << 3) & 2147483632, ((i15 << 3) & 3670016) | 100663686);
                o7lVar3 = o7lVar5;
                ttuVar2 = ttuVar10;
                function5 = function8;
                y3eVar2 = y3eVar3;
                function6 = function7;
                i11 = i14;
                z3 = z4;
                rwvVar2 = rwvVar3;
                f2 = f3;
                j7 = j13;
                j8 = j14;
                j9 = j15;
                j11 = j12;
                j10 = jB;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                ttuVar2 = ttuVar;
                function5 = function2;
                y3eVar2 = y3eVar;
                z3 = z;
                rwvVar2 = rwvVar;
                f2 = f;
                j7 = j;
                j8 = j2;
                j9 = j3;
                j10 = j5;
                o7lVar3 = o7lVar2;
                function6 = function4;
                i11 = i6;
                j11 = j6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: mtu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        rtu.a(o7lVar3, ttuVar2, gh5Var, function5, y3eVar2, function6, i11, z3, rwvVar2, f2, j7, j8, j9, j11, j10, gh5Var2, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        j6 = j4;
        i20 = 65536;
        i10 = i20 | 13116594;
        if ((306783379 & i9) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (wceVar2.t0(i9 & 1, z2)) {
            wceVar2.y0();
            i12 = 13107248;
            if ((i2 & 1) != 0) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ft9VarA = ss9.a(gt9.Closed, wceVar2);
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new pow();
                    wceVar2.R0(objO0);
                }
                powVar = (pow) objO0;
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ttu(ft9VarA, powVar);
                    wceVar2.R0(objO1);
                }
                ttu ttuVar11 = (ttu) objO1;
                int i27 = i9 & (-113);
                gh5 gh5Var13 = j740.c;
                gh5 gh5Var14 = j740.d;
                if (i19 != 0) {
                    function4 = j740.e;
                }
                if (i5 != 0) {
                    i6 = 2;
                }
                sn6 sn6Var6 = ((vxv) wceVar2.n(wxv.a)).c;
                float f9 = qs9.a;
                bx9Var = u05.a;
                long jF6 = ((t05) wceVar2.n(bx9Var)).f();
                long jB7 = u05.b(jF6, wceVar2);
                o7l o7lVar12 = o7lVar4;
                ttuVar = ttuVar11;
                long jC6 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                i13 = i10 & (-65423);
                if ((i3 & 32768) != 0) {
                    jA = ((t05) wceVar2.n(bx9Var)).a();
                } else {
                    i12 = i13;
                    jA = j6;
                }
                i14 = i6;
                jB = u05.b(jA, wceVar2);
                f3 = f9;
                j12 = jA;
                j13 = jF6;
                j14 = jB7;
                j15 = jC6;
                i15 = i12 & (-3670017);
                rwvVar3 = sn6Var6;
                o7lVar5 = o7lVar12;
                i16 = i27;
                function7 = function4;
                function8 = gh5Var13;
                y3eVar3 = gh5Var14;
                z4 = true;
            } else {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ft9VarA = ss9.a(gt9.Closed, wceVar2);
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new pow();
                    wceVar2.R0(objO0);
                }
                powVar = (pow) objO0;
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ttu(ft9VarA, powVar);
                    wceVar2.R0(objO1);
                }
                ttu ttuVar12 = (ttu) objO1;
                int i28 = i9 & (-113);
                gh5 gh5Var15 = j740.c;
                gh5 gh5Var16 = j740.d;
                if (i19 != 0) {
                    function4 = j740.e;
                }
                if (i5 != 0) {
                    i6 = 2;
                }
                sn6 sn6Var7 = ((vxv) wceVar2.n(wxv.a)).c;
                float f10 = qs9.a;
                bx9Var = u05.a;
                long jF7 = ((t05) wceVar2.n(bx9Var)).f();
                long jB8 = u05.b(jF7, wceVar2);
                o7l o7lVar13 = o7lVar4;
                ttuVar = ttuVar12;
                long jC7 = vz4.c(((t05) wceVar2.n(u05.a)).c(), 0.32f);
                i13 = i10 & (-65423);
                if ((i3 & 32768) != 0) {
                    jA = ((t05) wceVar2.n(bx9Var)).a();
                } else {
                    i12 = i13;
                    jA = j6;
                }
                i14 = i6;
                jB = u05.b(jA, wceVar2);
                f3 = f10;
                j12 = jA;
                j13 = jF7;
                j14 = jB8;
                j15 = jC7;
                i15 = i12 & (-3670017);
                rwvVar3 = sn6Var7;
                o7lVar5 = o7lVar13;
                i16 = i28;
                function7 = function4;
                function8 = gh5Var15;
                y3eVar3 = gh5Var16;
                z4 = true;
            }
            ttu ttuVar13 = ttuVar;
            wceVar2.x();
            wceVar = wceVar2;
            b(new f5d(), o7lVar5, ttuVar13, gh5Var, function8, y3eVar3, function7, i14, z4, rwvVar3, f3, j13, j14, j15, j12, jB, gh5Var2, wceVar, (i16 << 3) & 2147483632, ((i15 << 3) & 3670016) | 100663686);
            o7lVar3 = o7lVar5;
            ttuVar2 = ttuVar13;
            function5 = function8;
            y3eVar2 = y3eVar3;
            function6 = function7;
            i11 = i14;
            z3 = z4;
            rwvVar2 = rwvVar3;
            f2 = f3;
            j7 = j13;
            j8 = j14;
            j9 = j15;
            j11 = j12;
            j10 = jB;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            ttuVar2 = ttuVar;
            function5 = function2;
            y3eVar2 = y3eVar;
            z3 = z;
            rwvVar2 = rwvVar;
            f2 = f;
            j7 = j;
            j8 = j2;
            j9 = j3;
            j10 = j5;
            o7lVar3 = o7lVar2;
            function6 = function4;
            i11 = i6;
            j11 = j6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: mtu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    rtu.a(o7lVar3, ttuVar2, gh5Var, function5, y3eVar2, function6, i11, z3, rwvVar2, f2, j7, j8, j9, j11, j10, gh5Var2, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(final f5d f5dVar, o7l o7lVar, final ttu ttuVar, final gh5 gh5Var, final Function2 function2, final y3e y3eVar, final Function2 function3, final int i, final boolean z, final rwv rwvVar, final float f, final long j, final long j2, final long j3, final long j4, final long j5, final gh5 gh5Var2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        gh5 gh5Var3;
        int i5;
        gh5 gh5Var4;
        wce wceVar;
        final o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(50073903);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(f5dVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(ttuVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            gh5Var3 = gh5Var;
            i4 |= wceVar2.j(gh5Var3) ? 2048 : 1024;
        } else {
            gh5Var3 = gh5Var;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        int i6 = i2 & 196608;
        int i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i6 == 0) {
            i4 |= wceVar2.j(y3eVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar2.j(function3) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar2.f(i) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar2.i(false) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar2.j(null) ? 536870912 : 268435456;
        }
        int i8 = i4;
        if ((i3 & 6) == 0) {
            i5 = (wceVar2.i(z) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.h(rwvVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.g(j) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.g(j2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar2.g(j3)) {
                i7 = 131072;
            }
            i5 |= i7;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= wceVar2.g(j4) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar2.g(j5) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            gh5Var4 = gh5Var2;
            i5 |= wceVar2.j(gh5Var4) ? 67108864 : 33554432;
        } else {
            gh5Var4 = gh5Var2;
        }
        if (wceVar2.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            boolean z2 = (i8 & 14) == 4;
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new eil(f5dVar);
                wceVar2.R0(objO0);
            }
            final eil eilVar = (eil) objO0;
            final gh5 gh5Var5 = gh5Var4;
            wceVar = wceVar2;
            final gh5 gh5Var6 = gh5Var3;
            gh5 gh5VarK = szr.K(-1236753028, wceVar, new y3e() { // from class: ntu
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    o7l o7lVar3 = (o7l) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(o7lVar3) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        eil eilVar2 = eilVar;
                        boolean zH = wceVar3.h(eilVar2);
                        f5d f5dVar2 = f5dVar;
                        boolean zH2 = zH | wceVar3.h(f5dVar2);
                        Object objO1 = wceVar3.o0();
                        if (zH2 || objO1 == qk5.a) {
                            objO1 = new lgt(eilVar2, f5dVar2, (byte) 28);
                            wceVar3.R0(objO1);
                        }
                        eo1.h(p45.Y(o7lVar3, (Function1) objO1), null, j4, j5, null, 0.0f, szr.K(-1761194824, wceVar3, new ptu(i, gh5Var6, gh5Var5, function3, eilVar2, function2, y3eVar, ttuVar)), wceVar3, 1572864, 50);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            wceVar.F0(1400739380);
            o7lVar2 = o7lVar;
            gh5VarK.invoke(o7lVar2, wceVar, Integer.valueOf(((i8 >> 3) & 14) | 48));
            wceVar.C();
        } else {
            wceVar = wceVar2;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: otu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    rtu.b(f5dVar, o7lVar2, ttuVar, gh5Var, function2, y3eVar, function3, i, z, rwvVar, f, j, j2, j3, j4, j5, gh5Var2, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final int i, final gh5 gh5Var, final gh5 gh5Var2, final gh5 gh5Var3, final Function2 function2, final g430 g430Var, final Function2 function3, rk5 rk5Var, final int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(675142332);
        int i3 = i2 | (wceVar.i(false) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.j(gh5Var) ? 256 : 128) | (wceVar.j(gh5Var2) ? 2048 : 1024) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(g430Var) ? 1048576 : 524288) | (wceVar.j(function3) ? 8388608 : 4194304);
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new qtu();
                wceVar.R0(objO0);
            }
            final qtu qtuVar = (qtu) objO0;
            boolean z = ((i3 & 896) == 256) | ((3670016 & i3) == 1048576) | ((458752 & i3) == 131072) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4) | ((29360128 & i3) == 8388608) | ((i3 & 7168) == 2048);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                Function2 function4 = new Function2() { // from class: jtu
                    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Object obj3;
                        g430 g430Var2;
                        Object obj4;
                        cur curVar;
                        Object obj5;
                        long j;
                        Integer numValueOf;
                        int iIntValue;
                        Object obj6;
                        Object obj7;
                        int i4;
                        int iN;
                        int iN2;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        float f = rtu.b;
                        int iH = b96.h(b96Var.a);
                        final int iG = b96.g(b96Var.a);
                        long jA = b96.a(b96Var.a, 0, 0, 0, 0, 10);
                        List listJ = fhxVar.j(stu.TopBar, gh5Var);
                        ArrayList arrayList = new ArrayList(listJ.size());
                        int size = listJ.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            arrayList.add(((znk) listJ.get(i5)).S(jA));
                        }
                        int i6 = 1;
                        if (!arrayList.isEmpty()) {
                            obj3 = arrayList.get(0);
                            int i7 = ((jdq) obj3).c;
                            int size2 = arrayList.size() - 1;
                            if (1 <= size2) {
                                int i8 = 1;
                                while (true) {
                                    Object obj8 = arrayList.get(i8);
                                    int i9 = ((jdq) obj8).c;
                                    if (i7 < i9) {
                                        i7 = i9;
                                        obj3 = obj8;
                                    }
                                    if (i8 == size2) {
                                        break;
                                    }
                                    i8++;
                                }
                            }
                        } else {
                            obj3 = null;
                        }
                        jdq jdqVar = (jdq) obj3;
                        final int i10 = jdqVar != null ? jdqVar.c : 0;
                        List listJ2 = fhxVar.j(stu.Snackbar, gh5Var3);
                        ArrayList arrayList2 = new ArrayList(listJ2.size());
                        int size3 = listJ2.size();
                        int i11 = 0;
                        while (true) {
                            g430Var2 = g430Var;
                            if (i11 >= size3) {
                                break;
                            }
                            arrayList2.add(((znk) listJ2.get(i11)).S(e96.i((-g430Var2.d(fhxVar, fhxVar.getLayoutDirection())) - g430Var2.b(fhxVar, fhxVar.getLayoutDirection()), -g430Var2.c(fhxVar), jA)));
                            i11++;
                            i6 = i6;
                            listJ2 = listJ2;
                            arrayList = arrayList;
                        }
                        final ArrayList arrayList3 = arrayList;
                        int i12 = i6;
                        if (arrayList2.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList2.get(0);
                            int i13 = ((jdq) obj4).c;
                            int size4 = arrayList2.size() - 1;
                            if (i12 <= size4) {
                                Object obj9 = obj4;
                                int i14 = i13;
                                int i15 = 1;
                                while (true) {
                                    Object obj10 = arrayList2.get(i15);
                                    int i16 = ((jdq) obj10).c;
                                    if (i14 < i16) {
                                        obj9 = obj10;
                                        i14 = i16;
                                    }
                                    if (i15 == size4) {
                                        break;
                                    }
                                    i15++;
                                }
                                obj4 = obj9;
                            }
                        }
                        jdq jdqVar2 = (jdq) obj4;
                        int i17 = jdqVar2 != null ? jdqVar2.c : 0;
                        List listJ3 = fhxVar.j(stu.Fab, function2);
                        final ArrayList arrayList4 = new ArrayList(listJ3.size());
                        int size5 = listJ3.size();
                        int i18 = 0;
                        while (i18 < size5) {
                            arrayList4.add(((znk) listJ3.get(i18)).S(e96.i((-g430Var2.d(fhxVar, fhxVar.getLayoutDirection())) - g430Var2.b(fhxVar, fhxVar.getLayoutDirection()), -g430Var2.c(fhxVar), jA)));
                            i18++;
                            i17 = i17;
                            listJ3 = listJ3;
                            arrayList2 = arrayList2;
                        }
                        int i19 = i17;
                        final ArrayList arrayList5 = arrayList2;
                        if (arrayList4.isEmpty()) {
                            curVar = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj6 = null;
                            } else {
                                obj6 = arrayList4.get(0);
                                int i20 = ((jdq) obj6).b;
                                int size6 = arrayList4.size() - 1;
                                if (1 <= size6) {
                                    Object obj11 = obj6;
                                    int i21 = i20;
                                    int i22 = 1;
                                    while (true) {
                                        Object obj12 = arrayList4.get(i22);
                                        int i23 = ((jdq) obj12).b;
                                        if (i21 < i23) {
                                            obj11 = obj12;
                                            i21 = i23;
                                        }
                                        if (i22 == size6) {
                                            break;
                                        }
                                        i22++;
                                    }
                                    obj6 = obj11;
                                }
                            }
                            jdq jdqVar3 = (jdq) obj6;
                            int i24 = jdqVar3 != null ? jdqVar3.b : 0;
                            if (arrayList4.isEmpty()) {
                                i4 = i24;
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i25 = ((jdq) obj7).c;
                                int size7 = arrayList4.size() - 1;
                                if (1 <= size7) {
                                    Object obj13 = obj7;
                                    int i26 = i25;
                                    int i27 = 1;
                                    while (true) {
                                        Object obj14 = arrayList4.get(i27);
                                        i4 = i24;
                                        int i28 = ((jdq) obj14).c;
                                        if (i26 < i28) {
                                            i26 = i28;
                                            obj13 = obj14;
                                        }
                                        if (i27 == size7) {
                                            break;
                                        }
                                        i27++;
                                        i24 = i4;
                                    }
                                    obj7 = obj13;
                                } else {
                                    i4 = i24;
                                }
                            }
                            jdq jdqVar4 = (jdq) obj7;
                            int i29 = jdqVar4 != null ? jdqVar4.c : 0;
                            if (i4 == 0 || i29 == 0) {
                                curVar = null;
                            } else {
                                byte b2 = i;
                                if (b2 == 0) {
                                    if (fhxVar.getLayoutDirection() == huh.Ltr) {
                                        iN = fhxVar.N(f);
                                    } else {
                                        iN2 = fhxVar.N(f);
                                        iN = (iH - iN2) - i4;
                                    }
                                } else if (b2 != 2) {
                                    iN = (iH - i4) / 2;
                                } else if (fhxVar.getLayoutDirection() == huh.Ltr) {
                                    iN2 = fhxVar.N(f);
                                    iN = (iH - iN2) - i4;
                                } else {
                                    iN = fhxVar.N(f);
                                }
                                curVar = new cur(iN, i29, (byte) 1);
                            }
                        }
                        List listJ4 = fhxVar.j(stu.BottomBar, new gh5(true, -502652347, new y3s(curVar, function3, HttpConstants.CR)));
                        final ArrayList arrayList6 = new ArrayList(listJ4.size());
                        int size8 = listJ4.size();
                        for (int i30 = 0; i30 < size8; i30++) {
                            arrayList6.add(((znk) listJ4.get(i30)).S(jA));
                        }
                        if (arrayList6.isEmpty()) {
                            j = jA;
                            obj5 = null;
                        } else {
                            obj5 = arrayList6.get(0);
                            int i31 = ((jdq) obj5).c;
                            int size9 = arrayList6.size() - 1;
                            if (1 <= size9) {
                                int i32 = 1;
                                while (true) {
                                    Object obj15 = arrayList6.get(i32);
                                    j = jA;
                                    int i33 = ((jdq) obj15).c;
                                    if (i31 < i33) {
                                        i31 = i33;
                                        obj5 = obj15;
                                    }
                                    if (i32 == size9) {
                                        break;
                                    }
                                    i32++;
                                    jA = j;
                                }
                            } else {
                                j = jA;
                            }
                        }
                        jdq jdqVar5 = (jdq) obj5;
                        Integer numValueOf2 = jdqVar5 != null ? Integer.valueOf(jdqVar5.c) : null;
                        if (curVar != null) {
                            int i34 = curVar.c;
                            numValueOf = Integer.valueOf(numValueOf2 == null ? g430Var2.c(fhxVar) + fhxVar.N(f) + i34 : fhxVar.N(f) + numValueOf2.intValue() + i34);
                        } else {
                            numValueOf = null;
                        }
                        if (i19 != 0) {
                            iIntValue = i19 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : g430Var2.c(fhxVar));
                        } else {
                            iIntValue = 0;
                        }
                        gog gogVar = new gog(g430Var2, fhxVar);
                        cso csoVar = new cso(ut3.Z(gogVar, fhxVar.getLayoutDirection()), arrayList3.isEmpty() ? gogVar.d() : 0.0f, ut3.Y(gogVar, fhxVar.getLayoutDirection()), (arrayList6.isEmpty() || numValueOf2 == null) ? gogVar.a() : fhxVar.p0(numValueOf2.intValue()));
                        qtu qtuVar2 = qtuVar;
                        qtuVar2.e(csoVar);
                        long j2 = j;
                        int i35 = iG - i10;
                        List listJ5 = fhxVar.j(stu.MainContent, new gh5(true, -574531306, new y3s(gh5Var2, qtuVar2, (byte) 14)));
                        final cur curVar2 = curVar;
                        final ArrayList arrayList7 = new ArrayList(listJ5.size());
                        int size10 = listJ5.size();
                        int i36 = 0;
                        while (i36 < size10) {
                            arrayList7.add(((znk) listJ5.get(i36)).S(b96.a(j2, 0, 0, 0, i35, 7)));
                            i36++;
                            numValueOf2 = numValueOf2;
                            iIntValue = iIntValue;
                        }
                        final Integer num = numValueOf2;
                        final int i37 = iIntValue;
                        final Integer num2 = numValueOf;
                        return ook.w0(fhxVar, iH, iG, new Function1() { // from class: ltu
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj16) {
                                int i38;
                                idq idqVar = (idq) obj16;
                                ArrayList arrayList8 = arrayList7;
                                int size11 = arrayList8.size();
                                for (int i39 = 0; i39 < size11; i39++) {
                                    idqVar.h((jdq) arrayList8.get(i39), 0, i10, 0.0f);
                                }
                                ArrayList arrayList9 = arrayList3;
                                int size12 = arrayList9.size();
                                for (int i40 = 0; i40 < size12; i40++) {
                                    idqVar.h((jdq) arrayList9.get(i40), 0, 0, 0.0f);
                                }
                                ArrayList arrayList10 = arrayList5;
                                int size13 = arrayList10.size();
                                int i41 = 0;
                                while (true) {
                                    i38 = iG;
                                    if (i41 >= size13) {
                                        break;
                                    }
                                    idqVar.h((jdq) arrayList10.get(i41), 0, i38 - i37, 0.0f);
                                    i41++;
                                }
                                ArrayList arrayList11 = arrayList6;
                                int size14 = arrayList11.size();
                                for (int i42 = 0; i42 < size14; i42++) {
                                    jdq jdqVar6 = (jdq) arrayList11.get(i42);
                                    Integer num3 = num;
                                    idqVar.h(jdqVar6, 0, i38 - (num3 != null ? num3.intValue() : 0), 0.0f);
                                }
                                ArrayList arrayList12 = arrayList4;
                                int size15 = arrayList12.size();
                                for (int i43 = 0; i43 < size15; i43++) {
                                    jdq jdqVar7 = (jdq) arrayList12.get(i43);
                                    cur curVar3 = curVar2;
                                    int i44 = curVar3 != null ? curVar3.b : 0;
                                    Integer num4 = num2;
                                    idqVar.h(jdqVar7, i44, i38 - (num4 != null ? num4.intValue() : 0), 0.0f);
                                }
                                return Unit.a;
                            }
                        });
                    }
                };
                wceVar.R0(function4);
                objO1 = function4;
            }
            jq6.k(null, (Function2) objO1, wceVar, 0, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i, gh5Var, gh5Var2, gh5Var3, function2, g430Var, function3, i2) { // from class: ktu
                public final /* synthetic */ byte b;
                public final /* synthetic */ gh5 c;
                public final /* synthetic */ gh5 d;
                public final /* synthetic */ gh5 e;
                public final /* synthetic */ Function2 f;
                public final /* synthetic */ g430 g;
                public final /* synthetic */ Function2 h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(24577);
                    rtu.c(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
