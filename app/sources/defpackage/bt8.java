package defpackage;

import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import io.ktor.sse.ServerSentEventKt;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bt8 {
    public static final Size k = new Size(0, 0);
    public static final boolean l = chj.L(3, "DeferrableSurface");
    public static final AtomicInteger m = new AtomicInteger(0);
    public static final AtomicInteger n = new AtomicInteger(0);
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public tw3 d;
    public final ww3 e;
    public tw3 f;
    public final ww3 g;
    public final Size h;
    public final int i;
    public Class j;

    public bt8(Size size, int i) {
        final byte b = 0;
        this.h = size;
        this.i = i;
        ww3 ww3VarG = dl5.G(new uw3(this) { // from class: at8
            public final /* synthetic */ bt8 c;

            {
                this.c = this;
            }

            @Override // defpackage.uw3
            public final Object u(tw3 tw3Var) {
                byte b2 = b;
                bt8 bt8Var = this.c;
                switch (b2) {
                    case 0:
                        synchronized (bt8Var.a) {
                            bt8Var.d = tw3Var;
                            break;
                        }
                        return "DeferrableSurface-termination(" + bt8Var + ")";
                    default:
                        synchronized (bt8Var.a) {
                            bt8Var.f = tw3Var;
                            break;
                        }
                        return "DeferrableSurface-close(" + bt8Var + ")";
                }
            }
        });
        this.e = ww3VarG;
        final byte b2 = 1;
        this.g = dl5.G(new uw3(this) { // from class: at8
            public final /* synthetic */ bt8 c;

            {
                this.c = this;
            }

            @Override // defpackage.uw3
            public final Object u(tw3 tw3Var) {
                byte b3 = b2;
                bt8 bt8Var = this.c;
                switch (b3) {
                    case 0:
                        synchronized (bt8Var.a) {
                            bt8Var.d = tw3Var;
                            break;
                        }
                        return "DeferrableSurface-termination(" + bt8Var + ")";
                    default:
                        synchronized (bt8Var.a) {
                            bt8Var.f = tw3Var;
                            break;
                        }
                        return "DeferrableSurface-close(" + bt8Var + ")";
                }
            }
        });
        if (chj.L(3, "DeferrableSurface")) {
            e(n.incrementAndGet(), m.get(), "Surface created");
            ww3VarG.c.k(new om8(this, Log.getStackTraceString(new Exception()), (byte) 10), pg9.b());
        }
    }

    public void a() {
        tw3 tw3Var;
        synchronized (this.a) {
            try {
                if (this.c) {
                    tw3Var = null;
                } else {
                    this.c = true;
                    this.f.a(null);
                    if (this.b == 0) {
                        tw3Var = this.d;
                        this.d = null;
                    } else {
                        tw3Var = null;
                    }
                    if (chj.L(3, "DeferrableSurface")) {
                        chj.D("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tw3Var != null) {
            tw3Var.a(null);
        }
    }

    public final void b() {
        tw3 tw3Var;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    tw3Var = this.d;
                    this.d = null;
                } else {
                    tw3Var = null;
                }
                if (chj.L(3, "DeferrableSurface")) {
                    chj.D("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + ServerSentEventKt.SPACE + this);
                    if (this.b == 0) {
                        e(n.get(), m.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tw3Var != null) {
            tw3Var.a(null);
        }
    }

    public final lpi c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new dfg(new DeferrableSurface$SurfaceClosedException("DeferrableSurface already closed.", this), (byte) 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new DeferrableSurface$SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (chj.L(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        e(n.get(), m.incrementAndGet(), "New surface in use");
                    }
                    chj.D("DeferrableSurface", "use count+1, useCount=" + this.b + ServerSentEventKt.SPACE + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!l && chj.L(3, "DeferrableSurface")) {
            chj.D("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        chj.D("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public lpi f() {
        return dfg.d;
    }
}
