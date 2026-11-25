package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dxa implements yhx, jpr {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public dxa(Executor executor) {
        this.c = executor;
    }

    public final synchronized void a(Executor executor, jxa jxaVar) {
        try {
            executor.getClass();
            if (!this.a.containsKey(e78.class)) {
                this.a.put(e78.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(e78.class)).put(jxaVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(rbc rbcVar) {
        rbcVar.getClass();
        if (this.a.containsKey(e78.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.get(e78.class);
            concurrentHashMap.remove(rbcVar);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(e78.class);
            }
        }
    }
}
