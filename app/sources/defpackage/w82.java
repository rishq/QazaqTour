package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w82 {
    public final to6 a;
    public final ArrayList b;
    public boolean c;
    public final m4w d;

    public w82(Map map) {
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(boj.a.e.plus(ln1.f()).plus(new oo6("AtmosphereStateScope")));
        map.getClass();
        this.a = mj6VarJ;
        this.b = new ArrayList();
        this.d = cn1.c(Integer.MAX_VALUE, 0, null, 6);
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (Value) entry.getValue());
        }
    }

    public final void a(String str, Value value) {
        Object next;
        str.getClass();
        value.getClass();
        MapboxLogger.logD("AtmosphereStateApplier", "setProperty() called with: name = " + str + ", value = " + value);
        m4w m4wVar = this.d;
        Iterator it = m4wVar.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((Pair) next).b, str));
        Pair pair = (Pair) next;
        if (pair == null) {
            MapboxLogger.logD("AtmosphereStateApplier", "setProperty: emitting new property to listen to: ".concat(str));
            m4wVar.a(new Pair(str, al6.O(value)));
        } else {
            e6x e6xVar = (e6x) ((vhl) pair.c);
            e6xVar.getClass();
            e6xVar.m(null, value);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!w82.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        w82 w82Var = (w82) obj;
        List<Pair> listB = this.d.b();
        int iA = rjk.a(jz4.q(10, listB));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Pair pair : listB) {
            linkedHashMap.put(pair.b, ((e6x) ((vhl) pair.c)).getValue());
        }
        List<Pair> listB2 = w82Var.d.b();
        int iA2 = rjk.a(jz4.q(10, listB2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (Pair pair2 : listB2) {
            linkedHashMap2.put(pair2.b, ((e6x) ((vhl) pair2.c)).getValue());
        }
        return linkedHashMap.equals(linkedHashMap2) && this.c == w82Var.c;
    }

    public final int hashCode() {
        List<Pair> listB = this.d.b();
        int iA = rjk.a(jz4.q(10, listB));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Pair pair : listB) {
            linkedHashMap.put(pair.b, ((e6x) ((vhl) pair.c)).getValue());
        }
        return Objects.hash(Boolean.valueOf(this.c), linkedHashMap);
    }
}
