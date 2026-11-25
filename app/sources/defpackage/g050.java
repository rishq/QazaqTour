package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g050 implements Runnable {
    public final /* synthetic */ byte b;
    public Object c;
    public final Object d;

    public /* synthetic */ g050(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        nj60 nj60Var = (nj60) this.d;
        synchronized (nj60Var.d) {
            try {
                OnCompleteListener onCompleteListener = (OnCompleteListener) nj60Var.e;
                if (onCompleteListener != null) {
                    onCompleteListener.onComplete((Task) this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        az60 az60Var = (az60) this.c;
        IBinder iBinder = (IBinder) this.d;
        synchronized (az60Var) {
            if (iBinder == null) {
                az60Var.a("Null service connection");
                return;
            }
            try {
                az60Var.d = new fzq(iBinder);
                az60Var.b = (byte) 2;
                ((ScheduledExecutorService) az60Var.g.c).execute(new op60(az60Var, (byte) 0));
            } catch (RemoteException e) {
                az60Var.a(e.getMessage());
            }
        }
    }

    private final void c() {
        nj60 nj60Var = (nj60) this.d;
        synchronized (nj60Var.d) {
            try {
                l7o l7oVar = (l7o) nj60Var.e;
                if (l7oVar != null) {
                    l7oVar.onSuccess(((Task) this.c).getResult());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        az60 az60Var = (az60) this.c;
        int i = ((z070) this.d).a;
        synchronized (az60Var) {
            z070 z070Var = (z070) az60Var.f.get(i);
            if (z070Var != null) {
                Log.w("MessengerIpcClient", "Timing out request: " + i);
                az60Var.f.remove(i);
                z070Var.b(new zzt("Timed out waiting for response", null));
                az60Var.c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r1 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        ((java.lang.Runnable) r9.c).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        defpackage.cmv.g.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r9.c), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        r9.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e() {
        /*
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r9.d     // Catch: java.lang.Throwable -> L5a
            cmv r2 = (defpackage.cmv) r2     // Catch: java.lang.Throwable -> L5a
            java.util.ArrayDeque r2 = r2.c     // Catch: java.lang.Throwable -> L5a
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r9.d     // Catch: java.lang.Throwable -> L20
            cmv r0 = (defpackage.cmv) r0     // Catch: java.lang.Throwable -> L20
            amv r3 = r0.d     // Catch: java.lang.Throwable -> L20
            amv r4 = defpackage.amv.RUNNING     // Catch: java.lang.Throwable -> L20
            if (r3 != r4) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L48
        L18:
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.interrupt()
            goto L48
        L20:
            r9 = move-exception
            goto L7f
        L22:
            long r5 = r0.e     // Catch: java.lang.Throwable -> L20
            r7 = 1
            long r5 = r5 + r7
            r0.e = r5     // Catch: java.lang.Throwable -> L20
            r0.d = r4     // Catch: java.lang.Throwable -> L20
            r0 = 1
        L2c:
            java.lang.Object r3 = r9.d     // Catch: java.lang.Throwable -> L20
            cmv r3 = (defpackage.cmv) r3     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r3 = r3.c     // Catch: java.lang.Throwable -> L20
            java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
            r9.c = r3     // Catch: java.lang.Throwable -> L20
            if (r3 != 0) goto L49
            java.lang.Object r9 = r9.d     // Catch: java.lang.Throwable -> L20
            cmv r9 = (defpackage.cmv) r9     // Catch: java.lang.Throwable -> L20
            amv r0 = defpackage.amv.IDLE     // Catch: java.lang.Throwable -> L20
            r9.d = r0     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L48
            goto L18
        L48:
            return
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5a
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r9.c     // Catch: java.lang.Throwable -> L5c java.lang.RuntimeException -> L5e
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5c java.lang.RuntimeException -> L5e
            r3.run()     // Catch: java.lang.Throwable -> L5c java.lang.RuntimeException -> L5e
        L57:
            r9.c = r2     // Catch: java.lang.Throwable -> L5a
            goto L2
        L5a:
            r9 = move-exception
            goto L81
        L5c:
            r0 = move-exception
            goto L7c
        L5e:
            r3 = move-exception
            java.util.logging.Logger r4 = defpackage.cmv.g     // Catch: java.lang.Throwable -> L5c
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c
            r6.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r7 = r9.c     // Catch: java.lang.Throwable -> L5c
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5c
            r6.append(r7)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5c
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5c
            goto L57
        L7c:
            r9.c = r2     // Catch: java.lang.Throwable -> L5a
            throw r0     // Catch: java.lang.Throwable -> L5a
        L7f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r9     // Catch: java.lang.Throwable -> L5a
        L81:
            if (r1 == 0) goto L8a
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L8a:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g050.e():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thA;
        int i = 0;
        switch (this.b) {
            case 0:
                hr40 hr40Var = (hr40) this.d;
                r250 r250Var = (r250) this.c;
                if ((r250Var instanceof k550) && (thA = ((k550) r250Var).a()) != null) {
                    hr40Var.a(thA);
                    return;
                }
                try {
                    boolean zIsDone = r250Var.isDone();
                    Future future = r250Var;
                    if (!zIsDone) {
                        throw new IllegalStateException(cny.g("Future was expected to be done: %s", r250Var));
                    }
                    while (true) {
                        try {
                            Object obj = future.get();
                            if (i != 0) {
                                Thread.currentThread().interrupt();
                            }
                            hr40Var.b(obj);
                            return;
                        } catch (InterruptedException unused) {
                            i = 1;
                            future = future;
                        } catch (Throwable th) {
                            if (i != 0) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    hr40Var.a(e.getCause());
                    return;
                } catch (Throwable th2) {
                    hr40Var.a(th2);
                    return;
                }
                break;
            case 1:
                tgj tgjVarD = tgj.d();
                String str = vt8.d;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                t930 t930Var = (t930) this.c;
                sb.append(t930Var.a);
                tgjVarD.a(str, sb.toString());
                ((vt8) this.d).a.c(t930Var);
                return;
            case 2:
                break;
            case 3:
                ((qhn) this.d).b.b((yd5) this.c);
                return;
            case 4:
                try {
                    e();
                    return;
                } catch (Error e2) {
                    synchronized (((cmv) this.d).c) {
                        ((cmv) this.d).d = amv.IDLE;
                        throw e2;
                    }
                }
            case 5:
                try {
                    ((Runnable) this.d).run();
                    synchronized (((imv) this.c).f) {
                        ((imv) this.c).a();
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    synchronized (((imv) this.c).f) {
                        ((imv) this.c).a();
                        throw th3;
                    }
                }
            case 6:
                if (((la30) this.d).q.b instanceof p2) {
                    return;
                }
                try {
                    ((puv) this.c).get();
                    tgj.d().a(la30.s, "Starting work for " + ((la30) this.d).e.c);
                    la30 la30Var = (la30) this.d;
                    la30Var.q.j(la30Var.f.startWork());
                    return;
                } catch (Throwable th4) {
                    ((la30) this.d).q.i(th4);
                    return;
                }
            case 7:
                String str2 = (String) this.c;
                la30 la30Var2 = (la30) this.d;
                t930 t930Var2 = la30Var2.e;
                try {
                    try {
                        ppi ppiVar = (ppi) la30Var2.q.get();
                        if (ppiVar == null) {
                            tgj.d().b(la30.s, t930Var2.c + " returned a null result. Treating it as a failure.");
                        } else {
                            tgj.d().a(la30.s, t930Var2.c + " returned a " + ppiVar + ".");
                            la30Var2.h = ppiVar;
                        }
                    } catch (Throwable th5) {
                        la30Var2.b();
                        throw th5;
                    }
                    break;
                } catch (InterruptedException e3) {
                    e = e3;
                    tgj.d().c(la30.s, str2 + " failed because it threw an exception/error", e);
                } catch (CancellationException e4) {
                    tgj tgjVarD2 = tgj.d();
                    String str3 = la30.s;
                    String str4 = str2 + " was cancelled";
                    if (tgjVarD2.a <= 4) {
                        Log.i(str3, str4, e4);
                    }
                } catch (ExecutionException e5) {
                    e = e5;
                    tgj.d().c(la30.s, str2 + " failed because it threw an exception/error", e);
                }
                la30Var2.b();
                return;
            case 8:
                ((xn30) this.d).c4((zak) this.c);
                return;
            case 9:
                ua3 ua3Var = (ua3) this.c;
                kx50 kx50Var = (kx50) this.d;
                do60 do60Var = do60.EXECUTE_ASYNC_TIMEOUT;
                db3 db3Var = cw40.k;
                ua3Var.z(do60Var, 3, db3Var);
                kx50Var.o(db3Var);
                return;
            case 10:
                ua3 ua3Var2 = (ua3) this.c;
                db3 db3Var2 = (db3) this.d;
                bsr bsrVarQ = ua3Var2.f.q();
                d9b d9bVar = ua3Var2.f;
                if (bsrVarQ != null) {
                    ((lng) d9bVar.q()).D(db3Var2, null);
                    return;
                } else {
                    tq40.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 11:
                ua3 ua3Var3 = (ua3) this.c;
                ox50 ox50Var = (ox50) this.d;
                do60 do60Var2 = do60.EXECUTE_ASYNC_TIMEOUT;
                db3 db3Var3 = cw40.k;
                ua3Var3.z(do60Var2, 9, db3Var3);
                ox50Var.h(db3Var3, tl40.t());
                return;
            case 12:
                Task task = (Task) this.c;
                boolean zIsCanceled = task.isCanceled();
                l350 l350Var = (l350) this.d;
                w470 w470Var = l350Var.e;
                if (zIsCanceled) {
                    w470Var.d();
                    return;
                }
                try {
                    w470Var.a(l350Var.d.l(task));
                    return;
                } catch (RuntimeExecutionException e6) {
                    if (e6.getCause() instanceof Exception) {
                        w470Var.c((Exception) e6.getCause());
                        return;
                    } else {
                        w470Var.c(e6);
                        return;
                    }
                } catch (Exception e7) {
                    w470Var.c(e7);
                    return;
                }
            case 13:
                l350 l350Var2 = (l350) this.d;
                w470 w470Var2 = l350Var2.e;
                try {
                    Task task2 = (Task) l350Var2.d.l((Task) this.c);
                    if (task2 == null) {
                        w470Var2.c(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    og9 og9Var = jey.b;
                    task2.addOnSuccessListener(og9Var, l350Var2);
                    task2.addOnFailureListener(og9Var, l350Var2);
                    task2.addOnCanceledListener(og9Var, l350Var2);
                    return;
                } catch (RuntimeExecutionException e8) {
                    if (e8.getCause() instanceof Exception) {
                        w470Var2.c((Exception) e8.getCause());
                        return;
                    } else {
                        w470Var2.c(e8);
                        return;
                    }
                } catch (Exception e9) {
                    w470Var2.c(e9);
                    return;
                }
            case 14:
                a();
                return;
            case 15:
                b();
                return;
            case 16:
                c();
                return;
            case 17:
                d();
                return;
            default:
                nj60 nj60Var = (nj60) this.d;
                w470 w470Var3 = (w470) nj60Var.e;
                try {
                    Task taskK = ((pox) nj60Var.d).k(((Task) this.c).getResult());
                    if (taskK == null) {
                        w470Var3.c(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    og9 og9Var2 = jey.b;
                    taskK.addOnSuccessListener(og9Var2, nj60Var);
                    taskK.addOnFailureListener(og9Var2, nj60Var);
                    taskK.addOnCanceledListener(og9Var2, nj60Var);
                    return;
                } catch (RuntimeExecutionException e10) {
                    if (e10.getCause() instanceof Exception) {
                        nj60Var.p((Exception) e10.getCause());
                        return;
                    } else {
                        w470Var3.c(e10);
                        return;
                    }
                } catch (CancellationException unused2) {
                    nj60Var.e();
                    return;
                } catch (Exception e11) {
                    w470Var3.c(e11);
                    return;
                }
        }
        while (true) {
            try {
                ((Runnable) this.c).run();
            } catch (Throwable th6) {
                si3.E(h.b, th6);
            }
            try {
                Runnable runnableR = ((n9i) this.d).r();
                if (runnableR == null) {
                    return;
                }
                this.c = runnableR;
                i++;
                if (i >= 16) {
                    n9i n9iVar = (n9i) this.d;
                    if (al6.Q0(n9iVar.c, n9iVar)) {
                        n9i n9iVar2 = (n9i) this.d;
                        al6.P0(n9iVar2.c, n9iVar2, this);
                        return;
                    }
                }
            } catch (Throwable th7) {
                n9i n9iVar3 = (n9i) this.d;
                synchronized (n9iVar3.g) {
                    n9i.h.decrementAndGet(n9iVar3);
                    throw th7;
                }
            }
        }
    }

    public String toString() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                c9j c9jVar = new c9j(g050.class.getSimpleName());
                ne20 ne20Var = new ne20((byte) 8);
                ((ne20) c9jVar.e).d = ne20Var;
                c9jVar.e = ne20Var;
                ne20Var.c = (hr40) obj;
                return c9jVar.toString();
            case 4:
                Runnable runnable = (Runnable) this.c;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                return "SequentialExecutorWorker{state=" + ((cmv) obj).d + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ g050(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public g050(cmv cmvVar) {
        this.b = (byte) 4;
        this.d = cmvVar;
    }
}
