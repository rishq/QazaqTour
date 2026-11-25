package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.a;
import androidx.media3.common.util.GlUtil$GlException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class phq implements oi20 {
    public sfg a;
    public a b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ thq f;

    public phq(thq thqVar, Context context) {
        this.f = thqVar;
        va20.N(context);
        ofg ofgVar = sfg.c;
        this.a = cqs.f;
        this.e = thq.q;
    }

    @Override // defpackage.oi20
    public final boolean a() {
        return false;
    }

    @Override // defpackage.oi20
    public final boolean b() {
        return false;
    }

    @Override // defpackage.oi20
    public final void c(long j) {
        this.c = j;
    }

    @Override // defpackage.oi20
    public final void d() {
        thq thqVar = this.f;
        if (thqVar.o >= -9223372036854775807L) {
            thqVar.e.d();
        }
    }

    @Override // defpackage.oi20
    public final void e(a aVar, long j, int i, List list) {
        ln1.F(false);
        this.a = sfg.u(list);
        this.b = aVar;
        nud nudVarA = aVar.a();
        xz4 xz4Var = aVar.H;
        if (xz4Var == null || !xz4Var.d()) {
            xz4Var = xz4.h;
        }
        nudVarA.G = xz4Var;
        new a(nudVarA);
        throw null;
    }

    @Override // defpackage.oi20
    public final void f(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = sfg.u(list);
        a aVar = this.b;
        if (aVar == null) {
            return;
        }
        nud nudVarA = aVar.a();
        xz4 xz4Var = aVar.H;
        if (xz4Var == null || !xz4Var.d()) {
            xz4Var = xz4.h;
        }
        nudVarA.G = xz4Var;
        new a(nudVarA);
        throw null;
    }

    @Override // defpackage.oi20
    public final void g(spk spkVar, ng9 ng9Var) {
        this.e = ng9Var;
    }

    @Override // defpackage.oi20
    public final boolean h(boolean z) {
        return this.f.e.a.b(false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: GlUtil$GlException -> 0x0036, TryCatch #0 {GlUtil$GlException -> 0x0036, blocks: (B:14:0x0026, B:17:0x002e, B:25:0x003c, B:28:0x0042, B:30:0x0046, B:37:0x0059, B:40:0x0060, B:45:0x0082, B:35:0x0051), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0046 A[Catch: GlUtil$GlException -> 0x0036, TryCatch #0 {GlUtil$GlException -> 0x0036, blocks: (B:14:0x0026, B:17:0x002e, B:25:0x003c, B:28:0x0042, B:30:0x0046, B:37:0x0059, B:40:0x0060, B:45:0x0082, B:35:0x0051), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0051 A[Catch: GlUtil$GlException -> 0x0036, TryCatch #0 {GlUtil$GlException -> 0x0036, blocks: (B:14:0x0026, B:17:0x002e, B:25:0x003c, B:28:0x0042, B:30:0x0046, B:37:0x0059, B:40:0x0060, B:45:0x0082, B:35:0x0051), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0059 A[Catch: GlUtil$GlException -> 0x0036, TryCatch #0 {GlUtil$GlException -> 0x0036, blocks: (B:14:0x0026, B:17:0x002e, B:25:0x003c, B:28:0x0042, B:30:0x0046, B:37:0x0059, B:40:0x0060, B:45:0x0082, B:35:0x0051), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082 A[Catch: GlUtil$GlException -> 0x0036, TRY_LEAVE, TryCatch #0 {GlUtil$GlException -> 0x0036, blocks: (B:14:0x0026, B:17:0x002e, B:25:0x003c, B:28:0x0042, B:30:0x0046, B:37:0x0059, B:40:0x0060, B:45:0x0082, B:35:0x0051), top: B:50:0x0026 }] */
    @Override // defpackage.oi20
    public final boolean j(a aVar) throws VideoSink$VideoSinkException {
        thq thqVar = this.f;
        boolean zP = true;
        ln1.F(thqVar.n == 0);
        xz4 xz4Var = aVar.H;
        if (xz4Var == null || !xz4Var.d()) {
            xz4Var = xz4.h;
        }
        int i = xz4Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    if (i == 6) {
                        if (Build.VERSION.SDK_INT >= 33 || !j62.P("EGL_EXT_gl_colorspace_bt2020_pq")) {
                            zP = false;
                        }
                    } else if (i == 7) {
                        zP = j62.P("EGL_EXT_gl_colorspace_bt2020_hlg");
                    }
                    if (zP && Build.VERSION.SDK_INT >= 29) {
                        Locale locale = Locale.US;
                        sm30.I("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
                        xz4 xz4Var2 = xz4.h;
                    } else if (i != 2 || i == 10) {
                        xz4 xz4Var3 = xz4.h;
                    }
                } else {
                    if (!(i2 >= 33 && j62.P("EGL_EXT_gl_colorspace_bt2020_pq"))) {
                        if (i == 6) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                zP = false;
                            } else {
                                zP = false;
                            }
                        } else if (i == 7) {
                            zP = j62.P("EGL_EXT_gl_colorspace_bt2020_hlg");
                        }
                        if (zP) {
                            if (i != 2) {
                                xz4 xz4Var4 = xz4.h;
                            } else {
                                xz4 xz4Var5 = xz4.h;
                            }
                        } else if (i != 2) {
                            xz4 xz4Var6 = xz4.h;
                        } else {
                            xz4 xz4Var7 = xz4.h;
                        }
                    }
                }
            } catch (GlUtil$GlException e) {
                throw new VideoSink$VideoSinkException(e, aVar);
            }
        } else {
            if (i == 6) {
                if (Build.VERSION.SDK_INT >= 33) {
                    zP = false;
                } else {
                    zP = false;
                }
            } else if (i == 7) {
                zP = j62.P("EGL_EXT_gl_colorspace_bt2020_hlg");
            }
            if (zP) {
                if (i != 2) {
                    xz4 xz4Var8 = xz4.h;
                } else {
                    xz4 xz4Var9 = xz4.h;
                }
            } else if (i != 2) {
                xz4 xz4Var10 = xz4.h;
            } else {
                xz4 xz4Var11 = xz4.h;
            }
        }
        h3y h3yVar = thqVar.f;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        thqVar.k = h3yVar.a(looperMyLooper, null);
        thqVar.b.a();
        throw null;
    }

    @Override // defpackage.oi20
    public final void k() {
        thq thqVar = this.f;
        if (thqVar.j.h() == 0) {
            thqVar.e.k();
            return;
        }
        quy quyVar = new quy((byte) 0);
        if (thqVar.j.h() <= 0) {
            thqVar.j = quyVar;
        } else {
            ((shq) thqVar.j.e()).getClass();
            throw null;
        }
    }

    @Override // defpackage.oi20
    public final void l(Surface surface, chw chwVar) {
        thq thqVar = this.f;
        Pair pair = thqVar.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((chw) thqVar.l.second).equals(chwVar)) {
            return;
        }
        thqVar.l = Pair.create(surface, chwVar);
        int i = chwVar.a;
    }

    @Override // defpackage.oi20
    public final Surface m() {
        ln1.F(false);
        throw null;
    }

    @Override // defpackage.oi20
    public final void n() {
        thq thqVar = this.f;
        if (thqVar.d) {
            thqVar.e.n();
        }
    }

    @Override // defpackage.oi20
    public final void o() {
        thq thqVar = this.f;
        if (thqVar.d) {
            thqVar.e.o();
        }
    }

    @Override // defpackage.oi20
    public final void p(int i) {
        this.f.e.p(i);
    }

    @Override // defpackage.oi20
    public final void q(float f) {
        thq thqVar = this.f;
        thqVar.i.c(f);
        thqVar.e.q(f);
    }

    @Override // defpackage.oi20
    public final void r() {
        int i = chw.c.a;
        this.f.l = null;
    }

    @Override // defpackage.oi20
    public final void release() {
        thq thqVar = this.f;
        if (thqVar.n == 2) {
            return;
        }
        n3y n3yVar = thqVar.k;
        if (n3yVar != null) {
            n3yVar.f();
        }
        thqVar.l = null;
        thqVar.n = (byte) 2;
    }

    @Override // defpackage.oi20
    public final boolean s(long j, tpk tpkVar) {
        int i;
        ln1.F(false);
        long j2 = j + this.c;
        thq thqVar = this.f;
        ph20 ph20Var = thqVar.i;
        long j3 = ph20Var.a;
        long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - j3) * ph20Var.c) + ph20Var.b);
        if (j4 != -9223372036854775807L) {
            long j5 = thqVar.h;
            if (j5 != -9223372036854775807L && j4 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                wpk wpkVar = tpkVar.c;
                gpk gpkVar = tpkVar.a;
                int i2 = tpkVar.b;
                Trace.beginSection("dropVideoBuffer");
                gpkVar.s(i2);
                Trace.endSection();
                wpkVar.U0(0, 1);
                return true;
            }
        }
        int i3 = thqVar.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // defpackage.oi20
    public final void t(boolean z) {
        quy quyVar;
        thq thqVar = this.f;
        ns8 ns8Var = thqVar.e;
        if (thqVar.n == 1) {
            thqVar.m++;
            ns8Var.t(z);
            while (true) {
                int iH = thqVar.j.h();
                quyVar = thqVar.j;
                if (iH <= 1) {
                    break;
                } else {
                    quyVar.e();
                }
            }
            if (quyVar.h() == 1) {
                ((shq) thqVar.j.e()).getClass();
                throw null;
            }
            thqVar.o = -9223372036854775807L;
            n3y n3yVar = thqVar.k;
            n3yVar.getClass();
            n3yVar.e(new vke(thqVar, (byte) 16));
        }
    }

    @Override // defpackage.oi20
    public final void u(long j, long j2) throws VideoSink$VideoSinkException {
        this.f.e.u(j + this.c, j2);
    }

    @Override // defpackage.oi20
    public final void v(boolean z) {
        thq thqVar = this.f;
        if (thqVar.d) {
            thqVar.e.v(z);
        }
    }

    @Override // defpackage.oi20
    public final void w(mh20 mh20Var) {
        this.f.e.k = mh20Var;
    }

    @Override // defpackage.oi20
    public final void i() {
    }
}
