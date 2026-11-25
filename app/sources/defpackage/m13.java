package defpackage;

import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgwz;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m13 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public m13(zq3 zq3Var) {
        this.c = 0;
        Charset charset = ai60.a;
        if (zq3Var == null) {
            k530.j("input");
            throw null;
        }
        this.d = zq3Var;
        zq3Var.b = this;
    }

    public static final void A(int i) throws zzgwz {
        if ((i & 7) == 0) {
            return;
        }
        vf30.j("Failed to parse the message.");
    }

    public static final void z(int i) throws zzgwz {
        if ((i & 3) == 0) {
            return;
        }
        vf30.j("Failed to parse the message.");
    }

    public long B() {
        int i = this.b;
        if (i == 0) {
            ea20.f();
            return 0L;
        }
        long[] jArr = (long[]) this.d;
        int i2 = this.a;
        long j = jArr[i2];
        this.a = this.c & (i2 + 1);
        this.b = i - 1;
        return j;
    }

    public int C() {
        int iQ = this.c;
        if (iQ != 0) {
            this.a = iQ;
            this.c = 0;
        } else {
            iQ = ((zq3) this.d).q();
            this.a = iQ;
        }
        if (iQ == 0 || iQ == this.b) {
            return Integer.MAX_VALUE;
        }
        return iQ >>> 3;
    }

    public bh60 D() throws zzgwy {
        y(2);
        return ((zq3) this.d).x();
    }

    public void E(zh60 zh60Var) throws zzgwz {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                zh60Var.add(Boolean.valueOf(zq3Var.d()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            this.c = iQ;
            return;
        }
        if (i != 2) {
            vf30.c();
            return;
        }
        int iJ = zq3Var.j() + zq3Var.r();
        do {
            zh60Var.add(Boolean.valueOf(zq3Var.d()));
        } while (zq3Var.j() < iJ);
        x(iJ);
    }

    public void F(zh60 zh60Var) throws zzgwy {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        if ((this.a & 7) != 2) {
            vf30.c();
            return;
        }
        do {
            zh60Var.add(D());
            if (zq3Var.c()) {
                return;
            } else {
                iQ = zq3Var.q();
            }
        } while (iQ == this.a);
        this.c = iQ;
    }

    public void G(zh60 zh60Var) throws zzgwz {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                zh60Var.add(Double.valueOf(zq3Var.h()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            this.c = iQ;
            return;
        }
        if (i != 2) {
            vf30.c();
            return;
        }
        int iR = zq3Var.r();
        A(iR);
        int iJ = zq3Var.j() + iR;
        do {
            zh60Var.add(Double.valueOf(zq3Var.h()));
        } while (zq3Var.j() < iJ);
    }

    public void H(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    sh60Var.n(zq3Var.l());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                sh60Var.n(zq3Var.l());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.l()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.l()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void I(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iR = zq3Var.r();
                z(iR);
                int iJ = zq3Var.j() + iR;
                do {
                    sh60Var.n(zq3Var.m());
                } while (zq3Var.j() < iJ);
                return;
            }
            if (i2 != 5) {
                vf30.c();
                return;
            }
            do {
                sh60Var.n(zq3Var.m());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iR2 = zq3Var.r();
                z(iR2);
                int iJ2 = zq3Var.j() + iR2;
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.m()));
                } while (zq3Var.j() < iJ2);
                return;
            }
            if (i3 != 5) {
                vf30.c();
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.m()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public synchronized g30 a() {
        g30 g30Var;
        try {
            int i = this.b + 1;
            this.b = i;
            int i2 = this.c;
            if (i2 > 0) {
                g30[] g30VarArr = (g30[]) this.d;
                int i3 = i2 - 1;
                this.c = i3;
                g30Var = g30VarArr[i3];
                g30Var.getClass();
                ((g30[]) this.d)[this.c] = null;
            } else {
                g30 g30Var2 = new g30(new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM], 0);
                g30[] g30VarArr2 = (g30[]) this.d;
                if (i > g30VarArr2.length) {
                    this.d = (g30[]) Arrays.copyOf(g30VarArr2, g30VarArr2.length * 2);
                }
                g30Var = g30Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g30Var;
    }

    public n13 b() {
        return ((n13[]) this.d)[this.a];
    }

    public int c(int i) {
        return ((rao) this.d).d[this.b + i];
    }

    public Object d(int i) {
        return ((rao) this.d).f[this.c + i];
    }

    public byte[][] e(int i, int i2) {
        int i3 = this.b * i2;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, this.c * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = ((n13[]) this.d)[i4 / i2].a;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public synchronized void f(kl8 kl8Var) {
        while (kl8Var != null) {
            g30[] g30VarArr = (g30[]) this.d;
            int i = this.c;
            this.c = i + 1;
            g30 g30Var = (g30) kl8Var.d;
            g30Var.getClass();
            g30VarArr[i] = g30Var;
            this.b--;
            kl8Var = (kl8) kl8Var.e;
            if (kl8Var == null || ((g30) kl8Var.d) == null) {
                kl8Var = null;
            }
        }
    }

    public synchronized void g(int i) {
        boolean z = i < this.a;
        this.a = i;
        if (z) {
            h();
        }
    }

    public synchronized void h() {
        int iMax = Math.max(0, va20.g(this.a, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) - this.b);
        int i = this.c;
        if (iMax >= i) {
            return;
        }
        Arrays.fill((g30[]) this.d, iMax, i, (Object) null);
        this.c = iMax;
    }

    public void i(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof gi60;
        int i = this.a;
        if (z) {
            gi60 gi60Var = (gi60) zh60Var;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iR = zq3Var.r();
                A(iR);
                int iJ = zq3Var.j() + iR;
                do {
                    gi60Var.n(zq3Var.s());
                } while (zq3Var.j() < iJ);
                return;
            }
            do {
                gi60Var.n(zq3Var.s());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iR2 = zq3Var.r();
                A(iR2);
                int iJ2 = zq3Var.j() + iR2;
                do {
                    zh60Var.add(Long.valueOf(zq3Var.s()));
                } while (zq3Var.j() < iJ2);
                return;
            }
            do {
                zh60Var.add(Long.valueOf(zq3Var.s()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void j(zh60 zh60Var) throws zzgwz {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iR = zq3Var.r();
            z(iR);
            int iJ = zq3Var.j() + iR;
            do {
                zh60Var.add(Float.valueOf(zq3Var.i()));
            } while (zq3Var.j() < iJ);
            return;
        }
        if (i != 5) {
            vf30.c();
            return;
        }
        do {
            zh60Var.add(Float.valueOf(zq3Var.i()));
            if (zq3Var.c()) {
                return;
            } else {
                iQ = zq3Var.q();
            }
        } while (iQ == this.a);
        this.c = iQ;
    }

    public void k(zh60 zh60Var, xi60 xi60Var, jh60 jh60Var) throws zzgwy {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        int i = this.a;
        if ((i & 7) != 3) {
            vf30.c();
            return;
        }
        do {
            rh60 rh60VarC = xi60Var.c();
            v(rh60VarC, xi60Var, jh60Var);
            xi60Var.a(rh60VarC);
            zh60Var.add(rh60VarC);
            if (zq3Var.c() || this.c != 0) {
                return;
            } else {
                iQ = zq3Var.q();
            }
        } while (iQ == i);
        this.c = iQ;
    }

    public void l(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    sh60Var.n(zq3Var.n());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                sh60Var.n(zq3Var.n());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.n()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.n()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void m(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof gi60;
        int i = this.a;
        if (z) {
            gi60 gi60Var = (gi60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    gi60Var.n(zq3Var.t());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                gi60Var.n(zq3Var.t());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Long.valueOf(zq3Var.t()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Long.valueOf(zq3Var.t()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void n(zh60 zh60Var, xi60 xi60Var, jh60 jh60Var) throws zzgwz {
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        int i = this.a;
        if ((i & 7) != 2) {
            vf30.c();
            return;
        }
        do {
            rh60 rh60VarC = xi60Var.c();
            w(rh60VarC, xi60Var, jh60Var);
            xi60Var.a(rh60VarC);
            zh60Var.add(rh60VarC);
            if (zq3Var.c() || this.c != 0) {
                return;
            } else {
                iQ = zq3Var.q();
            }
        } while (iQ == i);
        this.c = iQ;
    }

    public void o(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iR = zq3Var.r();
                z(iR);
                int iJ = zq3Var.j() + iR;
                do {
                    sh60Var.n(zq3Var.o());
                } while (zq3Var.j() < iJ);
                return;
            }
            if (i2 != 5) {
                vf30.c();
                return;
            }
            do {
                sh60Var.n(zq3Var.o());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iR2 = zq3Var.r();
                z(iR2);
                int iJ2 = zq3Var.j() + iR2;
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.o()));
                } while (zq3Var.j() < iJ2);
                return;
            }
            if (i3 != 5) {
                vf30.c();
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.o()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void p(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof gi60;
        int i = this.a;
        if (z) {
            gi60 gi60Var = (gi60) zh60Var;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iR = zq3Var.r();
                A(iR);
                int iJ = zq3Var.j() + iR;
                do {
                    gi60Var.n(zq3Var.u());
                } while (zq3Var.j() < iJ);
                return;
            }
            do {
                gi60Var.n(zq3Var.u());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iR2 = zq3Var.r();
                A(iR2);
                int iJ2 = zq3Var.j() + iR2;
                do {
                    zh60Var.add(Long.valueOf(zq3Var.u()));
                } while (zq3Var.j() < iJ2);
                return;
            }
            do {
                zh60Var.add(Long.valueOf(zq3Var.u()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void q(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    sh60Var.n(zq3Var.p());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                sh60Var.n(zq3Var.p());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.p()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.p()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void r(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof gi60;
        int i = this.a;
        if (z) {
            gi60 gi60Var = (gi60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    gi60Var.n(zq3Var.v());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                gi60Var.n(zq3Var.v());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Long.valueOf(zq3Var.v()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Long.valueOf(zq3Var.v()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void s(zh60 zh60Var, boolean z) throws zzgwy {
        String strY;
        int iQ;
        zq3 zq3Var = (zq3) this.d;
        if ((this.a & 7) != 2) {
            vf30.c();
            return;
        }
        do {
            if (z) {
                y(2);
                strY = zq3Var.z();
            } else {
                y(2);
                strY = zq3Var.y();
            }
            zh60Var.add(strY);
            if (zq3Var.c()) {
                return;
            } else {
                iQ = zq3Var.q();
            }
        } while (iQ == this.a);
        this.c = iQ;
    }

    public void t(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof sh60;
        int i = this.a;
        if (z) {
            sh60 sh60Var = (sh60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    sh60Var.n(zq3Var.r());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                sh60Var.n(zq3Var.r());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Integer.valueOf(zq3Var.r()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Integer.valueOf(zq3Var.r()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void u(zh60 zh60Var) throws zzgwz {
        int iQ;
        int iQ2;
        zq3 zq3Var = (zq3) this.d;
        boolean z = zh60Var instanceof gi60;
        int i = this.a;
        if (z) {
            gi60 gi60Var = (gi60) zh60Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vf30.c();
                    return;
                }
                int iJ = zq3Var.j() + zq3Var.r();
                do {
                    gi60Var.n(zq3Var.w());
                } while (zq3Var.j() < iJ);
                x(iJ);
                return;
            }
            do {
                gi60Var.n(zq3Var.w());
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ2 = zq3Var.q();
                }
            } while (iQ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vf30.c();
                    return;
                }
                int iJ2 = zq3Var.j() + zq3Var.r();
                do {
                    zh60Var.add(Long.valueOf(zq3Var.w()));
                } while (zq3Var.j() < iJ2);
                x(iJ2);
                return;
            }
            do {
                zh60Var.add(Long.valueOf(zq3Var.w()));
                if (zq3Var.c()) {
                    return;
                } else {
                    iQ = zq3Var.q();
                }
            } while (iQ == this.a);
            iQ2 = iQ;
        }
        this.c = iQ2;
    }

    public void v(Object obj, xi60 xi60Var, jh60 jh60Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            xi60Var.d(obj, this, jh60Var);
            if (this.a != this.b) {
                throw new zzgwz("Failed to parse the message.");
            }
            this.b = i;
        } catch (Throwable th) {
            this.b = i;
            throw th;
        }
    }

    public void w(Object obj, xi60 xi60Var, jh60 jh60Var) throws zzgwz {
        zq3 zq3Var = (zq3) this.d;
        int iR = zq3Var.r();
        if (zq3Var.a >= 100) {
            vf30.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iK = zq3Var.k(iR);
        zq3Var.a++;
        xi60Var.d(obj, this, jh60Var);
        zq3Var.A();
        zq3Var.a--;
        zq3Var.B(iK);
    }

    public void x(int i) throws zzgwz {
        if (((zq3) this.d).j() == i) {
            return;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public void y(int i) throws zzgwy {
        if ((this.a & 7) == i) {
            return;
        }
        vf30.c();
    }

    public m13() {
        this.c = 0;
        this.d = new g30[100];
    }
}
