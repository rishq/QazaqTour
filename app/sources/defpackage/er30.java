package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class er30 {
    public final kk60 a;
    public final cr30 b;
    public final dr30 c;
    public boolean d;
    public Surface e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;

    public er30(Context context) {
        DisplayManager displayManager;
        kk60 kk60Var = new kk60();
        kk60Var.d = new h5d((byte) 1);
        kk60Var.e = new h5d((byte) 1);
        kk60Var.b = -9223372036854775807L;
        this.a = kk60Var;
        cr30 cr30Var = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new cr30(this, displayManager);
        this.b = cr30Var;
        this.c = cr30Var != null ? dr30.f : null;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    public static /* bridge */ /* synthetic */ void a(er30 er30Var, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            er30Var.k = refreshRate;
            er30Var.l = (refreshRate * 80) / 100;
        } else {
            uwm.T("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            er30Var.k = -9223372036854775807L;
            er30Var.l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (vi50.a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || this.h == 0.0f) {
            return;
        }
        this.h = 0.0f;
        k.x(surface, 0.0f);
    }

    public final void c() {
        float f;
        if (vi50.a < 30 || this.e == null) {
            return;
        }
        kk60 kk60Var = this.a;
        if (!((h5d) kk60Var.d).f()) {
            f = this.f;
        } else if (((h5d) kk60Var.d).f()) {
            h5d h5dVar = (h5d) kk60Var.d;
            long j = h5dVar.e;
            f = (float) (1.0E9d / (j != 0 ? h5dVar.f / j : 0L));
        } else {
            f = -1.0f;
        }
        float f2 = this.g;
        if (f != f2) {
            if (f != -1.0f && f2 != -1.0f) {
                float f3 = 1.0f;
                if (((h5d) kk60Var.d).f()) {
                    if ((((h5d) kk60Var.d).f() ? ((h5d) kk60Var.d).f : -9223372036854775807L) >= 5000000000L) {
                        f3 = 0.02f;
                    }
                }
                if (Math.abs(f - this.g) < f3) {
                    return;
                }
            } else if (f == -1.0f && kk60Var.c < 30) {
                return;
            }
            this.g = f;
            d(false);
        }
    }

    public final void d(boolean z) {
        Surface surface;
        if (vi50.a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE) {
            return;
        }
        float f = 0.0f;
        if (this.d) {
            float f2 = this.g;
            if (f2 != -1.0f) {
                f = this.i * f2;
            }
        }
        if (z || this.h != f) {
            this.h = f;
            k.x(surface, f);
        }
    }
}
