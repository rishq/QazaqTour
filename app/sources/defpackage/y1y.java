package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.sync.task.SyncTaskWorker;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y1y {
    public static final long c;
    public static final /* synthetic */ int d = 0;
    public final wvh a;
    public final ofy b;

    static {
        vu9 vu9Var = wu9.c;
        c = bb20.G0(60, cv9.SECONDS);
    }

    public y1y(wvh wvhVar, ofy ofyVar) {
        wvhVar.getClass();
        ofyVar.getClass();
        this.a = wvhVar;
        this.b = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(y830 y830Var, s1y s1yVar, yk6 yk6Var) {
        w1y w1yVar;
        if (yk6Var instanceof w1y) {
            w1yVar = (w1y) yk6Var;
            int i = w1yVar.j;
            if ((i & Level.ALL_INT) != 0) {
                w1yVar.j = i - Level.ALL_INT;
            } else {
                w1yVar = new w1y(this, yk6Var);
            }
        } else {
            w1yVar = new w1y(this, yk6Var);
        }
        Object objP = w1yVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w1yVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objP);
            ycd ycdVarE = s9j.E(y830Var.c.E(), ((i930) y830Var.d).b, s1yVar.a());
            ycdVarE.getClass();
            lpn lpnVar = new lpn(2, continuation, (byte) 16);
            w1yVar.j = 1;
            objP = cn3.P(ycdVarE, lpnVar, w1yVar);
            if (objP == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objP);
        }
        List list = (List) objP;
        if (list == null) {
            return null;
        }
        List list2 = list;
        boolean z = list2 instanceof Collection;
        if (!z || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((u830) it.next()).b == t830.CANCELLED) {
                    return v1y.CANCELLED;
                }
            }
        }
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((u830) it2.next()).b != t830.SUCCEEDED) {
                    return v1y.FAILED;
                }
            }
        }
        return v1y.SUCCEEDED;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Enum b(xnk xnkVar, long j, yk6 yk6Var) {
        x1y x1yVar;
        Set set;
        long j2;
        xnk xnkVar2 = xnkVar;
        if (yk6Var instanceof x1y) {
            x1yVar = (x1y) yk6Var;
            int i = x1yVar.k;
            if ((i & Level.ALL_INT) != 0) {
                x1yVar.k = i - Level.ALL_INT;
            } else {
                x1yVar = new x1y(this, yk6Var);
            }
        } else {
            x1yVar = new x1y(this, yk6Var);
        }
        x1y x1yVar2 = x1yVar;
        Object objA0 = x1yVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x1yVar2.k;
        long j3 = c;
        ofy ofyVar = this.b;
        if (i2 == 0) {
            hzg.W(objA0);
            Object obj = this.a.get();
            obj.getClass();
            y830 y830Var = (y830) obj;
            i1y i1yVar = xnkVar2.r;
            s1y s1yVar = new s1y(j, i1yVar, 0);
            String strA = s1yVar.a();
            v1b v1bVar = v1b.KEEP;
            oh9 oh9Var = new oh9(SyncTaskWorker.class);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            l0n l0nVar = l0n.CONNECTED;
            l0nVar.getClass();
            ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
            oh9Var.h(yy2.LINEAR, 10000L, TimeUnit.MILLISECONDS);
            an1 an1Var = new an1((byte) 1);
            HashMap map = new HashMap();
            map.put("Keys.SyncTaskWorker.SyncId", Long.valueOf(j));
            map.put("Keys.SyncTaskWorker.TaskName", i1yVar.getTaskName());
            z58 z58Var = new z58(map);
            z58.e(z58Var);
            an1Var.f(z58Var.a);
            an1Var.a.put("WORKER_CLASS_KEY", "SyncTaskWorker");
            ((t930) oh9Var.b).e = an1Var.b();
            oh9Var.i(new UUID(2L, j));
            String strA2 = s1yVar.a();
            Set set2 = (Set) oh9Var.d;
            set2.add(strA2);
            set2.add("SyncTaskWorker");
            y830Var.c(strA, v1bVar, oh9Var.b());
            set = null;
            tfj.i(ofyVar.a(), "SyncTaskWorkerRunner", "Enqueued " + xnkVar2.r + " as " + new UUID(2L, j), null, 12);
            k3v k3vVar = new k3v(this, y830Var, s1yVar, 0 == true ? 1 : 0, (byte) 23);
            x1yVar2.h = xnkVar2;
            x1yVar2.k = 1;
            j2 = j3;
            objA0 = isi.a0(j2, k3vVar, x1yVar2);
            if (objA0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xnk xnkVar3 = x1yVar2.h;
            hzg.W(objA0);
            xnkVar2 = xnkVar3;
            j2 = j3;
            set = null;
        }
        v1y v1yVar = (v1y) objA0;
        if (v1yVar != null) {
            tfj.i(ofyVar.a(), "SyncTaskWorkerRunner", xnkVar2.r + " finished as " + v1yVar, set, 12);
            return v1yVar;
        }
        tfj.h(ofyVar.a(), "SyncTaskWorkerRunner", xnkVar2.r + " had not settled within " + wu9.r(j2) + " - closing the batch without it, work left running", null, null, null, 28);
        return v1y.TIMED_OUT;
    }
}
