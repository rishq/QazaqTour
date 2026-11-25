package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vr40 extends fq40 implements TextureView.SurfaceTextureListener, ir40 {
    public final pt40 d;
    public final mr40 e;
    public final lr40 f;
    public iq40 g;
    public Surface h;
    public ts40 i;
    public String j;
    public String[] k;
    public boolean l;
    public int m;
    public kr40 n;
    public final boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public float t;

    public vr40(Context context, mr40 mr40Var, pt40 pt40Var, boolean z, lr40 lr40Var) {
        super(context);
        this.m = 1;
        this.d = pt40Var;
        this.e = mr40Var;
        this.o = z;
        this.f = lr40Var;
        setSurfaceTextureListener(this);
        mr40Var.a(this);
    }

    public static String D(String str, Exception exc) {
        return u.k(str, "/", exc.getClass().getCanonicalName(), ServerSentEventKt.COLON, exc.getMessage());
    }

    @Override // defpackage.fq40
    public final void A(int i) {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            ps40 ps40Var = ts40Var.c;
            synchronized (ps40Var) {
                ps40Var.d = ((long) i) * 1000;
            }
        }
    }

    @Override // defpackage.fq40
    public final void B(int i) {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            ps40 ps40Var = ts40Var.c;
            synchronized (ps40Var) {
                ps40Var.e = ((long) i) * 1000;
            }
        }
    }

    @Override // defpackage.fq40
    public final void C(int i) {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            ps40 ps40Var = ts40Var.c;
            synchronized (ps40Var) {
                ps40Var.c = ((long) i) * 1000;
            }
        }
    }

    public final void E() {
        if (this.p) {
            return;
        }
        this.p = true;
        m170.l.post(new or40(this, (byte) 7));
        r();
        mr40 mr40Var = this.e;
        if (mr40Var.i && !mr40Var.j) {
            shj.b0(mr40Var.e, mr40Var.d, "vfr2");
            mr40Var.j = true;
        }
        if (this.q) {
            t();
        }
    }

    public final void F(boolean z, Integer num) {
        ds40 ds40Var;
        ts40 ts40Var = this.i;
        if (ts40Var != null && !z) {
            ts40Var.r = num;
            return;
        }
        if (this.j == null || this.h == null) {
            return;
        }
        if (z) {
            if (!K()) {
                zvz.W("No valid ExoPlayerAdapter exists when switch source.");
                return;
            }
            bu60 bu60Var = ts40Var.h;
            bu60Var.e.h();
            bu60Var.d.m2();
            G();
        }
        if (this.j.startsWith("cache:")) {
            pt40 pt40Var = this.d;
            String str = this.j;
            st40 st40Var = pt40Var.b;
            synchronized (st40Var) {
                HashMap map = st40Var.V;
                ds40Var = map == null ? null : (ds40) map.get(str);
            }
            if (ds40Var instanceof ms40) {
                ms40 ms40Var = (ms40) ds40Var;
                synchronized (ms40Var) {
                    ms40Var.h = true;
                    ms40Var.notify();
                }
                ts40 ts40Var2 = ms40Var.e;
                ts40Var2.k = null;
                ms40Var.e = null;
                this.i = ts40Var2;
                ts40Var2.r = num;
                if (ts40Var2.h == null) {
                    zvz.W("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(ds40Var instanceof ls40)) {
                    zvz.W("Stream cache miss: ".concat(String.valueOf(this.j)));
                    return;
                }
                ls40 ls40Var = (ls40) ds40Var;
                pt40 pt40Var2 = this.d;
                g470.A.c.x(pt40Var2.getContext(), pt40Var2.b.f.b);
                synchronized (ls40Var.l) {
                    try {
                        ByteBuffer byteBuffer = ls40Var.j;
                        if (byteBuffer != null && !ls40Var.k) {
                            byteBuffer.flip();
                            ls40Var.k = true;
                        }
                        ls40Var.g = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ByteBuffer byteBuffer2 = ls40Var.j;
                boolean z2 = ls40Var.o;
                String str2 = ls40Var.e;
                if (str2 == null) {
                    zvz.W("Stream cache URL is null.");
                    return;
                }
                lr40 lr40Var = this.f;
                pt40 pt40Var3 = this.d;
                ts40 ts40Var3 = new ts40(pt40Var3.getContext(), lr40Var, pt40Var3, num);
                zvz.V("ExoPlayerAdapter initialized.");
                this.i = ts40Var3;
                ts40Var3.p(new Uri[]{Uri.parse(str2)}, byteBuffer2, z2);
            }
        } else {
            lr40 lr40Var2 = this.f;
            pt40 pt40Var4 = this.d;
            ts40 ts40Var4 = new ts40(pt40Var4.getContext(), lr40Var2, pt40Var4, num);
            zvz.V("ExoPlayerAdapter initialized.");
            this.i = ts40Var4;
            pt40 pt40Var5 = this.d;
            g470.A.c.x(pt40Var5.getContext(), pt40Var5.b.f.b);
            Uri[] uriArr = new Uri[this.k.length];
            int i = 0;
            while (true) {
                String[] strArr = this.k;
                if (i >= strArr.length) {
                    break;
                }
                uriArr[i] = Uri.parse(strArr[i]);
                i++;
            }
            ts40 ts40Var5 = this.i;
            ts40Var5.getClass();
            ts40Var5.p(uriArr, ByteBuffer.allocate(0), false);
        }
        this.i.k = this;
        H(this.h);
        bu60 bu60Var2 = this.i.h;
        if (bu60Var2 != null) {
            int iF = bu60Var2.f();
            this.m = iF;
            if (iF == 3) {
                E();
            }
        }
    }

    public final void G() {
        if (this.i != null) {
            H(null);
            ts40 ts40Var = this.i;
            if (ts40Var != null) {
                ts40Var.k = null;
                bu60 bu60Var = ts40Var.h;
                if (bu60Var != null) {
                    bu60Var.e.h();
                    bu60Var.d.W1(ts40Var);
                    bu60 bu60Var2 = ts40Var.h;
                    bu60Var2.e.h();
                    bu60Var2.d.V1();
                    ts40Var.h = null;
                    ts40.w.decrementAndGet();
                }
                this.i = null;
            }
            this.m = 1;
            this.l = false;
            this.p = false;
            this.q = false;
        }
    }

    public final void H(Surface surface) {
        ts40 ts40Var = this.i;
        if (ts40Var == null) {
            zvz.W("Trying to set surface before player is initialized.");
            return;
        }
        try {
            bu60 bu60Var = ts40Var.h;
            if (bu60Var != null) {
                bu60Var.e.h();
                fq60 fq60Var = bu60Var.d;
                fq60Var.i2();
                fq60Var.f2(surface);
                int i = surface == null ? 0 : -1;
                fq60Var.d2(i, i);
            }
        } catch (IOException e) {
            zvz.X("", e);
        }
    }

    @Override // defpackage.ir40
    public final void I() {
        m170.l.post(new or40(this, (byte) 0));
    }

    public final boolean J() {
        return K() && this.m != 1;
    }

    public final boolean K() {
        ts40 ts40Var = this.i;
        return (ts40Var == null || ts40Var.h == null || this.l) ? false : true;
    }

    @Override // defpackage.fq40
    public final void a(int i) {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            ps40 ps40Var = ts40Var.c;
            synchronized (ps40Var) {
                ps40Var.b = ((long) i) * 1000;
            }
        }
    }

    @Override // defpackage.fq40
    public final void b(int i) {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            Iterator it = ts40Var.u.iterator();
            while (it.hasNext()) {
                os40 os40Var = (os40) ((WeakReference) it.next()).get();
                if (os40Var != null) {
                    os40Var.s = i;
                    for (Socket socket : os40Var.t) {
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(os40Var.s);
                            } catch (SocketException e) {
                                zvz.X("Failed to update receive buffer size.", e);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.ir40
    public final void c(IOException iOException) {
        String strD = D("onLoadException", iOException);
        zvz.W("ExoPlayerAdapter exception: ".concat(strD));
        g470.A.g.g("AdExoPlayerView.onException", iOException);
        m170.l.post(new b6e(this, strD, (byte) 24));
    }

    @Override // defpackage.ir40
    public final void d(int i, int i2) {
        this.r = i;
        this.s = i2;
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.t != f) {
            this.t = f;
            requestLayout();
        }
    }

    @Override // defpackage.ir40
    public final void e(int i) {
        ts40 ts40Var;
        if (this.m != i) {
            this.m = i;
            if (i == 3) {
                E();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.f.a && (ts40Var = this.i) != null) {
                ts40Var.q(false);
            }
            this.e.m = false;
            nr40 nr40Var = this.c;
            nr40Var.d = false;
            nr40Var.a();
            m170.l.post(new or40(this, (byte) 6));
        }
    }

    @Override // defpackage.ir40
    public final void f(long j, boolean z) {
        if (this.d != null) {
            qp40.f.execute(new pr40(this, z, j, (byte) 0));
        }
    }

    @Override // defpackage.ir40
    public final void g(String str, Exception exc) {
        ts40 ts40Var;
        String strD = D(str, exc);
        zvz.W("ExoPlayerAdapter error: ".concat(strD));
        this.l = true;
        if (this.f.a && (ts40Var = this.i) != null) {
            ts40Var.q(false);
        }
        m170.l.post(new d660(this, strD, (byte) 26));
        g470.A.g.g("AdExoPlayerView.onError", exc);
    }

    @Override // defpackage.fq40
    public final void h(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.k = new String[]{str};
        } else {
            this.k = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.j;
        boolean z = false;
        if (this.f.k && str2 != null && !str.equals(str2) && this.m == 4) {
            z = true;
        }
        this.j = str;
        F(z, num);
    }

    @Override // defpackage.fq40
    public final int i() {
        if (J()) {
            return (int) this.i.h.L1();
        }
        return 0;
    }

    @Override // defpackage.fq40
    public final int j() {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            return ts40Var.m;
        }
        return -1;
    }

    @Override // defpackage.fq40
    public final int k() {
        if (J()) {
            return (int) this.i.h.W1();
        }
        return 0;
    }

    @Override // defpackage.fq40
    public final int l() {
        return this.s;
    }

    @Override // defpackage.fq40
    public final int m() {
        return this.r;
    }

    @Override // defpackage.fq40
    public final long n() {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            return ts40Var.t();
        }
        return -1L;
    }

    @Override // defpackage.fq40
    public final long o() {
        ts40 ts40Var = this.i;
        if (ts40Var == null) {
            return -1L;
        }
        if (ts40Var.t == null || !ts40Var.t.p) {
            return ts40Var.l;
        }
        return 0L;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.t;
        if (f != 0.0f && this.n == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.a(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ts40 ts40Var;
        float f;
        int i3;
        SurfaceTexture surfaceTexture2;
        if (this.o) {
            kr40 kr40Var = new kr40(getContext());
            this.n = kr40Var;
            kr40Var.n = i;
            kr40Var.m = i2;
            kr40Var.p = surfaceTexture;
            kr40Var.start();
            kr40 kr40Var2 = this.n;
            if (kr40Var2.p == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    kr40Var2.u.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = kr40Var2.o;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.n.b();
                this.n = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.h = surface;
        if (this.i == null) {
            F(false, null);
        } else {
            H(surface);
            if (!this.f.a && (ts40Var = this.i) != null) {
                ts40Var.q(true);
            }
        }
        int i4 = this.r;
        if (i4 == 0 || (i3 = this.s) == 0) {
            f = i2 > 0 ? i / i2 : 1.0f;
            if (this.t != f) {
                this.t = f;
                requestLayout();
            }
        } else {
            f = i3 > 0 ? i4 / i3 : 1.0f;
            if (this.t != f) {
                this.t = f;
                requestLayout();
            }
        }
        m170.l.post(new or40(this, (byte) 5));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        s();
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.b();
            this.n = null;
        }
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            if (ts40Var != null) {
                ts40Var.q(false);
            }
            Surface surface = this.h;
            if (surface != null) {
                surface.release();
            }
            this.h = null;
            H(null);
        }
        m170.l.post(new or40(this, (byte) 3));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.a(i, i2);
        }
        m170.l.post(new dq40(this, i, i2, (byte) 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.e.d(this);
        this.b.b(surfaceTexture, this.g);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        zvz.N("AdExoPlayerView3 window visibility changed to " + i);
        m170.l.post(new xw3((Object) this, i, (byte) 8));
        super.onWindowVisibilityChanged(i);
    }

    @Override // defpackage.fq40
    public final long p() {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            return ts40Var.o();
        }
        return -1L;
    }

    @Override // defpackage.fq40
    public final String q() {
        return "ExoPlayer/2".concat(true != this.o ? "" : " spherical");
    }

    @Override // defpackage.fq40
    public final void r() {
        m170.l.post(new or40(this, (byte) 2));
    }

    @Override // defpackage.fq40
    public final void s() {
        ts40 ts40Var;
        if (J()) {
            if (this.f.a && (ts40Var = this.i) != null) {
                ts40Var.q(false);
            }
            bu60 bu60Var = this.i.h;
            bu60Var.e.h();
            bu60Var.d.k2(false);
            this.e.m = false;
            nr40 nr40Var = this.c;
            nr40Var.d = false;
            nr40Var.a();
            m170.l.post(new or40(this, (byte) 4));
        }
    }

    @Override // defpackage.fq40
    public final void t() {
        ts40 ts40Var;
        byte b = 1;
        if (!J()) {
            this.q = true;
            return;
        }
        if (this.f.a && (ts40Var = this.i) != null) {
            ts40Var.q(true);
        }
        bu60 bu60Var = this.i.h;
        bu60Var.e.h();
        bu60Var.d.k2(true);
        this.e.b();
        nr40 nr40Var = this.c;
        nr40Var.d = true;
        nr40Var.a();
        this.b.c = true;
        m170.l.post(new or40(this, b));
    }

    @Override // defpackage.fq40
    public final void u(int i) {
        if (J()) {
            bu60 bu60Var = this.i.h;
            bu60Var.C1(bu60Var.G1(), i);
        }
    }

    @Override // defpackage.fq40
    public final void v(iq40 iq40Var) {
        this.g = iq40Var;
    }

    @Override // defpackage.fq40
    public final void w(String str) {
        if (str != null) {
            h(str, null, null);
        }
    }

    @Override // defpackage.fq40
    public final void x() {
        if (K()) {
            bu60 bu60Var = this.i.h;
            bu60Var.e.h();
            bu60Var.d.m2();
            G();
        }
        mr40 mr40Var = this.e;
        mr40Var.m = false;
        nr40 nr40Var = this.c;
        nr40Var.d = false;
        nr40Var.a();
        mr40Var.c();
    }

    @Override // defpackage.fq40
    public final void y(float f, float f2) {
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.c(f, f2);
        }
    }

    @Override // defpackage.fq40
    public final Integer z() {
        ts40 ts40Var = this.i;
        if (ts40Var != null) {
            return ts40Var.r;
        }
        return null;
    }
}
