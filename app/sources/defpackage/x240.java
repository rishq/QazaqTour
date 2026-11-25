package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x240 extends gfj {
    public String d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;

    public x240(String str) {
        super((byte) 29);
        this.d = "E";
        this.e = -1L;
        this.f = "E";
        this.g = "E";
        this.h = "E";
        HashMap mapN0 = gfj.n0(str);
        if (mapN0 != null) {
            this.d = mapN0.get(0) == null ? "E" : (String) mapN0.get(0);
            this.e = mapN0.get(1) != null ? ((Long) mapN0.get(1)).longValue() : -1L;
            this.f = mapN0.get(2) == null ? "E" : (String) mapN0.get(2);
            this.g = mapN0.get(3) == null ? "E" : (String) mapN0.get(3);
            this.h = mapN0.get(4) != null ? (String) mapN0.get(4) : "E";
        }
    }

    @Override // defpackage.gfj
    public final HashMap o0() {
        HashMap map = new HashMap();
        map.put(0, this.d);
        map.put(4, this.h);
        map.put(3, this.g);
        map.put(2, this.f);
        map.put(1, Long.valueOf(this.e));
        return map;
    }
}
