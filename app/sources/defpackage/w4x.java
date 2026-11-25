package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w4x {
    public final ufy a;
    public final v2y b;
    public volatile Long c;
    public volatile Long d;
    public volatile String e;
    public volatile Long f;
    public volatile boolean g;
    public volatile wrr h;
    public final AtomicReference i;
    public final AtomicBoolean j;

    public w4x(ufy ufyVar, ilg ilgVar) {
        ufyVar.getClass();
        this.a = ufyVar;
        this.b = myh.b(new h0x(ilgVar, (byte) 1));
        this.e = "unknown";
        this.i = new AtomicReference(null);
        this.j = new AtomicBoolean(false);
    }

    public final Map a() {
        Map map;
        Map map2 = (Map) this.i.get();
        if (map2 != null) {
            return map2;
        }
        wrr wrrVar = this.h;
        if (wrrVar != null) {
            map = (Map) wrrVar.invoke();
        } else {
            map = aaa.b;
            map.getClass();
        }
        AtomicReference atomicReference = this.i;
        while (!atomicReference.compareAndSet(null, map) && atomicReference.get() == null) {
        }
        Map map3 = (Map) this.i.get();
        return map3 == null ? map : map3;
    }

    public final void b(long j, long j2, lbr lbrVar, String str, wrr wrrVar) {
        lbrVar.getClass();
        str.getClass();
        this.c = Long.valueOf(j);
        this.d = Long.valueOf(j2);
        this.e = str;
        this.g = lbrVar == lbr.FOREGROUND;
        this.f = Long.valueOf(j2 - j);
        this.h = wrrVar;
        this.i.set(null);
    }
}
