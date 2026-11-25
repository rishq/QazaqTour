package defpackage;

import com.google.android.gms.internal.ads.zzhs;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gm60 implements ct60 {
    public final byte c;
    public xt60 e;
    public int f;
    public ix60 g;
    public we50 h;
    public byte i;
    public o470 j;
    public r670[] k;
    public long l;
    public long m;
    public boolean o;
    public boolean p;
    public z570 r;
    public final Object b = new Object();
    public final f000 d = new f000((byte) 27);
    public long n = Long.MIN_VALUE;
    public ci40 q = ci40.a;

    /* JADX WARN: Multi-variable type inference failed */
    public gm60(int i) {
        this.c = i;
    }

    public abstract void A(boolean z, boolean z2);

    public abstract void B(long j, boolean z);

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract void g(r670[] r670VarArr, long j, long j2, z270 z270Var);

    public final void h(r670[] r670VarArr, o470 o470Var, long j, long j2, z270 z270Var) {
        i150.f(!this.o);
        this.j = o470Var;
        if (this.n == Long.MIN_VALUE) {
            this.n = j;
        }
        this.k = r670VarArr;
        this.l = j2;
        g(r670VarArr, j, j2, z270Var);
    }

    public abstract void l(float f, float f2);

    public final boolean m() {
        return this.n == Long.MIN_VALUE;
    }

    public String n() {
        return "MediaCodecAudioRenderer";
    }

    public abstract void o(long j, long j2);

    public abstract boolean p();

    public abstract boolean q();

    public abstract int r(r670 r670Var);

    public final int s(f000 f000Var, vj60 vj60Var, int i) {
        o470 o470Var = this.j;
        o470Var.getClass();
        int iB = o470Var.b(f000Var, vj60Var, i);
        if (iB == -4) {
            if (vj60Var.b(4)) {
                this.n = Long.MIN_VALUE;
                return this.o ? -4 : -3;
            }
            long j = vj60Var.f + this.l;
            vj60Var.f = j;
            this.n = Math.max(this.n, j);
            return iB;
        }
        if (iB == -5) {
            r670 r670Var = (r670) f000Var.c;
            r670Var.getClass();
            long j2 = r670Var.r;
            if (j2 != Long.MAX_VALUE) {
                r570 r570Var = new r570(r670Var);
                r570Var.q = j2 + this.l;
                f000Var.c = new r670(r570Var);
                return -5;
            }
        }
        return iB;
    }

    public final zzhs t(Exception exc, r670 r670Var, boolean z, int i) {
        int iR;
        if (r670Var == null || this.p) {
            iR = 4;
        } else {
            this.p = true;
            try {
                iR = r(r670Var) & 7;
                this.p = false;
            } catch (zzhs unused) {
                this.p = false;
                iR = 4;
            } catch (Throwable th) {
                this.p = false;
                throw th;
            }
        }
        return new zzhs(1, exc, i, n(), this.f, r670Var, r670Var == null ? 4 : iR, z);
    }

    public final we50 u() {
        we50 we50Var = this.h;
        we50Var.getClass();
        return we50Var;
    }

    public js60 v() {
        return null;
    }

    public final void w() {
        this.e.getClass();
    }

    public final void x() {
        synchronized (this.b) {
            this.r = null;
        }
    }

    public abstract void z();

    public void y() {
    }
}
