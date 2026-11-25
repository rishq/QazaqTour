package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uza {
    public static final fv5 c = new fv5();
    public static final LinkedHashMap d = new LinkedHashMap();
    public final ReentrantLock a;
    public final tab b;

    public uza(String str, boolean z) {
        ReentrantLock reentrantLock;
        tab tabVar;
        synchronized (c) {
            try {
                LinkedHashMap linkedHashMap = d;
                Object reentrantLock2 = linkedHashMap.get(str);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(str, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = reentrantLock;
        if (z) {
            tabVar = new tab();
            tabVar.b = str.concat(".lck");
        } else {
            tabVar = null;
        }
        this.b = tabVar;
    }
}
