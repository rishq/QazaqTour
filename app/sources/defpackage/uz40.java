package defpackage;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uz40 implements y250, q150 {
    public final vl8 b;
    public final wz40 c;
    public final dq50 d;
    public final String e;

    public uz40(vl8 vl8Var, wz40 wz40Var, dq50 dq50Var, String str) {
        this.b = vl8Var;
        this.c = wz40Var;
        this.d = dq50Var;
        this.e = str;
    }

    @Override // defpackage.q150
    public final void D0() {
        this.b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.d.f;
        wz40 wz40Var = this.c;
        ConcurrentHashMap concurrentHashMap = wz40Var.c;
        String str2 = this.e;
        Long l = (Long) concurrentHashMap.get(str2);
        if (l == null) {
            return;
        }
        concurrentHashMap.remove(str2);
        wz40Var.d.put(str, Long.valueOf(jElapsedRealtime - l.longValue()));
    }

    @Override // defpackage.y250
    public final void i() {
        this.b.getClass();
        this.c.c.put(this.e, Long.valueOf(SystemClock.elapsedRealtime()));
    }
}
