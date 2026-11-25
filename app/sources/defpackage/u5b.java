package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u5b {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public LinkedHashMap p;
    public LinkedHashMap q;
    public LinkedHashMap r;

    public final v5b a() {
        return new v5b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    public final void b(Map map) {
        LinkedHashMap linkedHashMap;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                LinkedHashMap linkedHashMapN = sjk.n((Map) entry.getValue());
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(rjk.a(linkedHashMapN.size()));
                for (Map.Entry entry2 : linkedHashMapN.entrySet()) {
                    linkedHashMap3.put(entry2.getKey(), sjk.n((Map) entry2.getValue()));
                }
                linkedHashMap2.put(key, new LinkedHashMap(linkedHashMap3));
            }
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
        } else {
            linkedHashMap = null;
        }
        this.r = linkedHashMap;
    }
}
