package com.alltrails.alltrails.sync.task;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.b1w;
import defpackage.d6e;
import defpackage.h0x;
import defpackage.h1y;
import defpackage.hzg;
import defpackage.i1y;
import defpackage.io6;
import defpackage.k1y;
import defpackage.k530;
import defpackage.kl8;
import defpackage.kvw;
import defpackage.laz;
import defpackage.ln1;
import defpackage.lvw;
import defpackage.mpi;
import defpackage.n1y;
import defpackage.npi;
import defpackage.o1y;
import defpackage.ofy;
import defpackage.p1y;
import defpackage.ppi;
import defpackage.q1y;
import defpackage.r1y;
import defpackage.s1y;
import defpackage.tfj;
import defpackage.u1y;
import defpackage.vo6;
import defpackage.xnk;
import defpackage.yk6;
import defpackage.z1y;
import defpackage.z58;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/alltrails/alltrails/sync/task/SyncTaskWorker;", "Landroidx/work/CoroutineWorker;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lofy;", "telemetry", "Lio6;", "ioDispatcher", "", "Lxnk;", "tasks", "Lu1y;", "progressStore", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lofy;Lio6;Ljava/util/Set;Lu1y;)V", "j1y", "infra-sync-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SyncTaskWorker extends CoroutineWorker {
    public static final /* synthetic */ int m = 0;
    public final ofy i;
    public final io6 j;
    public final Set k;
    public final u1y l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncTaskWorker(Context context, WorkerParameters workerParameters, ofy ofyVar, io6 io6Var, Set<? extends xnk> set, u1y u1yVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        set.getClass();
        u1yVar.getClass();
        this.i = ofyVar;
        this.j = io6Var;
        this.k = set;
        this.l = u1yVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        Object next;
        Object next2;
        z58 inputData = getInputData();
        inputData.getClass();
        int runAttemptCount = getRunAttemptCount();
        long jC = inputData.c("Keys.SyncTaskWorker.SyncId", -1L);
        h1y h1yVar = i1y.Companion;
        String strD = inputData.d("Keys.SyncTaskWorker.TaskName");
        h1yVar.getClass();
        Iterator<E> it = i1y.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((i1y) next).getTaskName(), strD));
        i1y i1yVar = (i1y) next;
        if (i1yVar == null) {
            i1yVar = i1y.UNKNOWN;
        }
        s1y s1yVar = new s1y(jC, i1yVar, runAttemptCount);
        Iterator it2 = this.k.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((xnk) next2).r != i1yVar);
        xnk xnkVar = (xnk) next2;
        if (xnkVar != null) {
            return ln1.K0(this.j, new b1w(this, s1yVar, xnkVar, null), continuation);
        }
        ofy ofyVar = this.i;
        ofyVar.getClass();
        i1yVar.getClass();
        tfj.k(ofyVar.a(), "SyncTaskWorker", d6e.B("No SuspendingSyncTask registered for ", i1yVar.getTaskName(), " - dropping request"), null, null, null, 28);
        return new mpi();
    }

    public final ppi b(lvw lvwVar, s1y s1yVar, q1y q1yVar) {
        int i;
        u1y u1yVar = this.l;
        i1y i1yVar = s1yVar.b;
        q1yVar.getClass();
        o1y o1yVar = (o1y) u1yVar;
        synchronized (o1yVar) {
            try {
                i1yVar.getClass();
                n1y n1yVar = (n1y) o1yVar.a.get(i1yVar);
                int i2 = 0;
                boolean z = (n1yVar != null ? n1yVar.b : null) == null || 1 < n1yVar.b.intValue();
                z1y z1yVar = z1y.INCOMPLETE;
                i = z ? 0 : n1yVar.c + 1;
                if (!z) {
                    i2 = n1yVar.d;
                }
                o1yVar.a.put(i1yVar, new n1y(z1yVar, 1, i, i2));
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i < 3) {
            i1y i1yVar2 = s1yVar.b;
            lvwVar.getClass();
            i1yVar2.getClass();
            tfj.i(lvwVar.d, "SyncTaskWorker", d6e.m(i1yVar2.getTaskName(), " yielded with 1 items left"), null, 12);
            return new npi();
        }
        i1y i1yVar3 = s1yVar.b;
        lvwVar.getClass();
        i1yVar3.getClass();
        tfj.k(lvwVar.d, "SyncTaskWorker", i1yVar3.getTaskName() + " made no progress in " + i + " attempts with 1 left", null, null, null, 28);
        ((o1y) this.l).b(s1yVar.b);
        return new mpi();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00b3, TryCatch #4 {CancellationException -> 0x00b3, Exception -> 0x00b1, blocks: (B:26:0x008c, B:38:0x00a3, B:44:0x00b5, B:45:0x00ba, B:46:0x00bb, B:29:0x0092, B:32:0x0098, B:23:0x0055), top: B:78:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00b3, TryCatch #4 {CancellationException -> 0x00b3, Exception -> 0x00b1, blocks: (B:26:0x008c, B:38:0x00a3, B:44:0x00b5, B:45:0x00ba, B:46:0x00bb, B:29:0x0092, B:32:0x0098, B:23:0x0055), top: B:78:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00b3, TryCatch #4 {CancellationException -> 0x00b3, Exception -> 0x00b1, blocks: (B:26:0x008c, B:38:0x00a3, B:44:0x00b5, B:45:0x00ba, B:46:0x00bb, B:29:0x0092, B:32:0x0098, B:23:0x0055), top: B:78:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00b3, TryCatch #4 {CancellationException -> 0x00b3, Exception -> 0x00b1, blocks: (B:26:0x008c, B:38:0x00a3, B:44:0x00b5, B:45:0x00ba, B:46:0x00bb, B:29:0x0092, B:32:0x0098, B:23:0x0055), top: B:78:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[Catch: Exception -> 0x00b1, CancellationException -> 0x00b3, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x00b3, Exception -> 0x00b1, blocks: (B:26:0x008c, B:38:0x00a3, B:44:0x00b5, B:45:0x00ba, B:46:0x00bb, B:29:0x0092, B:32:0x0098, B:23:0x0055), top: B:78:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x0110  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x0137 A[Catch: all -> 0x013a, TryCatch #1 {all -> 0x013a, blocks: (B:62:0x0124, B:64:0x0137, B:68:0x013d), top: B:74:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object c(laz lazVar, xnk xnkVar, s1y s1yVar, yk6 yk6Var) {
        k1y k1yVar;
        boolean z;
        String str;
        i1y i1yVar;
        o1y o1yVar;
        n1y n1yVar;
        int i;
        r1y r1yVar;
        byte b;
        laz lazVar2 = lazVar;
        s1y s1yVar2 = s1yVar;
        if (yk6Var instanceof k1y) {
            k1yVar = (k1y) yk6Var;
            int i2 = k1yVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                k1yVar.l = i2 - Level.ALL_INT;
            } else {
                k1yVar = new k1y(this, yk6Var);
            }
        } else {
            k1yVar = new k1y(this, yk6Var);
        }
        Object objF = k1yVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = k1yVar.l;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s1y s1yVar3 = k1yVar.i;
            laz lazVar3 = k1yVar.h;
            try {
                hzg.W(objF);
                s1yVar2 = s1yVar3;
                lazVar2 = lazVar3;
                r1yVar = (r1y) objF;
                if (r1yVar == null) {
                    b = -1;
                } else if (r1yVar instanceof q1y) {
                    b = 0;
                } else if (r1yVar instanceof p1y) {
                    b = 1;
                } else {
                    b = -2;
                }
                if (b != 0) {
                    return b(lazVar2, s1yVar2, (q1y) r1yVar);
                }
                if (b == 1) {
                    throw new NoWhenBranchMatchedException();
                }
                ((o1y) this.l).c(s1yVar2.b);
                return ppi.a();
            } catch (CancellationException e) {
                e = e;
                s1yVar2 = s1yVar3;
                lazVar2 = lazVar3;
                CancellationException cancellationException = e;
                u1y u1yVar = this.l;
                i1yVar = s1yVar2.b;
                o1yVar = (o1y) u1yVar;
                synchronized (o1yVar) {
                    try {
                        i1yVar.getClass();
                        n1yVar = (n1y) o1yVar.a.get(i1yVar);
                        LinkedHashMap linkedHashMap = o1yVar.a;
                        z1y z1yVar = z1y.CANCELLED;
                        if (n1yVar != null) {
                            i = n1yVar.d;
                        } else {
                            i = 0;
                        }
                        linkedHashMap.put(i1yVar, new n1y(z1yVar, null, 0, i));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                i1y i1yVar2 = s1yVar2.b;
                lazVar2.getClass();
                i1yVar2.getClass();
                tfj.h(lazVar2.d, "SyncTaskWorker", d6e.m(i1yVar2.getTaskName(), " was stopped"), cancellationException, null, null, 24);
                throw cancellationException;
            } catch (Exception e2) {
                e = e2;
                s1yVar2 = s1yVar3;
                lazVar2 = lazVar3;
                Exception exc = e;
                int i4 = ((o1y) this.l).b(s1yVar2.b).d;
                z = i4 >= 3;
                i1y i1yVar3 = s1yVar2.b;
                lazVar2.getClass();
                i1yVar3.getClass();
                kvw kvwVar = lazVar2.d;
                String taskName = i1yVar3.getTaskName();
                if (z) {
                    str = "giving up";
                } else {
                    str = "retrying";
                }
                tfj.k(kvwVar, "SyncTaskWorker", taskName + " failed (" + i4 + " consecutive), " + str, exc, null, null, 24);
                return !z ? new npi() : new mpi();
            }
        }
        hzg.W(objF);
        try {
            tfj.b(lazVar2.d, "SyncTaskWorker", "Starting SyncTaskWorker for " + xnkVar.r, null, 12);
            ((o1y) this.l).a(s1yVar2.b);
            kl8 kl8VarD = xnkVar.D(new h0x(this, (byte) 6));
            k1yVar.h = lazVar2;
            k1yVar.i = s1yVar2;
            k1yVar.l = 1;
            objF = xnkVar.F(lazVar2, kl8VarD, k1yVar);
            if (objF == obj) {
                return obj;
            }
            r1yVar = (r1y) objF;
            if (r1yVar == null) {
                b = -1;
            } else if (r1yVar instanceof q1y) {
                b = 0;
            } else if (r1yVar instanceof p1y) {
                b = 1;
            } else {
                b = -2;
            }
            if (b != 0) {
                return b(lazVar2, s1yVar2, (q1y) r1yVar);
            }
            if (b == 1) {
                throw new NoWhenBranchMatchedException();
            }
            ((o1y) this.l).c(s1yVar2.b);
            return ppi.a();
        } catch (CancellationException e3) {
            e = e3;
            CancellationException cancellationException2 = e;
            u1y u1yVar2 = this.l;
            i1yVar = s1yVar2.b;
            o1yVar = (o1y) u1yVar2;
            synchronized (o1yVar) {
                i1yVar.getClass();
                n1yVar = (n1y) o1yVar.a.get(i1yVar);
                LinkedHashMap linkedHashMap2 = o1yVar.a;
                z1y z1yVar2 = z1y.CANCELLED;
                if (n1yVar != null) {
                    i = n1yVar.d;
                } else {
                    i = 0;
                }
                linkedHashMap2.put(i1yVar, new n1y(z1yVar2, null, 0, i));
                i1y i1yVar4 = s1yVar2.b;
                lazVar2.getClass();
                i1yVar4.getClass();
                tfj.h(lazVar2.d, "SyncTaskWorker", d6e.m(i1yVar4.getTaskName(), " was stopped"), cancellationException2, null, null, 24);
                throw cancellationException2;
            }
        } catch (Exception e4) {
            e = e4;
            Exception exc2 = e;
            int i5 = ((o1y) this.l).b(s1yVar2.b).d;
            if (i5 >= 3) {
            }
            i1y i1yVar5 = s1yVar2.b;
            lazVar2.getClass();
            i1yVar5.getClass();
            kvw kvwVar2 = lazVar2.d;
            String taskName2 = i1yVar5.getTaskName();
            if (z) {
                str = "retrying";
            } else {
                str = "giving up";
            }
            tfj.k(kvwVar2, "SyncTaskWorker", taskName2 + " failed (" + i5 + " consecutive), " + str, exc2, null, null, 24);
            if (!z) {
            }
        }
    }
}
