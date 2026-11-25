package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uze {
    public final g2x a;
    public final Handler b;
    public final ArrayList c;
    public final m7t d;
    public final xc3 e;
    public boolean f;
    public boolean g;
    public w6t h;
    public sze i;
    public boolean j;
    public sze k;
    public Bitmap l;
    public sze m;
    public int n;
    public int o;
    public int p;

    public uze(a aVar, g2x g2xVar, int i, int i2, Bitmap bitmap) {
        xc3 xc3Var = aVar.c;
        e0f e0fVar = aVar.e;
        m7t m7tVarC = a.c(e0fVar.getBaseContext());
        w6t w6tVarU = a.c(e0fVar.getBaseContext()).f().a(((q7t) ((q7t) ((q7t) new q7t().d(kh9.c)).s()).o(true)).h(i, i2));
        this.c = new ArrayList();
        this.d = m7tVarC;
        Handler handler = new Handler(Looper.getMainLooper(), new tze(this, (byte) 0));
        this.e = xc3Var;
        this.b = handler;
        this.h = w6tVarU;
        this.a = g2xVar;
        c(xb10.b, bitmap);
    }

    public final void a() {
        int i;
        int i2;
        if (!this.f || this.g) {
            return;
        }
        sze szeVar = this.m;
        if (szeVar != null) {
            this.m = null;
            b(szeVar);
            return;
        }
        this.g = true;
        g2x g2xVar = this.a;
        vze vzeVar = g2xVar.l;
        int i3 = vzeVar.c;
        if (i3 <= 0 || (i2 = g2xVar.k) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((rze) vzeVar.e.get(i2)).i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (g2xVar.k + 1) % g2xVar.l.c;
        g2xVar.k = i4;
        this.k = new sze(this.b, i4, jUptimeMillis);
        w6t w6tVarB = this.h.a((q7t) new q7t().n(new jgn(Double.valueOf(Math.random())))).B(g2xVar);
        w6tVarB.x(this.k, null, w6tVarB, yqk.l);
    }

    public final void b(sze szeVar) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, szeVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.m = szeVar;
            return;
        }
        if (szeVar.f != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.g(bitmap);
                this.l = null;
            }
            sze szeVar2 = this.i;
            this.i = szeVar;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                oze ozeVar = (oze) arrayList.get(size);
                Object callback = ozeVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    ozeVar.stop();
                    ozeVar.invalidateSelf();
                } else {
                    ozeVar.invalidateSelf();
                    uze uzeVar = (uze) ozeVar.b.b;
                    sze szeVar3 = uzeVar.i;
                    if ((szeVar3 != null ? szeVar3.d : -1) == uzeVar.a.l.c - 1) {
                        ozeVar.g++;
                    }
                    int i = ozeVar.h;
                    if (i != -1 && ozeVar.g >= i) {
                        ozeVar.stop();
                    }
                }
            }
            if (szeVar2 != null) {
                handler.obtainMessage(2, szeVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(po00 po00Var, Bitmap bitmap) {
        mcj.I(po00Var, "Argument must not be null");
        mcj.I(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new q7t().q(po00Var, true));
        this.n = ta20.E(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }
}
