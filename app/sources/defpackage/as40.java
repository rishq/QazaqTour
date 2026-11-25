package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class as40 implements Runnable {
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ js40 f;

    public as40(js40 js40Var, String str, String str2, int i, int i2) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = i2;
        this.f = js40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.b);
        map.put("cachedSrc", this.c);
        map.put("bytesLoaded", Integer.toString(this.d));
        map.put("totalBytes", Integer.toString(this.e));
        map.put("cacheReady", "0");
        ds40.i(this.f, map);
    }
}
