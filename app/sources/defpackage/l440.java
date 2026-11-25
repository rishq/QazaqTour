package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l440 extends gfj {
    public final Long d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Long k;
    public final Long l;
    public final Long m;
    public final Long n;

    public l440(String str) {
        super((byte) 29);
        HashMap mapN0 = gfj.n0(str);
        if (mapN0 != null) {
            this.d = (Long) mapN0.get(0);
            this.e = (Long) mapN0.get(1);
            this.f = (Long) mapN0.get(2);
            this.g = (Long) mapN0.get(3);
            this.h = (Long) mapN0.get(4);
            this.i = (Long) mapN0.get(5);
            this.j = (Long) mapN0.get(6);
            this.k = (Long) mapN0.get(7);
            this.l = (Long) mapN0.get(8);
            this.m = (Long) mapN0.get(9);
            this.n = (Long) mapN0.get(10);
        }
    }

    @Override // defpackage.gfj
    public final HashMap o0() {
        HashMap map = new HashMap();
        map.put(0, this.d);
        map.put(1, this.e);
        map.put(2, this.f);
        map.put(3, this.g);
        map.put(4, this.h);
        map.put(5, this.i);
        map.put(6, this.j);
        map.put(7, this.k);
        map.put(8, this.l);
        map.put(9, this.m);
        map.put(10, this.n);
        return map;
    }
}
