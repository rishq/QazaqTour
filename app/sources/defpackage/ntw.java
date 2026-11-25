package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.extension.compose.style.sources.SourceState$Holder;
import io.ktor.http.LinkHeader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ntw {
    public final String a;
    public final String b;
    public MapboxMap c;
    public final LinkedHashSet d;
    public mj6 e;
    public final boolean f;
    public sm3 g;
    public lje h;
    public final m4w i;
    public boolean j;
    public final mth k;
    public final mtw l;

    public ntw(String str, String str2, Map map, lje ljeVar) {
        str.getClass();
        ljeVar.getClass();
        this.a = str;
        this.b = str2;
        this.d = new LinkedHashSet();
        this.f = str2.equals("geojson");
        this.g = ut3.I(-1, null, null, 6);
        this.h = ljeVar;
        this.i = cn1.c(Integer.MAX_VALUE, 0, null, 6);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
            Value value = (Value) pair.c;
            if (zBooleanValue) {
                str3.getClass();
                value.getClass();
                i(str3, value, true);
            } else {
                str3.getClass();
                value.getClass();
                i(str3, value, false);
            }
        }
        int i = 0;
        int i2 = 2;
        Class<ntw> cls = ntw.class;
        this.k = new mth(i2, this, cls, "setBuilderProperty", "setBuilderProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", i, (byte) 29);
        this.l = new mtw(i2, this, cls, "setProperty", "setProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", i, (byte) 0);
    }

    public abstract void a(rk5 rk5Var, int i);

    public final boolean b(MapboxMap mapboxMap, Map map) {
        StringBuilder sb = new StringBuilder("Adding source: ");
        String str = this.b;
        sb.append(str);
        sb.append(" - ");
        String str2 = this.a;
        sb.append(str2);
        MapboxLogger.logD("SourceState", sb.toString());
        byte b = 0;
        if (mapboxMap.styleSourceExists(str2)) {
            MapboxLogger.logW("SourceState", "Source already exists: " + str2);
            wg3.o("Source ", str2, " already exists in map ", mapboxMap);
            return false;
        }
        HashMap map2 = new HashMap();
        map2.put(LinkHeader.Parameters.Type, new Value(str));
        if (this.f && !map.containsKey("data")) {
            Value valueNullValue = Value.nullValue();
            valueNullValue.getClass();
            map2.put("data", valueNullValue);
        }
        map2.putAll(map);
        List<gkr> listB = this.i.b();
        int iA = rjk.a(jz4.q(10, listB));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (gkr gkrVar : listB) {
            linkedHashMap.put(gkrVar.a, gkrVar.c.getValue());
        }
        map2.putAll(linkedHashMap);
        MapboxLogger.logD("SourceState", "Setting all properties in one go: " + map2);
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map2);
        valueValueOf.getClass();
        Object objFold = mapboxMap.addStyleSource(str2, valueValueOf).fold(new p7t((byte) 19), new itw(this, b));
        objFold.getClass();
        return ((Boolean) objFold).booleanValue();
    }

    public final void c(MapboxMap mapboxMap, String str) {
        str.getClass();
        mapboxMap.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(" - ");
        String str2 = this.a;
        sb.append(str2);
        sb.append(" attachToLayer: layerId=");
        sb.append(str);
        MapboxLogger.logD("SourceState", sb.toString());
        MapboxMap mapboxMap2 = this.c;
        if (mapboxMap2 != null && mapboxMap2 != mapboxMap) {
            MapboxLogger.logW("SourceState", "The source state should not be used across multiple map instances!");
        }
        this.c = mapboxMap;
        LinkedHashSet linkedHashSet = this.d;
        if (linkedHashSet.add(str)) {
            int size = linkedHashSet.size();
            boolean zB = true;
            if (size == 1) {
                MapboxLogger.logD("SourceState", "attachTo() called for " + str2);
                if (mapboxMap.styleSourceExists(str2)) {
                    MapboxLogger.logW("SourceState", "Source [" + str2 + "] already exists. This might lead to conflicting states.");
                    this.j = true;
                } else {
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    zB = b(mapboxMap, aaaVar);
                }
                if (zB) {
                    pi9 pi9Var = pi9.a;
                    mj6 mj6VarJ = al6.J(boj.a.e.plus(ln1.f()).plus(new oo6(rr4.l("SourceStateMapboxMapScope_", str2))));
                    this.e = mj6VarJ;
                    Continuation continuation = null;
                    if (this.f) {
                        ln1.f0(mj6VarJ, yn8.b, null, new fu((Object) this, (Object) mapboxMap, continuation, (byte) 18), 2);
                    }
                    ln1.f0(mj6VarJ, null, null, new k3v((Object) this, (Object) mapboxMap, continuation, (byte) 16), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final vo6 d(e6x e6xVar, String str, MapboxMap mapboxMap, yk6 yk6Var) {
        jtw jtwVar;
        if (yk6Var instanceof jtw) {
            jtwVar = (jtw) yk6Var;
            int i = jtwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jtwVar.j = i - Level.ALL_INT;
            } else {
                jtwVar = new jtw(this, yk6Var);
            }
        } else {
            jtwVar = new jtw(this, yk6Var);
        }
        Object obj = jtwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jtwVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            add ktwVar = new ktw(str, this, mapboxMap);
            jtwVar.j = 1;
            if (e6xVar.collect(ktwVar, jtwVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final vo6 e(e6x e6xVar, String str, MapboxMap mapboxMap, yk6 yk6Var) {
        ltw ltwVar;
        if (yk6Var instanceof ltw) {
            ltwVar = (ltw) yk6Var;
            int i = ltwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ltwVar.j = i - Level.ALL_INT;
            } else {
                ltwVar = new ltw(this, yk6Var);
            }
        } else {
            ltwVar = new ltw(this, yk6Var);
        }
        Object obj = ltwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ltwVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            add ktwVar = new ktw(str, mapboxMap, this);
            ltwVar.j = 1;
            if (e6xVar.collect(ktwVar, ltwVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    public final void f(MapboxMap mapboxMap, String str) {
        str.getClass();
        mapboxMap.getClass();
        MapboxLogger.logD("SourceState", this.b + ' ' + this.a + " detachFromLayer: layerId=" + str);
        LinkedHashSet linkedHashSet = this.d;
        linkedHashSet.remove(str);
        if (!linkedHashSet.isEmpty() || this.j) {
            return;
        }
        g(mapboxMap);
        mj6 mj6Var = this.e;
        if (mj6Var != null) {
            al6.Z(mj6Var, null);
        }
        if (this.f) {
            this.g = ut3.I(-1, null, null, 6);
        }
        this.c = null;
    }

    public final void g(MapboxMap mapboxMap) {
        StringBuilder sb = new StringBuilder("Removing ");
        sb.append(this.b);
        sb.append(" source: ");
        String str = this.a;
        sb.append(str);
        MapboxLogger.logD("SourceState", sb.toString());
        mapboxMap.removeStyleSourceUnchecked(str).onError(new itw(this, (byte) 1));
    }

    public final SourceState$Holder h() {
        List<gkr> listB = this.i.b();
        int iA = rjk.a(jz4.q(10, listB));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (gkr gkrVar : listB) {
            linkedHashMap.put(gkrVar.a, new Pair(Boolean.valueOf(gkrVar.b), gkrVar.c.getValue()));
        }
        return new SourceState$Holder(this.a, linkedHashMap, this.h);
    }

    public final void i(String str, Value value, boolean z) {
        Object next;
        MapboxLogger.logD("SourceState", "setProperty() called with: name = " + str + ", value = " + value + ", isBuilderProperty = " + z);
        m4w m4wVar = this.i;
        Iterator it = m4wVar.b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((gkr) next).a, str));
        gkr gkrVar = (gkr) next;
        if (gkrVar != null) {
            gkrVar.c.l(value);
            return;
        }
        MapboxLogger.logD("SourceState", "setProperty: emitting new property to listen to: " + str);
        m4wVar.a(new gkr(str, z, al6.O(value)));
    }

    public /* synthetic */ ntw(String str, String str2, Map map) {
        this(str, str2, map, lje.b);
    }
}
