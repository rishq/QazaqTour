package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fk1 {
    public static final o7l a;
    public static final o7l b;
    public static final f5d c;

    static {
        l7l l7lVar = l7l.b;
        a = phw.r(l7lVar, 12.0f);
        b = phw.r(phw.c(l7lVar, 1.0f), 68.0f);
        c = new f5d();
    }

    public static final void a(long j, long j2, float f, aso asoVar, g430 g430Var, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar;
        ejs ejsVar = bb20.k;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1222317265);
        if ((i & 6) == 0) {
            i2 = (wceVar2.g(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.g(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(asoVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(ejsVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(g430Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(gh5Var) ? 8388608 : 4194304;
        }
        byte b2 = 0;
        if (wceVar2.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            int i3 = i2 << 6;
            wceVar = wceVar2;
            eo1.h(o7lVar2, ejsVar, j, j2, null, f, szr.K(-1628734195, wceVar2, new bk1(g430Var, asoVar, gh5Var, b2)), wceVar, ((i2 >> 18) & 14) | 1572864 | ((i2 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | ((i2 << 9) & 458752), 16);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ck1(j, j2, f, asoVar, g430Var, o7lVar, gh5Var, i);
        }
    }

    public static final void b(o7l o7lVar, final long j, long j2, final float f, aso asoVar, final gh5 gh5Var, rk5 rk5Var, final int i) {
        final o7l o7lVar2;
        final long j3;
        final aso asoVar2;
        aso asoVar3;
        o7l o7lVar3;
        int i2;
        long j4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2030536439);
        int i3 = i | 6;
        if ((i & 48) == 0) {
            i3 |= wceVar.g(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.e(f) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i) == 0) {
            i4 |= wceVar.j(gh5Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                long jB = u05.b(j, wceVar);
                asoVar3 = yj1.a;
                o7lVar3 = l7l.b;
                i2 = i4 & (-897);
                j4 = jB;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar;
                asoVar3 = asoVar;
                i2 = i4 & (-897);
                j4 = j2;
            }
            wceVar.x();
            int i5 = i2 >> 3;
            a(j, j4, f, asoVar3, c, o7lVar3, gh5Var, wceVar, (i5 & 7168) | (i5 & 14) | 221184 | (i5 & 896) | ((i2 << 18) & 3670016) | ((i2 << 6) & 29360128));
            o7lVar2 = o7lVar3;
            asoVar2 = asoVar3;
            j3 = j4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            j3 = j2;
            asoVar2 = asoVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ak1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fk1.b(o7lVar2, j, j3, f, asoVar2, gh5Var, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final gh5 gh5Var, final g430 g430Var, final o7l o7lVar, final Function2 function2, final y3e y3eVar, final long j, final long j2, final float f, rk5 rk5Var, final int i) {
        int i2;
        g430 g430Var2;
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(138090236);
        if ((i & 6) == 0) {
            i2 = (wceVar2.j(gh5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            g430Var2 = g430Var;
            i2 |= wceVar2.h(g430Var2) ? 32 : 16;
        } else {
            g430Var2 = g430Var;
        }
        if ((i & 384) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(y3eVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.g(j) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.g(j2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.e(f) ? 8388608 : 4194304;
        }
        if (wceVar2.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            int i3 = i2 >> 15;
            int i4 = i2 << 12;
            wceVar = wceVar2;
            a(j, j2, f, yj1.a, g430Var2, o7lVar2, szr.K(-2019867954, wceVar2, new pk(function2, gh5Var, y3eVar, (byte) 3)), wceVar, (i3 & 896) | (i3 & 14) | 12610560 | (i3 & SyslogConstants.LOG_ALERT) | (458752 & i4) | (i4 & 3670016));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: dk1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fk1.c(gh5Var, g430Var, o7lVar, function2, y3eVar, j, j2, f, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(final gh5 gh5Var, o7l o7lVar, final Function2 function2, y3e y3eVar, final long j, long j2, final float f, rk5 rk5Var, final int i, final int i2) {
        int i3;
        final o7l o7lVar2;
        final y3e y3eVar2;
        final long jB;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-350082398);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i | 48;
        } else {
            i3 = i | (wceVar.h(o7lVar) ? 32 : 16);
        }
        int i6 = i3 | 3072 | (wceVar.g(j) ? 16384 : 8192) | AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (wceVar.t0(i6 & 1, (599187 & i6) != 599186)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if (i5 != 0) {
                    o7lVar = l7l.b;
                }
                gh5 gh5Var2 = keh.a;
                jB = u05.b(j, wceVar);
                y3eVar2 = gh5Var2;
                i4 = i6 & (-458753);
            } else {
                wceVar.w0();
                i4 = i6 & (-458753);
                y3eVar2 = y3eVar;
                jB = j2;
            }
            o7lVar2 = o7lVar;
            wceVar.x();
            int i7 = i4 << 3;
            c(gh5Var, c, o7lVar2, function2, y3eVar2, j, jB, f, wceVar, (i7 & 458752) | (i7 & 896) | 27702 | 12582912);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            y3eVar2 = y3eVar;
            jB = j2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(o7lVar2, function2, y3eVar2, j, jB, f, i, i2) { // from class: zj1
                public final /* synthetic */ o7l c;
                public final /* synthetic */ Function2 d;
                public final /* synthetic */ y3e e;
                public final /* synthetic */ long f;
                public final /* synthetic */ long g;
                public final /* synthetic */ float h;
                public final /* synthetic */ byte i;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1573255);
                    fk1.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0, this.i);
                    return Unit.a;
                }
            };
        }
    }
}
