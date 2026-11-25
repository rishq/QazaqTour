package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n1s implements xv3 {
    public final OkHttpClient b;
    public final n6t c;
    public final boolean d;
    public final e0a e;
    public final pxa f;
    public final m1s g;
    public final AtomicBoolean h;
    public Object i;
    public qza j;
    public q1s k;
    public boolean l;
    public oza m;
    public boolean n;
    public boolean o;
    public boolean p;
    public volatile boolean q;
    public volatile oza r;
    public volatile q1s s;

    public n1s(OkHttpClient okHttpClient, n6t n6tVar, boolean z) {
        n6tVar.getClass();
        this.b = okHttpClient;
        this.c = n6tVar;
        this.d = z;
        this.e = okHttpClient.connectionPool().a;
        this.f = okHttpClient.eventListenerFactory().b(this);
        m1s m1sVar = new m1s(this);
        m1sVar.g(okHttpClient.callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.g = m1sVar;
        this.h = new AtomicBoolean();
        this.p = true;
    }

    public final void a(q1s q1sVar) {
        byte[] bArr = ua20.a;
        if (this.k != null) {
            k530.f("Check failed.");
        } else {
            this.k = q1sVar;
            q1sVar.p.add(new l1s(this, this.i));
        }
    }

    public final IOException b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        byte[] bArr = ua20.a;
        q1s q1sVar = this.k;
        if (q1sVar != null) {
            synchronized (q1sVar) {
                socketI = i();
            }
            if (this.k == null) {
                if (socketI != null) {
                    ua20.e(socketI);
                }
                this.f.connectionReleased(this, q1sVar);
            } else if (socketI != null) {
                k530.f("Check failed.");
                return null;
            }
        }
        if (!this.l && this.g.j()) {
            interruptedIOException = new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        pxa pxaVar = this.f;
        if (iOException == null) {
            pxaVar.callEnd(this);
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        pxaVar.callFailed(this, interruptedIOException);
        return interruptedIOException;
    }

    public final void c(jw3 jw3Var) {
        k1s k1sVar;
        if (!this.h.compareAndSet(false, true)) {
            k530.f("Already Executed");
            return;
        }
        yeq yeqVar = yeq.a;
        this.i = yeq.a.g();
        this.f.callStart(this);
        mi9 mi9VarDispatcher = this.b.dispatcher();
        k1s k1sVar2 = new k1s(this, jw3Var);
        mi9VarDispatcher.getClass();
        synchronized (mi9VarDispatcher) {
            mi9VarDispatcher.c.add(k1sVar2);
            if (!this.d) {
                String str = this.c.a.d;
                Iterator it = mi9VarDispatcher.d.iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = mi9VarDispatcher.c.iterator();
                        do {
                            if (!it2.hasNext()) {
                                k1sVar = null;
                                break;
                            }
                            k1sVar = (k1s) it2.next();
                        } while (!Intrinsics.f(k1sVar.d.c.a.d, str));
                    } else {
                        k1sVar = (k1s) it.next();
                    }
                } while (!Intrinsics.f(k1sVar.d.c.a.d, str));
                if (k1sVar != null) {
                    k1sVar2.c = k1sVar.c;
                }
            }
            Unit unit = Unit.a;
        }
        mi9VarDispatcher.d();
    }

    public final void cancel() {
        Socket socket;
        if (this.q) {
            return;
        }
        this.q = true;
        oza ozaVar = this.r;
        if (ozaVar != null) {
            ozaVar.d.cancel();
        }
        q1s q1sVar = this.s;
        if (q1sVar != null && (socket = q1sVar.c) != null) {
            ua20.e(socket);
        }
        this.f.canceled(this);
    }

    public final Object clone() {
        return new n1s(this.b, this.c, this.d);
    }

    public final kbt d() {
        if (!this.h.compareAndSet(false, true)) {
            k530.f("Already Executed");
            return null;
        }
        this.g.i();
        yeq yeqVar = yeq.a;
        this.i = yeq.a.g();
        this.f.callStart(this);
        try {
            mi9 mi9VarDispatcher = this.b.dispatcher();
            synchronized (mi9VarDispatcher) {
                mi9VarDispatcher.e.add(this);
            }
            kbt kbtVarF = f();
            mi9 mi9VarDispatcher2 = this.b.dispatcher();
            mi9VarDispatcher2.getClass();
            mi9VarDispatcher2.b(mi9VarDispatcher2.e, this);
            return kbtVarF;
        } catch (Throwable th) {
            mi9 mi9VarDispatcher3 = this.b.dispatcher();
            mi9VarDispatcher3.getClass();
            mi9VarDispatcher3.b(mi9VarDispatcher3.e, this);
            throw th;
        }
    }

    public final void e(boolean z) {
        oza ozaVar;
        synchronized (this) {
            if (!this.p) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.a;
        }
        if (z && (ozaVar = this.r) != null) {
            ozaVar.d.cancel();
            ozaVar.a.g(ozaVar, true, true, null);
        }
        this.m = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009c  */
    public final kbt f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        oz4.w(arrayList, this.b.interceptors());
        arrayList.add(new el3(this.b, (byte) 2));
        arrayList.add(new el3(this.b.cookieJar()));
        byte b = 1;
        arrayList.add(new el3(this.b.cache(), b));
        arrayList.add(qv5.a);
        if (!this.d) {
            oz4.w(arrayList, this.b.networkInterceptors());
        }
        arrayList.add(new bw3(this.d));
        try {
            kbt kbtVarB = new w1s(this, arrayList, 0, null, this.c, this.b.connectTimeoutMillis(), this.b.readTimeoutMillis(), this.b.writeTimeoutMillis()).b(this.c);
            if (this.q) {
                ua20.d(kbtVarB);
                throw new IOException("Canceled");
            }
            h(null);
            return kbtVarB;
        } catch (IOException e) {
            try {
                IOException iOExceptionH = h(e);
                iOExceptionH.getClass();
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                if (b == 0) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            b = 0;
            if (b == 0) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:34:0x0040, B:14:0x001a), top: B:54:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:34:0x0040, B:14:0x001a), top: B:54:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0030  */
    public final IOException g(oza ozaVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ozaVar.getClass();
        if (ozaVar.equals(this.r)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.n) {
                            if (z) {
                                this.n = false;
                            }
                            if (z2) {
                                this.o = false;
                            }
                            z5 = this.n;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.o) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.n = false;
                            }
                            if (z2) {
                                this.o = false;
                            }
                            z5 = this.n;
                            if (z5 || this.o) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.o && !this.p) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                    Unit unit2 = Unit.a;
                }
            }
            if (z3) {
                this.r = null;
                q1s q1sVar = this.k;
                if (q1sVar != null) {
                    synchronized (q1sVar) {
                        q1sVar.m++;
                    }
                }
            }
            if (z4) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.p) {
                    this.p = false;
                    if (!this.n && !this.o) {
                        z = true;
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        q1s q1sVar = this.k;
        q1sVar.getClass();
        byte[] bArr = ua20.a;
        ArrayList arrayList = q1sVar.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.f(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            k530.f("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.k = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        q1sVar.q = System.nanoTime();
        e0a e0aVar = this.e;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) e0aVar.e;
        ley leyVar = (ley) e0aVar.c;
        byte[] bArr2 = ua20.a;
        if (!q1sVar.j) {
            leyVar.c((vh9) e0aVar.d, 0L);
            return null;
        }
        q1sVar.j = true;
        concurrentLinkedQueue.remove(q1sVar);
        if (concurrentLinkedQueue.isEmpty()) {
            leyVar.a();
        }
        Socket socket = q1sVar.d;
        socket.getClass();
        return socket;
    }

    public final void j() {
        if (this.l) {
            k530.f("Check failed.");
        } else {
            this.l = true;
            this.g.j();
        }
    }
}
