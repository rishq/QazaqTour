package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.google.android.gms.internal.ads.zzaz;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vq20 implements uq20, uz30 {
    public final int a;
    public long b;
    public int c;
    public long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public vq20(e7c e7cVar, jbz jbzVar, xq20 xq20Var, String str, int i) throws ParserException {
        this.e = e7cVar;
        this.f = jbzVar;
        this.g = xq20Var;
        int i2 = xq20Var.a;
        int i3 = xq20Var.b;
        int i4 = (xq20Var.d * i2) / 8;
        int i5 = xq20Var.c;
        if (i5 != i4) {
            throw ParserException.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.a = iMax;
        nud nudVar = new nud();
        nudVar.n = b4l.n("audio/wav");
        nudVar.o = b4l.n(str);
        nudVar.i = i7;
        nudVar.j = i7;
        nudVar.p = iMax;
        nudVar.I = i2;
        int i8 = xq20Var.e;
        nudVar.J = i8 == 0 ? -1 : i8 << 2;
        nudVar.K = i3;
        nudVar.L = i;
        this.h = new a(nudVar);
    }

    @Override // defpackage.uz30
    public void a(long j) {
        this.b = j;
        this.c = 0;
        this.d = 0L;
    }

    @Override // defpackage.uq20
    public void b(int i, long j) {
        yq20 yq20Var = new yq20((xq20) this.g, 1, i, j);
        ((e7c) this.e).m(yq20Var);
        jbz jbzVar = (jbz) this.f;
        jbzVar.d((a) this.h);
        jbzVar.f(yq20Var.e);
    }

    @Override // defpackage.uq20
    public void c(long j) {
        this.b = j;
        this.c = 0;
        this.d = 0L;
    }

    @Override // defpackage.uq20
    public boolean d(d7c d7cVar, long j) {
        Object obj;
        int i;
        int i2;
        long j2 = j;
        while (true) {
            obj = this.f;
            if (j2 <= 0 || (i = this.c) >= (i2 = this.a)) {
                break;
            }
            int iC = ((jbz) obj).c(d7cVar, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.c += iC;
                j2 -= (long) iC;
            }
        }
        xq20 xq20Var = (xq20) this.g;
        int i3 = xq20Var.c;
        int i4 = this.c / i3;
        if (i4 > 0) {
            long j3 = this.b;
            long j4 = this.d;
            long j5 = xq20Var.b;
            String str = va20.a;
            long jX = j3 + va20.X(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.c - i5;
            ((jbz) obj).a(jX, 1, i5, i6, null);
            this.d += (long) i4;
            this.c = i6;
        }
        return j2 <= 0;
    }

    @Override // defpackage.uz30
    public void e(int i, long j) {
        ((es30) this.e).w(new wz30((mop) this.g, 1, i, j));
        ((xs30) this.f).f((r670) this.h);
    }

    @Override // defpackage.uz30
    public boolean f(ds30 ds30Var, long j) {
        Object obj;
        int i;
        int i2;
        long j2 = j;
        while (true) {
            obj = this.f;
            if (j2 <= 0 || (i = this.c) >= (i2 = this.a)) {
                break;
            }
            int iD = ((xs30) obj).d(ds30Var, (int) Math.min(i2 - i, j2), true);
            if (iD == -1) {
                j2 = 0;
            } else {
                this.c += iD;
                j2 -= (long) iD;
            }
        }
        mop mopVar = (mop) this.g;
        int i3 = this.c;
        int i4 = mopVar.c;
        int i5 = i3 / i4;
        if (i5 > 0) {
            long jV = this.b + vi50.v(this.d, 1000000L, mopVar.b, RoundingMode.DOWN);
            int i6 = i5 * i4;
            int i7 = this.c - i6;
            ((xs30) obj).c(jV, 1, i6, i7, null);
            this.d += (long) i5;
            this.c = i7;
        }
        return j2 <= 0;
    }

    public vq20(es30 es30Var, xs30 xs30Var, mop mopVar, String str, int i) throws zzaz {
        this.e = es30Var;
        this.f = xs30Var;
        this.g = mopVar;
        int i2 = mopVar.a;
        int i3 = mopVar.b;
        int i4 = mopVar.d * i2;
        int i5 = mopVar.c;
        int i6 = i4 / 8;
        if (i5 == i6) {
            int i7 = i3 * i6;
            int i8 = i7 * 8;
            int iMax = Math.max(i6, i7 / 10);
            this.a = iMax;
            r570 r570Var = new r570();
            r570Var.a("audio/wav");
            r570Var.c(str);
            r570Var.g = i8;
            r570Var.h = i8;
            r570Var.m = iMax;
            r570Var.B = i2;
            r570Var.C = i3;
            r570Var.D = i;
            this.h = new r670(r570Var);
            return;
        }
        throw zzaz.a(null, "Expected block size: " + i6 + "; got: " + i5);
    }
}
