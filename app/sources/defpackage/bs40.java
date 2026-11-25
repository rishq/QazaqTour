package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bs40 implements Runnable {
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ ds40 l;

    public bs40(ds40 ds40Var, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, int i, int i2) {
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
        this.i = z;
        this.j = i;
        this.k = i2;
        this.l = ds40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.b);
        map.put("cachedSrc", this.c);
        map.put("bufferedDuration", Long.toString(this.d));
        map.put("totalDuration", Long.toString(this.e));
        if (((Boolean) qb40.d.c.a(xa40.P1)).booleanValue()) {
            map.put("qoeLoadedBytes", Long.toString(this.f));
            map.put("qoeCachedBytes", Long.toString(this.g));
            map.put("totalBytes", Long.toString(this.h));
            g470.A.getClass();
            map.put("reportTime", Long.toString(System.currentTimeMillis()));
        }
        map.put("cacheReady", true != this.i ? "0" : "1");
        map.put("playerCount", Integer.toString(this.j));
        map.put("playerPreparedCount", Integer.toString(this.k));
        ds40.i(this.l, map);
    }
}
