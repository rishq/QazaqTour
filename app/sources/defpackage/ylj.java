package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ylj extends Drawable implements Drawable.Callback, Animatable {
    public static final List R = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final ThreadPoolExecutor S = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new kmj());
    public Bitmap A;
    public Canvas B;
    public Rect C;
    public RectF D;
    public mnh E;
    public Rect F;
    public Rect G;
    public RectF H;
    public RectF I;
    public Matrix J;
    public final float[] K;
    public Matrix L;
    public boolean M;
    public h82 N;
    public final Semaphore O;
    public final z1 P;
    public float Q;
    public elj b;
    public final lmj c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public xlj g;
    public final ArrayList h;
    public rt60 i;
    public String j;
    public zt9 k;
    public Map l;
    public String m;
    public final pxm n;
    public boolean o;
    public boolean p;
    public em5 q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public s1t x;
    public boolean y;
    public final Matrix z;

    public ylj() {
        lmj lmjVar = new lmj();
        this.c = lmjVar;
        this.d = true;
        this.e = false;
        this.f = false;
        this.g = xlj.NONE;
        this.h = new ArrayList();
        this.n = new pxm((byte) 29);
        this.o = false;
        this.p = true;
        this.r = 255;
        this.w = false;
        this.x = s1t.AUTOMATIC;
        this.y = false;
        this.z = new Matrix();
        this.K = new float[9];
        this.M = false;
        n04 n04Var = new n04(this, (byte) 2);
        this.O = new Semaphore(1);
        this.P = new z1(this, (byte) 9);
        this.Q = -3.4028235E38f;
        lmjVar.addUpdateListener(n04Var);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean k(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public final void a(final qhh qhhVar, final Object obj, final s39 s39Var) {
        em5 em5Var = this.q;
        if (em5Var == null) {
            this.h.add(new wlj() { // from class: qlj
                @Override // defpackage.wlj
                public final void run() {
                    this.a.a(qhhVar, obj, s39Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (qhhVar == qhh.c) {
            em5Var.d(s39Var, obj);
        } else {
            rhh rhhVar = qhhVar.b;
            if (rhhVar != null) {
                rhhVar.d(s39Var, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.q.c(qhhVar, 0, arrayList, new qhh(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((qhh) arrayList.get(i)).b.d(s39Var, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == gmj.C) {
                w(this.c.a());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.e) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        fnh.d.getClass();
        return kmu.j(context) == xks.STANDARD_MOTION;
    }

    public final void c() {
        elj eljVar = this.b;
        if (eljVar == null) {
            return;
        }
        fzq fzqVar = qth.a;
        Rect rect = eljVar.k;
        List list = Collections.EMPTY_LIST;
        em5 em5Var = new em5(this, new rrh(list, eljVar, "__container", -1L, orh.PRE_COMP, -1L, null, list, new pb1(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, prh.NONE, null, false, null, null, hnh.NORMAL), eljVar.j, eljVar);
        this.q = em5Var;
        if (this.t) {
            em5Var.o(true);
        }
        this.q.L = this.p;
    }

    public final void d() {
        lmj lmjVar = this.c;
        if (lmjVar.n) {
            lmjVar.cancel();
            if (!isVisible()) {
                this.g = xlj.NONE;
            }
        }
        this.b = null;
        this.q = null;
        this.i = null;
        this.Q = -3.4028235E38f;
        lmjVar.m = null;
        lmjVar.k = -2.1474836E9f;
        lmjVar.l = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        em5 em5Var = this.q;
        if (em5Var == null) {
            return;
        }
        h82 h82Var = this.N;
        if (h82Var == null) {
            h82Var = fnh.a;
        }
        boolean z = h82Var == h82.ENABLED;
        z1 z1Var = this.P;
        ThreadPoolExecutor threadPoolExecutor = S;
        lmj lmjVar = this.c;
        Semaphore semaphore = this.O;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                h82 h82Var2 = fnh.a;
                if (!z) {
                    return;
                }
                semaphore.release();
                if (em5Var.K == lmjVar.a()) {
                    return;
                }
            } catch (Throwable th) {
                h82 h82Var3 = fnh.a;
                if (z) {
                    semaphore.release();
                    if (em5Var.K != lmjVar.a()) {
                        threadPoolExecutor.execute(z1Var);
                    }
                }
                throw th;
            }
        }
        h82 h82Var4 = fnh.a;
        if (z && x()) {
            w(lmjVar.a());
        }
        boolean z2 = this.f;
        boolean z3 = this.y;
        if (z2) {
            try {
                if (z3) {
                    n(canvas, em5Var);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                ygj.a.getClass();
                h82 h82Var5 = fnh.a;
            }
        } else if (z3) {
            n(canvas, em5Var);
        } else {
            g(canvas);
        }
        this.M = false;
        if (z) {
            semaphore.release();
            if (em5Var.K == lmjVar.a()) {
                return;
            }
            threadPoolExecutor.execute(z1Var);
        }
    }

    public final void e() {
        elj eljVar = this.b;
        if (eljVar == null) {
            return;
        }
        this.y = this.x.useSoftwareRendering(Build.VERSION.SDK_INT, eljVar.o, eljVar.p);
    }

    public final void g(Canvas canvas) {
        em5 em5Var = this.q;
        elj eljVar = this.b;
        if (em5Var == null || eljVar == null) {
            return;
        }
        Matrix matrix = this.z;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / eljVar.k.width();
            float fHeight = bounds.height() / eljVar.k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        em5Var.g(canvas, matrix, this.r, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        elj eljVar = this.b;
        if (eljVar == null) {
            return -1;
        }
        return eljVar.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        elj eljVar = this.b;
        if (eljVar == null) {
            return -1;
        }
        return eljVar.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final zt9 i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.k == null) {
            zt9 zt9Var = new zt9(getCallback());
            this.k = zt9Var;
            String str = this.m;
            if (str != null) {
                zt9Var.Q(str);
            }
        }
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.M) {
            return;
        }
        this.M = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return j();
    }

    public final boolean j() {
        lmj lmjVar = this.c;
        if (lmjVar == null) {
            return false;
        }
        return lmjVar.n;
    }

    public final void l() {
        this.h.clear();
        lmj lmjVar = this.c;
        lmjVar.g(true);
        Iterator it = lmjVar.d.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(lmjVar);
        }
        if (isVisible()) {
            return;
        }
        this.g = xlj.NONE;
    }

    public final void m() {
        if (this.q == null) {
            this.h.add(new wlj() { // from class: ulj
                @Override // defpackage.wlj
                public final void run() {
                    this.a.m();
                }
            });
            return;
        }
        e();
        boolean zB = b(h());
        lmj lmjVar = this.c;
        if (zB || lmjVar.getRepeatCount() == 0) {
            if (isVisible()) {
                lmjVar.n = true;
                boolean zD = lmjVar.d();
                Iterator it = lmjVar.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(lmjVar, zD);
                }
                lmjVar.h((int) (lmjVar.d() ? lmjVar.b() : lmjVar.c()));
                lmjVar.g = 0L;
                lmjVar.j = 0;
                if (lmjVar.n) {
                    lmjVar.g(false);
                    Choreographer.getInstance().postFrameCallback(lmjVar);
                }
                this.g = xlj.NONE;
            } else {
                this.g = xlj.PLAY;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it2 = R.iterator();
        nkk nkkVarD = null;
        while (it2.hasNext()) {
            nkkVarD = this.b.d((String) it2.next());
            if (nkkVarD != null) {
                break;
            }
        }
        if (nkkVarD != null) {
            q((int) nkkVarD.b);
        } else {
            q((int) (lmjVar.e < 0.0f ? lmjVar.c() : lmjVar.b()));
        }
        lmjVar.g(true);
        lmjVar.e(lmjVar.d());
        if (isVisible()) {
            return;
        }
        this.g = xlj.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void n(Canvas canvas, em5 em5Var) {
        boolean z;
        if (this.b == null || em5Var == null) {
            return;
        }
        if (this.B == null) {
            this.B = new Canvas();
            this.I = new RectF();
            this.J = new Matrix();
            this.L = new Matrix();
            this.C = new Rect();
            this.D = new RectF();
            this.E = new mnh();
            this.F = new Rect();
            this.G = new Rect();
            this.H = new RectF();
        }
        canvas.getMatrix(this.J);
        canvas.getClipBounds(this.C);
        Rect rect = this.C;
        this.D.set(rect.left, rect.top, rect.right, rect.bottom);
        this.J.mapRect(this.D);
        f(this.C, this.D);
        boolean z2 = this.p;
        RectF rectF = this.I;
        if (z2) {
            rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            em5Var.e(rectF, null, false);
        }
        this.J.mapRect(this.I);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.I;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.I;
            Rect rect2 = this.C;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        RectF rectF4 = this.I;
        if (!k(rectF4.left) || !k(rectF4.top) || !k(rectF4.right) || !k(rectF4.bottom)) {
            ygj.b("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.I.width());
        int iCeil2 = (int) Math.ceil(this.I.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            ygj.b("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j = ((long) iCeil) * ((long) iCeil2);
        if (j > 50000000) {
            ygj.b("Skipping software rendering: bitmap request exceeds safe pixel count (" + j + ")");
            return;
        }
        Bitmap bitmap = this.A;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.A.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.A = bitmapCreateBitmap;
            this.B.setBitmap(bitmapCreateBitmap);
            this.M = true;
        } else if (this.A.getWidth() > iCeil || this.A.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.A, 0, 0, iCeil, iCeil2);
            this.A = bitmapCreateBitmap2;
            this.B.setBitmap(bitmapCreateBitmap2);
            this.M = true;
        }
        if (this.M) {
            Matrix matrix = this.J;
            float[] fArr = this.K;
            matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = fArr[4];
            Matrix matrix2 = this.J;
            Matrix matrix3 = this.z;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF5 = this.I;
            matrix3.postTranslate(-rectF5.left, -rectF5.top);
            matrix3.postScale(1.0f / f, 1.0f / f2);
            this.A.eraseColor(0);
            this.B.setMatrix(ib20.a);
            this.B.scale(f, f2);
            em5Var.g(this.B, matrix3, this.r, null);
            this.J.invert(this.L);
            this.L.mapRect(this.H, this.I);
            f(this.G, this.H);
        }
        this.F.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.A, this.F, this.G, this.E);
    }

    public final void o() {
        if (this.q == null) {
            this.h.add(new wlj() { // from class: tlj
                @Override // defpackage.wlj
                public final void run() {
                    this.a.o();
                }
            });
            return;
        }
        e();
        boolean zB = b(h());
        lmj lmjVar = this.c;
        if (zB || lmjVar.getRepeatCount() == 0) {
            if (isVisible()) {
                lmjVar.n = true;
                lmjVar.g(false);
                Choreographer.getInstance().postFrameCallback(lmjVar);
                lmjVar.g = 0L;
                if (lmjVar.d() && lmjVar.i == lmjVar.c()) {
                    lmjVar.h(lmjVar.b());
                } else if (!lmjVar.d() && lmjVar.i == lmjVar.b()) {
                    lmjVar.h(lmjVar.c());
                }
                Iterator it = lmjVar.d.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(lmjVar);
                }
                this.g = xlj.NONE;
            } else {
                this.g = xlj.RESUME;
            }
        }
        if (b(h())) {
            return;
        }
        q((int) (lmjVar.e < 0.0f ? lmjVar.c() : lmjVar.b()));
        lmjVar.g(true);
        lmjVar.e(lmjVar.d());
        if (isVisible()) {
            return;
        }
        this.g = xlj.NONE;
    }

    public final boolean p(elj eljVar) {
        if (this.b == eljVar) {
            return false;
        }
        this.M = true;
        d();
        this.b = eljVar;
        c();
        lmj lmjVar = this.c;
        boolean z = lmjVar.m == null;
        lmjVar.m = eljVar;
        if (z) {
            lmjVar.i(Math.max(lmjVar.k, eljVar.l), Math.min(lmjVar.l, eljVar.m));
        } else {
            lmjVar.i((int) eljVar.l, (int) eljVar.m);
        }
        float f = lmjVar.i;
        lmjVar.i = 0.0f;
        lmjVar.h = 0.0f;
        lmjVar.h((int) f);
        lmjVar.f();
        w(lmjVar.getAnimatedFraction());
        ArrayList arrayList = this.h;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            wlj wljVar = (wlj) it.next();
            if (wljVar != null) {
                wljVar.run();
            }
            it.remove();
        }
        arrayList.clear();
        eljVar.a.a = this.s;
        e();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void q(int i) {
        if (this.b != null) {
            this.c.h(i);
        } else {
            this.h.add(new plj(this, i, (byte) 2));
        }
    }

    public final void r(int i) {
        if (this.b == null) {
            this.h.add(new plj(this, i, (byte) 0));
        } else {
            lmj lmjVar = this.c;
            lmjVar.i(lmjVar.k, i + 0.99f);
        }
    }

    public final void s(String str) {
        elj eljVar = this.b;
        if (eljVar == null) {
            this.h.add(new olj(this, str, (byte) 1));
            return;
        }
        nkk nkkVarD = eljVar.d(str);
        if (nkkVarD != null) {
            r((int) (nkkVarD.b + nkkVarD.c));
        } else {
            k530.l(d6e.B("Cannot find marker with name ", str, "."));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.r = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        ygj.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            xlj xljVar = this.g;
            if (xljVar == xlj.PLAY) {
                m();
                return visible;
            }
            if (xljVar == xlj.RESUME) {
                o();
                return visible;
            }
        } else {
            if (this.c.n) {
                l();
                this.g = xlj.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.g = xlj.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.h.clear();
        lmj lmjVar = this.c;
        lmjVar.g(true);
        lmjVar.e(lmjVar.d());
        if (isVisible()) {
            return;
        }
        this.g = xlj.NONE;
    }

    public final void t(String str) {
        elj eljVar = this.b;
        ArrayList arrayList = this.h;
        if (eljVar == null) {
            arrayList.add(new olj(this, str, (byte) 0));
            return;
        }
        nkk nkkVarD = eljVar.d(str);
        if (nkkVarD == null) {
            k530.l(d6e.B("Cannot find marker with name ", str, "."));
            return;
        }
        int i = (int) nkkVarD.b;
        int i2 = ((int) nkkVarD.c) + i;
        if (this.b == null) {
            arrayList.add(new slj(this, i, i2));
        } else {
            this.c.i(i, i2 + 0.99f);
        }
    }

    public final void u(int i) {
        if (this.b == null) {
            this.h.add(new plj(this, i, (byte) 1));
        } else {
            lmj lmjVar = this.c;
            lmjVar.i(i, (int) lmjVar.l);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(String str) {
        elj eljVar = this.b;
        if (eljVar == null) {
            this.h.add(new olj(this, str, (byte) 2));
            return;
        }
        nkk nkkVarD = eljVar.d(str);
        if (nkkVarD != null) {
            u((int) nkkVarD.b);
        } else {
            k530.l(d6e.B("Cannot find marker with name ", str, "."));
        }
    }

    public final void w(final float f) {
        elj eljVar = this.b;
        if (eljVar == null) {
            this.h.add(new wlj() { // from class: vlj
                @Override // defpackage.wlj
                public final void run() {
                    this.a.w(f);
                }
            });
        } else {
            h82 h82Var = fnh.a;
            this.c.h(t4l.f(eljVar.l, eljVar.m, f));
        }
    }

    public final boolean x() {
        elj eljVar = this.b;
        if (eljVar == null) {
            return false;
        }
        float f = this.Q;
        float fA = this.c.a();
        this.Q = fA;
        return Math.abs(fA - f) * eljVar.b() >= 50.0f;
    }
}
