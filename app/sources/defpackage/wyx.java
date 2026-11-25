package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface wyx {
    public static final /* synthetic */ w2l a = w2l.r;

    static void a(laz lazVar, ezx ezxVar) {
        List list;
        int i;
        azx azxVar = ezxVar != null ? ezxVar.a : null;
        yyx yyxVar = azxVar instanceof yyx ? (yyx) azxVar : null;
        if (yyxVar == null || (list = yyxVar.a) == null) {
            return;
        }
        List list2 = list;
        ArrayList<dzx> arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((dzx) obj).b == czx.FAILED) {
                arrayList.add(obj);
            }
        }
        boolean z = list2 instanceof Collection;
        int i2 = 0;
        if (z && list2.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((dzx) it.next()).b == czx.SUCCESS && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        lazVar.g(Integer.valueOf(i), "sync_tasks_succeeded");
        lazVar.g(Integer.valueOf(arrayList.size()), "sync_tasks_failed");
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                czx czxVar = ((dzx) it2.next()).b;
                if (czxVar != czx.SUCCESS && czxVar != czx.FAILED && (i2 = i2 + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        lazVar.g(Integer.valueOf(i2), "sync_tasks_incomplete");
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((dzx) it3.next()).a.getTaskName());
        }
        a.getClass();
        lazVar.g(sdx.J(100, CollectionsKt.b0(arrayList2, ",", null, null, null, 62)), "sync_failed_task_names");
        for (dzx dzxVar : arrayList) {
            lazVar.b("syncTaskFailed." + dzxVar.a.getTaskName());
            tfj.k(lazVar.d, w2l.s, u.j("Sync task failed: ", dzxVar.a.getTaskName(), " - ", dzxVar.d), null, null, null, 28);
        }
    }

    static void b(ofy ofyVar) {
        ofyVar.getClass();
        tfj.i(ofyVar.a(), "SyncOrchestrationService", "performSync complete", null, 12);
    }

    static c9j c() {
        return szr.w("SyncOrchestrationService");
    }

    static void d(ofy ofyVar, String str) {
        ofyVar.getClass();
        str.getClass();
        ofyVar.a().l("SyncOrchestrationService", "Sync did not run", d6e.w("sync_not_run_reason", str), luv.b(pfj.a));
    }

    static void e(ofy ofyVar, Exception exc) {
        ofyVar.getClass();
        tfj.k(ofyVar.a(), "SyncOrchestrationService", "Error scheduling sync task", exc, null, null, 24);
    }

    static void f(ofy ofyVar, Exception exc) {
        ofyVar.getClass();
        tfj.k(ofyVar.a(), "SyncOrchestrationService", "Sync failed", exc, null, null, 24);
    }

    static void g(ofy ofyVar, bzx bzxVar) {
        ofyVar.getClass();
        bzxVar.getClass();
        d(ofyVar, bzxVar.name());
    }

    static aaz h(boolean z) {
        daz dazVar = eaz.V0;
        vu9 vu9Var = wu9.c;
        wu9 wu9Var = new wu9(bb20.G0(10, cv9.SECONDS));
        vj2 vj2Var = new vj2(z, (byte) 15);
        dazVar.getClass();
        return new aaz("PerformSync", wu9Var, vj2Var);
    }

    static void i(ofy ofyVar) {
        ofyVar.getClass();
        tfj.i(ofyVar.a(), "SyncOrchestrationService", "schedule", null, 12);
        tfj.b(ofyVar.a(), "SyncOrchestrationService", "Canceling scheduled syncs", null, 12);
    }

    static void j(ofy ofyVar, p2y p2yVar) {
        ofyVar.getClass();
        p2yVar.getClass();
        tfj.i(ofyVar.a(), "SyncOrchestrationService", "performSync starting from " + p2yVar, null, 12);
    }

    static void k(ofy ofyVar) {
        ofyVar.getClass();
        tfj.i(ofyVar.a(), "SyncOrchestrationService", "requestSync", null, 12);
    }

    static s39 l() {
        return new s39((Object) "SyncOrchestrationService", (Object) null, (byte) 20);
    }

    static void m(ofy ofyVar) {
        ofyVar.getClass();
        d(ofyVar, "ALREADY_IN_PROGRESS");
    }

    static void n(laz lazVar, List list, long j) {
        list.getClass();
        lazVar.g(Integer.valueOf(list.size()), "sync_task_count");
        lazVar.g(Long.valueOf(j), "sync_user_remote_id");
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((v63) it.next()).x());
        }
        i1y.Companion.getClass();
        boolean zContainsAll = arrayList.containsAll(i1y.d);
        lazVar.g(Boolean.valueOf(zContainsAll), "sync_is_full_sync");
        w2l w2lVar = a;
        if (!zContainsAll) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((i1y) it2.next()).getTaskName());
            }
            w2lVar.getClass();
            lazVar.g(sdx.J(100, CollectionsKt.b0(arrayList2, ",", null, null, null, 62)), "sync_task_names");
        }
        kvw kvwVar = lazVar.d;
        w2lVar.getClass();
        String str = w2l.s;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(tos.a.b(((v63) it3.next()).getClass()).A());
        }
        tfj.i(kvwVar, str, "Running the following sync tasks: ".concat(CollectionsKt.b0(arrayList3, null, null, null, null, 63)), null, 12);
    }
}
