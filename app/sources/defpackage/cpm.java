package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cpm {
    public static final bx9 a = new bx9(new m4m((byte) 15), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x011c  */
    /* JADX WARN: Code duplicated, block: B:85:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void a(final bs bsVar, final boolean z, q9v q9vVar, final Function0 function0, final Function0 function1, final gh5 gh5Var, final gh5 gh5Var2, final gh5 gh5Var3, rk5 rk5Var, final int i, final int i2) {
        int i3;
        q9v q9vVar2;
        int i4;
        byte b;
        byte b2;
        boolean z2;
        final q9v q9vVar3;
        f6s f6sVarE;
        q9v q9vVar4;
        float fA;
        q9v p9vVar;
        q9v q9vVar5;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1789440205);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                q9vVar2 = q9vVar;
                i3 |= wceVar.h(q9vVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(function0)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (wceVar.j(gh5Var)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i7;
            }
            if ((i & 1572864) == 0) {
                if (wceVar.j(gh5Var2)) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            if ((12582912 & i) == 0) {
                if (wceVar.j(gh5Var3)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            i4 = i3;
            b = 0;
            b2 = 1;
            if ((i4 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i10 != 0) {
                    q9vVar4 = null;
                } else {
                    q9vVar4 = q9vVar2;
                }
                WeakHashMap weakHashMap = p530.x;
                fA = uq50.j(wsy.a(wceVar).e, wceVar).a() + y29.G;
                if (z) {
                    p9vVar = new p9v(fA);
                } else {
                    p9vVar = o9v.a;
                }
                q9vVar5 = p9vVar;
                bsVar.a(q9vVar5, null, null, null, szr.K(-1086677881, wceVar, new zom(gh5Var, b)), wceVar, 1572864 | ((i4 << 21) & 29360128), 62);
                if (q9vVar4 != null) {
                    q9vVar5 = q9vVar4;
                }
                bsVar.d(q9vVar5, null, null, null, szr.K(727934459, wceVar, new ube(z, function0, gh5Var2, b2)), wceVar, 24576 | ((i4 << 15) & 458752), 14);
                bsVar.b(b(wceVar), szr.K(-2078446811, wceVar, new ube(z, function1, gh5Var3, (byte) 2)), wceVar, ((i4 << 9) & 7168) | 384);
                q9vVar3 = q9vVar4;
            } else {
                wceVar.w0();
                q9vVar3 = q9vVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: apm
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        cpm.a(bsVar, z, q9vVar3, function0, function1, gh5Var, gh5Var2, gh5Var3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        q9vVar2 = q9vVar;
        if ((i & 3072) == 0) {
            if (wceVar.j(function0)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i & 24576) == 0) {
            if (wceVar.j(function1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (wceVar.j(gh5Var)) {
                i7 = 131072;
            } else {
                i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i3 |= i7;
        }
        if ((i & 1572864) == 0) {
            if (wceVar.j(gh5Var2)) {
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i6 = 524288;
            }
            i3 |= i6;
        }
        if ((12582912 & i) == 0) {
            if (wceVar.j(gh5Var3)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i3 |= i5;
        }
        i4 = i3;
        b = 0;
        b2 = 1;
        if ((i4 & 4793491) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i10 != 0) {
                q9vVar4 = null;
            } else {
                q9vVar4 = q9vVar2;
            }
            WeakHashMap weakHashMap2 = p530.x;
            fA = uq50.j(wsy.a(wceVar).e, wceVar).a() + y29.G;
            if (z) {
                p9vVar = new p9v(fA);
            } else {
                p9vVar = o9v.a;
            }
            q9vVar5 = p9vVar;
            bsVar.a(q9vVar5, null, null, null, szr.K(-1086677881, wceVar, new zom(gh5Var, b)), wceVar, 1572864 | ((i4 << 21) & 29360128), 62);
            if (q9vVar4 != null) {
                q9vVar5 = q9vVar4;
            }
            bsVar.d(q9vVar5, null, null, null, szr.K(727934459, wceVar, new ube(z, function0, gh5Var2, b2)), wceVar, 24576 | ((i4 << 15) & 458752), 14);
            bsVar.b(b(wceVar), szr.K(-2078446811, wceVar, new ube(z, function1, gh5Var3, (byte) 2)), wceVar, ((i4 << 9) & 7168) | 384);
            q9vVar3 = q9vVar4;
        } else {
            wceVar.w0();
            q9vVar3 = q9vVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: apm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cpm.a(bsVar, z, q9vVar3, function0, function1, gh5Var, gh5Var2, gh5Var3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final n9v b(rk5 rk5Var) {
        return new n9v(1, ((fp9) ((wce) rk5Var).n(a)).b);
    }

    public static final o7l c(o7l o7lVar, wce wceVar) {
        o7lVar.getClass();
        WeakHashMap weakHashMap = p530.x;
        return ut3.J0(p45.j0(o7lVar, new hb10(wsy.a(wceVar).e, wsy.a(wceVar).c)), 0.0f, 0.0f, 0.0f, y29.G, 7);
    }
}
