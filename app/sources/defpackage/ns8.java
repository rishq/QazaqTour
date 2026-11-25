package defpackage;

import android.view.Surface;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ns8 implements oi20 {
    public final oh20 a;
    public final ph20 b;
    public final vh20 c;
    public final ArrayDeque d;
    public final i5d e;
    public Surface f;
    public a g;
    public long h;
    public ni20 i;
    public Executor j;
    public mh20 k;

    public ns8(oh20 oh20Var, ph20 ph20Var, h3y h3yVar) {
        this.a = oh20Var;
        this.b = ph20Var;
        oh20Var.k = h3yVar;
        i5d i5dVar = new i5d(new au6(oh20Var, (byte) 9));
        this.e = i5dVar;
        this.c = new vh20(new zk60(this), oh20Var, ph20Var, i5dVar);
        this.d = new ArrayDeque();
        this.g = new a(new nud());
        this.h = -9223372036854775807L;
        this.i = ni20.a;
        this.j = new ks8((byte) 0);
        this.k = new ls8();
    }

    @Override // defpackage.oi20
    public final boolean a() {
        return true;
    }

    @Override // defpackage.oi20
    public final boolean b() {
        vh20 vh20Var = this.c;
        long j = vh20Var.k;
        return j != -9223372036854775807L && vh20Var.j == j;
    }

    @Override // defpackage.oi20
    public final void c(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oi20
    public final void d() {
        vh20 vh20Var = this.c;
        long j = vh20Var.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            vh20Var.i = Long.MIN_VALUE;
            vh20Var.j = Long.MIN_VALUE;
        }
        vh20Var.k = j;
    }

    @Override // defpackage.oi20
    public final void e(a aVar, long j, int i, List list) {
        ln1.F(list.isEmpty());
        int i2 = aVar.w;
        int i3 = aVar.x;
        a aVar2 = this.g;
        int i4 = aVar2.w;
        vh20 vh20Var = this.c;
        if (i2 != i4 || i3 != aVar2.x) {
            quy quyVar = vh20Var.d;
            long j2 = vh20Var.i;
            quyVar.a(j2 == -9223372036854775807L ? 0L : j2 + 1, new pi20(i2, i3));
        }
        float f = aVar.B;
        if (f != this.g.B) {
            i5d i5dVar = this.e;
            i5dVar.f = f;
            i5dVar.a.c();
            i5dVar.b.c();
            i5dVar.c = false;
            i5dVar.d = -9223372036854775807L;
            i5dVar.e = 0;
            i5dVar.c();
        }
        this.g = aVar;
        if (j != this.h) {
            if (vh20Var.f.c == 0) {
                vh20Var.b.e(i);
                vh20Var.m = j;
            } else {
                quy quyVar2 = vh20Var.e;
                long j3 = vh20Var.i;
                quyVar2.a(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // defpackage.oi20
    public final void f(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oi20
    public final void g(spk spkVar, ng9 ng9Var) {
        this.i = spkVar;
        this.j = ng9Var;
    }

    @Override // defpackage.oi20
    public final boolean h(boolean z) {
        return this.a.b(z);
    }

    @Override // defpackage.oi20
    public final void i() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oi20
    public final boolean j(a aVar) {
        return true;
    }

    @Override // defpackage.oi20
    public final void k() {
        oh20 oh20Var = this.a;
        if (oh20Var.e == 0) {
            oh20Var.e = 1;
        }
    }

    @Override // defpackage.oi20
    public final void l(Surface surface, chw chwVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // defpackage.oi20
    public final Surface m() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // defpackage.oi20
    public final void n() {
        this.b.b();
        oh20 oh20Var = this.a;
        oh20Var.d = false;
        oh20Var.h = -9223372036854775807L;
        uh20 uh20Var = oh20Var.b;
        uh20Var.d = false;
        qh20 qh20Var = uh20Var.c;
        if (qh20Var != null) {
            qh20Var.b();
        }
        uh20Var.a();
    }

    @Override // defpackage.oi20
    public final void o() {
        this.b.b();
        this.a.d();
    }

    @Override // defpackage.oi20
    public final void p(int i) {
        uh20 uh20Var = this.a.b;
        if (uh20Var.i == i) {
            return;
        }
        uh20Var.i = i;
        uh20Var.c(true);
    }

    @Override // defpackage.oi20
    public final void q(float f) {
        this.a.g(f);
    }

    @Override // defpackage.oi20
    public final void r() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // defpackage.oi20
    public final boolean s(long j, tpk tpkVar) {
        this.d.add(tpkVar);
        vh20 vh20Var = this.c;
        jw2 jw2Var = vh20Var.f;
        int i = jw2Var.c;
        long[] jArr = (long[]) jw2Var.e;
        int length = jArr.length;
        Object[] objArr = jArr;
        if (i == length) {
            int length2 = jArr.length << 1;
            if (length2 < 0) {
                ea20.q();
                return false;
            }
            ?? r5 = new long[length2];
            int length3 = jArr.length;
            int i2 = jw2Var.a;
            int i3 = length3 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) jw2Var.e, 0, r5, i3, i2);
            jw2Var.a = 0;
            int i4 = jw2Var.c;
            jw2Var.b = i4 - 1;
            jw2Var.e = r5;
            jw2Var.d = length2 - 1;
            i = i4;
            objArr = r5;
        }
        int i5 = (jw2Var.b + 1) & jw2Var.d;
        jw2Var.b = i5;
        objArr[i5] = j;
        jw2Var.c = i + 1;
        vh20Var.i = j;
        vh20Var.k = -9223372036854775807L;
        this.j.execute(new ig5(this, (byte) 16));
        return true;
    }

    @Override // defpackage.oi20
    public final void t(boolean z) {
        if (z) {
            oh20 oh20Var = this.a;
            oh20Var.b.b();
            oh20Var.f = -9223372036854775807L;
            oh20Var.e = Math.min(oh20Var.e, 1);
            oh20Var.h = -9223372036854775807L;
            oh20Var.m = false;
        }
        this.b.b();
        vh20 vh20Var = this.c;
        quy quyVar = vh20Var.d;
        jw2 jw2Var = vh20Var.f;
        jw2Var.a = 0;
        jw2Var.b = -1;
        jw2Var.c = 0;
        vh20Var.i = -9223372036854775807L;
        vh20Var.j = -9223372036854775807L;
        vh20Var.k = -9223372036854775807L;
        quy quyVar2 = vh20Var.e;
        if (quyVar2.h() > 0) {
            ln1.w(quyVar2.h() > 0);
            while (quyVar2.h() > 1) {
                quyVar2.e();
            }
            Object objE = quyVar2.e();
            objE.getClass();
            vh20Var.m = ((Long) objE).longValue();
        }
        if (quyVar.h() > 0) {
            ln1.w(quyVar.h() > 0);
            while (quyVar.h() > 1) {
                quyVar.e();
            }
            Object objE2 = quyVar.e();
            objE2.getClass();
            quyVar.a(0L, (pi20) objE2);
        }
        this.d.clear();
    }

    @Override // defpackage.oi20
    public final void u(long j, long j2) throws VideoSink$VideoSinkException {
        try {
            this.c.a(j, j2);
        } catch (ExoPlaybackException e) {
            throw new VideoSink$VideoSinkException(e, this.g);
        }
    }

    @Override // defpackage.oi20
    public final void v(boolean z) {
        this.a.c(z);
    }

    @Override // defpackage.oi20
    public final void w(mh20 mh20Var) {
        this.k = mh20Var;
    }

    @Override // defpackage.oi20
    public final void release() {
    }
}
