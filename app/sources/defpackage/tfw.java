package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tfw implements o6t {
    public static final boolean D = Log.isLoggable("GlideRequest", 2);
    public int A;
    public boolean B;
    public final RuntimeException C;
    public final String a;
    public final t6x b;
    public final Object c;
    public final k7t d;
    public final a7t e;
    public final Context f;
    public final e0f g;
    public final Object h;
    public final Class i;
    public final h63 j;
    public final int k;
    public final int l;
    public final o5r m;
    public final ydy n;
    public final List o;
    public final sp00 p;
    public final Executor q;
    public iat r;
    public mq50 s;
    public long t;
    public volatile zna u;
    public sfw v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public int z;

    public tfw(Context context, e0f e0fVar, Object obj, Object obj2, Class cls, h63 h63Var, int i, int i2, o5r o5rVar, ydy ydyVar, k7t k7tVar, ArrayList arrayList, a7t a7tVar, zna znaVar, sp00 sp00Var, Executor executor) {
        this.a = D ? String.valueOf(hashCode()) : null;
        this.b = new t6x();
        this.c = obj;
        this.f = context;
        this.g = e0fVar;
        this.h = obj2;
        this.i = cls;
        this.j = h63Var;
        this.k = i;
        this.l = i2;
        this.m = o5rVar;
        this.n = ydyVar;
        this.d = k7tVar;
        this.o = arrayList;
        this.e = a7tVar;
        this.u = znaVar;
        this.p = sp00Var;
        this.q = executor;
        this.v = sfw.PENDING;
        if (this.C == null && ((Map) e0fVar.g.b).containsKey(c0f.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // defpackage.o6t
    public final boolean a() {
        boolean z;
        synchronized (this.c) {
            z = this.v == sfw.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean b() {
        boolean z;
        synchronized (this.c) {
            z = this.v == sfw.COMPLETE;
        }
        return z;
    }

    public final void c() {
        if (this.B) {
            k530.f("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.b.a();
        this.n.a(this);
        mq50 mq50Var = this.s;
        if (mq50Var != null) {
            synchronized (((zna) mq50Var.e)) {
                ((koa) mq50Var.c).g((tfw) mq50Var.d);
            }
            this.s = null;
        }
    }

    @Override // defpackage.o6t
    public final void clear() {
        synchronized (this.c) {
            try {
                if (this.B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                sfw sfwVar = this.v;
                sfw sfwVar2 = sfw.CLEARED;
                if (sfwVar == sfwVar2) {
                    return;
                }
                c();
                iat iatVar = this.r;
                if (iatVar != null) {
                    this.r = null;
                } else {
                    iatVar = null;
                }
                a7t a7tVar = this.e;
                if (a7tVar == null || a7tVar.c(this)) {
                    this.n.e(f());
                }
                this.v = sfwVar2;
                if (iatVar != null) {
                    this.u.getClass();
                    zna.f(iatVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o6t
    public final boolean d() {
        boolean z;
        synchronized (this.c) {
            z = this.v == sfw.CLEARED;
        }
        return z;
    }

    @Override // defpackage.o6t
    public final boolean e(o6t o6tVar) {
        int i;
        int i2;
        Object obj;
        Class cls;
        h63 h63Var;
        o5r o5rVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        h63 h63Var2;
        o5r o5rVar2;
        int size2;
        boolean zEquals;
        if (!(o6tVar instanceof tfw)) {
            return false;
        }
        synchronized (this.c) {
            try {
                i = this.k;
                i2 = this.l;
                obj = this.h;
                cls = this.i;
                h63Var = this.j;
                o5rVar = this.m;
                List list = this.o;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        tfw tfwVar = (tfw) o6tVar;
        synchronized (tfwVar.c) {
            try {
                i3 = tfwVar.k;
                i4 = tfwVar.l;
                obj2 = tfwVar.h;
                cls2 = tfwVar.i;
                h63Var2 = tfwVar.j;
                o5rVar2 = tfwVar.m;
                List list2 = tfwVar.o;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i == i3 && i2 == i4) {
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2) && h63Var.equals(h63Var2) && o5rVar == o5rVar2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    public final Drawable f() {
        Drawable drawable = this.x;
        if (drawable != null) {
            return drawable;
        }
        h63 h63Var = this.j;
        h63Var.getClass();
        this.x = null;
        int i = h63Var.f;
        if (i <= 0) {
            return null;
        }
        h63Var.getClass();
        Context context = this.f;
        Drawable drawableB = doj.B(context, context, i, context.getTheme());
        this.x = drawableB;
        return drawableB;
    }

    public final void g(String str) {
        StringBuilder sbV = d6e.v(str, " this: ");
        sbV.append(this.a);
        Log.v("GlideRequest", sbV.toString());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    public final void h(GlideException glideException, int i) {
        boolean zF;
        boolean z;
        Drawable drawableF;
        this.b.a();
        synchronized (this.c) {
            try {
                glideException.getClass();
                this.g.getClass();
                if (4 <= i) {
                    Log.w("Glide", "Load failed for [" + this.h + "] with dimensions [" + this.z + "x" + this.A + "]", glideException);
                    glideException.d();
                }
                Drawable drawableB = null;
                this.s = null;
                this.v = sfw.FAILED;
                a7t a7tVar = this.e;
                if (a7tVar != null) {
                    a7tVar.f(this);
                }
                boolean z2 = true;
                this.B = true;
                try {
                    List<k7t> list = this.o;
                    if (list != null) {
                        zF = false;
                        for (k7t k7tVar : list) {
                            a7t a7tVar2 = this.e;
                            if (a7tVar2 != null) {
                                a7tVar2.getRoot().a();
                            }
                            zF |= k7tVar.f(glideException);
                        }
                    } else {
                        zF = false;
                    }
                    k7t k7tVar2 = this.d;
                    if (k7tVar2 == null) {
                        z = false;
                    } else {
                        a7t a7tVar3 = this.e;
                        if (a7tVar3 != null) {
                            a7tVar3.getRoot().a();
                        }
                        if (k7tVar2.f(glideException)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!(z | zF)) {
                        a7t a7tVar4 = this.e;
                        if (a7tVar4 != null && !a7tVar4.h(this)) {
                            z2 = false;
                        }
                        if (z2) {
                            if (this.h != null) {
                                drawableF = null;
                            } else {
                                drawableF = this.y;
                                if (drawableF == null) {
                                    this.j.getClass();
                                    this.y = null;
                                    drawableF = null;
                                }
                            }
                            if (drawableF == null) {
                                Drawable drawable = this.w;
                                if (drawable == null) {
                                    h63 h63Var = this.j;
                                    h63Var.getClass();
                                    this.w = null;
                                    int i2 = h63Var.e;
                                    if (i2 > 0) {
                                        Context context = this.f;
                                        this.j.getClass();
                                        drawableB = doj.B(context, context, i2, context.getTheme());
                                        this.w = drawableB;
                                    }
                                } else {
                                    drawableB = drawable;
                                }
                                drawableF = drawableB;
                            }
                            if (drawableF == null) {
                                drawableF = f();
                            }
                            this.n.i(drawableF);
                        }
                    }
                    this.B = false;
                } catch (Throwable th) {
                    this.B = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(iat iatVar, c98 c98Var) {
        this.b.a();
        iat iatVar2 = null;
        try {
            synchronized (this.c) {
                try {
                    this.s = null;
                    if (iatVar == null) {
                        h(new GlideException("Expected to receive a Resource<R> with an object of " + this.i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = iatVar.get();
                    try {
                        if (obj == null || !this.i.isAssignableFrom(obj.getClass())) {
                            this.r = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.i);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(iatVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            h(new GlideException(sb.toString()), 5);
                        } else {
                            a7t a7tVar = this.e;
                            if (a7tVar == null || a7tVar.i(this)) {
                                k(iatVar, obj, c98Var);
                                return;
                            } else {
                                this.r = null;
                                this.v = sfw.COMPLETE;
                            }
                        }
                        this.u.getClass();
                        zna.f(iatVar);
                    } catch (Throwable th) {
                        iatVar2 = iatVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (iatVar2 != null) {
                this.u.getClass();
                zna.f(iatVar2);
            }
            throw th3;
        }
    }

    @Override // defpackage.o6t
    public final boolean isRunning() {
        boolean z;
        synchronized (this.c) {
            try {
                sfw sfwVar = this.v;
                z = sfwVar == sfw.RUNNING || sfwVar == sfw.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.o6t
    public final void j() {
        synchronized (this.c) {
            try {
                if (this.B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                int i = mfj.b;
                this.t = SystemClock.elapsedRealtimeNanos();
                if (this.h == null) {
                    if (ta20.T(this.k, this.l)) {
                        this.z = this.k;
                        this.A = this.l;
                    }
                    Drawable drawable = this.y;
                    if (drawable == null) {
                        this.j.getClass();
                        drawable = null;
                        this.y = null;
                    }
                    h(new GlideException("Received null model"), drawable == null ? 5 : 3);
                    return;
                }
                sfw sfwVar = this.v;
                if (sfwVar == sfw.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (sfwVar == sfw.COMPLETE) {
                    i(this.r, c98.MEMORY_CACHE);
                    return;
                }
                List<k7t> list = this.o;
                if (list != null) {
                    for (k7t k7tVar : list) {
                    }
                }
                sfw sfwVar2 = sfw.WAITING_FOR_SIZE;
                this.v = sfwVar2;
                if (ta20.T(this.k, this.l)) {
                    l(this.k, this.l);
                } else {
                    this.n.g(this);
                }
                sfw sfwVar3 = this.v;
                if (sfwVar3 == sfw.RUNNING || sfwVar3 == sfwVar2) {
                    a7t a7tVar = this.e;
                    if (a7tVar == null || a7tVar.h(this)) {
                        this.n.c(f());
                    }
                }
                if (D) {
                    g("finished run method in " + mfj.a(this.t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(iat iatVar, Object obj, c98 c98Var) {
        a7t a7tVar = this.e;
        if (a7tVar != null) {
            a7tVar.getRoot().a();
        }
        this.v = sfw.COMPLETE;
        this.r = iatVar;
        this.g.getClass();
        if (a7tVar != null) {
            a7tVar.g(this);
        }
        this.B = true;
        try {
            List list = this.o;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((k7t) it.next()).b(obj);
                }
            }
            k7t k7tVar = this.d;
            if (k7tVar != null) {
                k7tVar.b(obj);
            }
            this.n.d(obj, this.p.L(c98Var));
        } finally {
            this.B = false;
        }
    }

    public final void l(int i, int i2) {
        Object obj;
        int iRound = i;
        this.b.a();
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                try {
                    boolean z = D;
                    if (z) {
                        g("Got onSizeReady in " + mfj.a(this.t));
                    }
                    if (this.v != sfw.WAITING_FOR_SIZE) {
                        return;
                    }
                    sfw sfwVar = sfw.RUNNING;
                    this.v = sfwVar;
                    this.j.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.z = iRound;
                    this.A = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                    if (z) {
                        g("finished setup for calling load in " + mfj.a(this.t));
                    }
                    zna znaVar = this.u;
                    e0f e0fVar = this.g;
                    Object obj3 = this.h;
                    h63 h63Var = this.j;
                    try {
                        try {
                            try {
                                try {
                                    this.s = znaVar.a(e0fVar, obj3, h63Var.j, this.z, this.A, h63Var.n, this.i, this.m, h63Var.c, h63Var.m, h63Var.k, h63Var.q, h63Var.l, h63Var.g, h63Var.r, this, this.q);
                                    if (this.v != sfwVar) {
                                        this.s = null;
                                    }
                                    if (z) {
                                        g("finished onSizeReady in " + mfj.a(this.t));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    @Override // defpackage.o6t
    public final void pause() {
        synchronized (this.c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.c) {
            obj = this.h;
            cls = this.i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
