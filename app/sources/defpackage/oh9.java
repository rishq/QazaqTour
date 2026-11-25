package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oh9 {
    public static HandlerThread e;
    public static Handler f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public oh9(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.c = uuidRandomUUID;
        String string = ((UUID) this.c).toString();
        string.getClass();
        this.b = new t930(string, (t830) null, cls.getName(), (String) null, (z58) null, (z58) null, 0L, 0L, 0L, (a96) null, 0, (yy2) null, 0L, 0L, 0L, 0L, false, (vco) null, 0, 0L, 0, 0, 8388602);
        this.d = muv.d(cls.getName());
    }

    public void a() {
        yh9 yh9Var = (yh9) this.d;
        synchronized (yh9Var) {
            try {
                if (this.a) {
                    throw new IllegalStateException("Check failed.");
                }
                if (Intrinsics.f(((rh9) this.c).g, this)) {
                    yh9Var.b(this, false);
                }
                this.a = true;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public o8o b() {
        if (this.a && ((t930) this.b).j.c) {
            k530.l("Cannot set backoff criteria on an idle mode job");
            return null;
        }
        o8o o8oVar = new o8o((UUID) this.c, (t930) this.b, (Set) this.d);
        a96 a96Var = ((t930) this.b).j;
        boolean z = !a96Var.h.isEmpty() || a96Var.d || a96Var.b || a96Var.c;
        t930 t930Var = (t930) this.b;
        if (t930Var.q) {
            if (z) {
                k530.l("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (t930Var.g > 0) {
                k530.l("Expedited jobs cannot be delayed");
                return null;
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        i(uuidRandomUUID);
        return o8oVar;
    }

    public void c() {
        yh9 yh9Var = (yh9) this.d;
        synchronized (yh9Var) {
            try {
                if (this.a) {
                    throw new IllegalStateException("Check failed.");
                }
                if (Intrinsics.f(((rh9) this.c).g, this)) {
                    yh9Var.b(this, true);
                }
                this.a = true;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z) {
        zh9 zh9Var = (zh9) this.d;
        synchronized (zh9Var) {
            try {
                if (this.a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (Intrinsics.f(((sh9) this.c).g, this)) {
                    zh9Var.a(this, z);
                }
                this.a = true;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        rh9 rh9Var = (rh9) this.c;
        if (Intrinsics.f(rh9Var.g, this)) {
            yh9 yh9Var = (yh9) this.d;
            if (yh9Var.l) {
                yh9Var.b(this, false);
            } else {
                rh9Var.f = true;
            }
        }
    }

    public oqp f(int i) {
        oqp oqpVar;
        zh9 zh9Var = (zh9) this.d;
        synchronized (zh9Var) {
            if (this.a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.b)[i] = true;
            Object obj = ((sh9) this.c).d.get(i);
            wh9 wh9Var = zh9Var.q;
            oqp oqpVar2 = (oqp) obj;
            if (!wh9Var.h(oqpVar2)) {
                i.a(wh9Var.r(oqpVar2));
            }
            oqpVar = (oqp) obj;
        }
        return oqpVar;
    }

    public ygw g(int i) {
        c82 c82Var;
        yh9 yh9Var = (yh9) this.d;
        synchronized (yh9Var) {
            try {
                if (this.a) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.f(((rh9) this.c).g, this)) {
                    return new pd3();
                }
                if (!((rh9) this.c).e) {
                    boolean[] zArr = (boolean[]) this.b;
                    zArr.getClass();
                    zArr[i] = true;
                }
                File file = (File) ((rh9) this.c).d.get(i);
                try {
                    file.getClass();
                    byte b = 0;
                    try {
                        Logger logger = t3o.a;
                        c82Var = new c82(new FileOutputStream(file, false), new evy());
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        Logger logger2 = t3o.a;
                        c82Var = new c82(new FileOutputStream(file, false), new evy());
                    }
                    return new obc(c82Var, new ba1(yh9Var, this, (byte) 3), b);
                } catch (FileNotFoundException unused2) {
                    return new pd3();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(yy2 yy2Var, long j, TimeUnit timeUnit) {
        yy2Var.getClass();
        timeUnit.getClass();
        this.a = true;
        t930 t930Var = (t930) this.b;
        t930Var.l = yy2Var;
        t930Var.d(timeUnit.toMillis(j));
    }

    public void i(UUID uuid) {
        uuid.getClass();
        this.c = uuid;
        String string = uuid.toString();
        string.getClass();
        t930 t930Var = (t930) this.b;
        this.b = new t930(string, t930Var.b, t930Var.c, t930Var.d, new z58(t930Var.e), new z58(t930Var.f), t930Var.g, t930Var.h, t930Var.i, new a96(t930Var.j), t930Var.k, t930Var.l, t930Var.m, t930Var.n, t930Var.o, t930Var.p, t930Var.q, t930Var.r, t930Var.s, t930Var.u, t930Var.v, t930Var.w, 524288);
    }

    public void j(long j) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.getClass();
        ((t930) this.b).g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > ((t930) this.b).g) {
            return;
        }
        k530.l("The given initial delay is too large and will cause an overflow!");
    }

    public void k(Duration duration) {
        duration.getClass();
        ((t930) this.b).g = xu9.a(duration);
        if (Long.MAX_VALUE - System.currentTimeMillis() > ((t930) this.b).g) {
            return;
        }
        k530.l("The given initial delay is too large and will cause an overflow!");
    }

    public boolean l(String str, String str2) {
        synchronized (this) {
            try {
                if (!((pih) ((AtomicMarkableReference) this.c).getReference()).b(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.c;
                atomicMarkableReference.set((pih) atomicMarkableReference.getReference(), true);
                z1 z1Var = new z1(this, (byte) 18);
                AtomicReference atomicReference = (AtomicReference) this.b;
                while (!atomicReference.compareAndSet(null, z1Var)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                ((jr6) ((ko40) ((lxc) this.d).c).d).b(z1Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public oh9(lxc lxcVar, boolean z) {
        this.d = lxcVar;
        this.b = new AtomicReference(null);
        this.a = z;
        this.c = new AtomicMarkableReference(new pih(z ? 8192 : 1024), false);
    }

    public oh9(byte b) {
        switch (b) {
            case 3:
                this.c = new Object();
                this.b = new ArrayList();
                this.d = new ArrayList();
                this.a = true;
                break;
            default:
                this.c = new SparseIntArray[9];
                this.b = new ArrayList();
                this.d = new j0e(this);
                this.a = true;
                break;
        }
    }

    public oh9(zh9 zh9Var, sh9 sh9Var) {
        this.d = zh9Var;
        this.c = sh9Var;
        this.b = new boolean[2];
    }

    public oh9(yh9 yh9Var, rh9 rh9Var) {
        boolean[] zArr;
        this.d = yh9Var;
        this.c = rh9Var;
        if (rh9Var.e) {
            zArr = null;
        } else {
            yh9Var.getClass();
            zArr = new boolean[2];
        }
        this.b = zArr;
    }
}
