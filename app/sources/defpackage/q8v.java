package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q8v {
    public volatile boolean a = true;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public final Map a() {
        this.a = false;
        Map mapM = sjk.m(this.b);
        this.b.clear();
        return mapM;
    }

    public final void b(long j, String str) {
        str.getClass();
        if (this.a) {
            this.b.putIfAbsent(str, Long.valueOf(j));
        }
    }
}
