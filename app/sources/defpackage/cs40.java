package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cs40 implements Runnable {
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ ls40 k;

    public cs40(ls40 ls40Var, String str, String str2, int i, int i2, long j, long j2, boolean z, int i3, int i4) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = z;
        this.i = i3;
        this.j = i4;
        this.k = ls40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.b);
        map.put("cachedSrc", this.c);
        map.put("bytesLoaded", Integer.toString(this.d));
        map.put("totalBytes", Integer.toString(this.e));
        map.put("bufferedDuration", Long.toString(this.f));
        map.put("totalDuration", Long.toString(this.g));
        map.put("cacheReady", true != this.h ? "0" : "1");
        map.put("playerCount", Integer.toString(this.i));
        map.put("playerPreparedCount", Integer.toString(this.j));
        ds40.i(this.k, map);
    }
}
