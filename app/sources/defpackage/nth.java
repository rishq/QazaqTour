package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nth extends jfx implements rth {
    public final MapboxMap e;
    public final String f;
    public String g;
    public ntw h;
    public final HashMap i;
    public final ArrayList j;
    public final ArrayList k;
    public t5k l;
    public boolean m;
    public final mth n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nth(MapboxMap mapboxMap, String str, String str2, ntw ntwVar, to6 to6Var) {
        String str3;
        super(mapboxMap, to6Var);
        mapboxMap.getClass();
        str2.getClass();
        this.e = mapboxMap;
        this.f = str;
        this.g = str2;
        this.h = ntwVar;
        HashMap mapD = sjk.d(new Pair("id", new Value(str2)), new Pair(LinkHeader.Parameters.Type, new Value(str)));
        ntw ntwVar2 = this.h;
        if (ntwVar2 != null && (str3 = ntwVar2.a) != null) {
            mapD.put("source", new Value(str3));
        }
        this.i = mapD;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.n = new mth(2, this, nth.class, "setProperty", "setProperty$extension_compose_release(Ljava/lang/String;Lcom/mapbox/bindgen/Value;)V", 0, (byte) 0);
    }

    @Override // defpackage.rth
    public final boolean a() {
        return this.m;
    }

    @Override // defpackage.rth
    public final LayerPosition b(t5k t5kVar) {
        return eg4.L(this, t5kVar);
    }

    @Override // defpackage.rth
    public final List c() {
        return a.c(this.g);
    }

    @Override // defpackage.jfx, defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("LayerNode", "onAttached: parent=" + t5kVar);
        super.d(t5kVar);
        if (t5kVar instanceof ofx) {
            this.i.put("slot", new Value(((ofx) t5kVar).b));
        }
        this.l = t5kVar;
        i();
    }

    @Override // defpackage.t5k
    public final void e() {
        j();
    }

    @Override // defpackage.t5k
    public final void f(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("LayerNode", "onMoved");
        h(new d81(this, t5kVar, (byte) 9));
    }

    @Override // defpackage.t5k
    public final void g(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("LayerNode", "onRemoved: parent=" + t5kVar);
        j();
        t5kVar.getClass();
    }

    public final void i() {
        StringBuilder sb = new StringBuilder("Adding layer: ");
        HashMap map = this.i;
        sb.append(map);
        sb.append(", within parent: ");
        t5k t5kVar = this.l;
        if (t5kVar == null) {
            Intrinsics.l("parentNode");
            throw null;
        }
        sb.append(t5kVar);
        MapboxLogger.logD("LayerNode", sb.toString());
        t5k t5kVar2 = this.l;
        if (t5kVar2 == null) {
            Intrinsics.l("parentNode");
            throw null;
        }
        if ((t5kVar2 instanceof ofx) || (t5kVar2 instanceof ifx)) {
            h(new mng(this, (byte) 2));
            return;
        }
        MapboxLogger.logD("LayerNode", "Adding persistent layer: " + map);
        t5k t5kVar3 = this.l;
        if (t5kVar3 == null) {
            Intrinsics.l("parentNode");
            throw null;
        }
        LayerPosition layerPositionL = eg4.L(this, t5kVar3);
        MapboxLogger.logD("LayerNode", "Adding layer: " + map + ", with layer position: " + layerPositionL);
        this.e.addPersistentStyleLayer(new Value((HashMap<String, Value>) map), layerPositionL).onError(new ktg((byte) 10)).onValue(new lth(this, (byte) 0));
        this.m = true;
    }

    public final void j() {
        MapboxMap mapboxMap;
        l();
        k();
        ArrayList arrayList = this.j;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mapboxMap = this.e;
            if (!zHasNext) {
                break;
            } else {
                mapboxMap.removeStyleImage((String) it.next());
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = this.k;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            mapboxMap.removeStyleModel((String) it2.next());
        }
        arrayList2.clear();
    }

    public final void k() {
        MapboxLogger.logD("LayerNode", "detaching Source: " + this);
        ntw ntwVar = this.h;
        if (ntwVar != null) {
            ntwVar.f(this.e, this.g);
        }
    }

    public final void l() {
        MapboxLogger.logD("LayerNode", "Removing layer: " + this);
        String error = this.e.removeStyleLayer(this.g).getError();
        if (error != null) {
            MapboxLogger.logW("LayerNode", "Failed to remove " + this.f + " layer " + this.g + ": " + error);
        }
    }

    public final void m(String str, Value value) {
        value.getClass();
        StringBuilder sb = new StringBuilder("[");
        rr4.B(sb, this.f, "] settingProperty: property=", str, ", value=");
        sb.append(value);
        sb.append(" ...");
        MapboxLogger.logD("LayerNode", sb.toString());
        if (this.m) {
            h(new cc1((Object) this, (Object) str, (Object) value, (byte) 6));
        } else {
            MapboxLogger.logD("LayerNode", "setProperty() called before the layer is attached to the map.");
            this.i.put(str, value);
        }
    }

    public final void n(String str) {
        str.getClass();
        k();
        l();
        this.g = str;
        this.i.put("id", new Value(str));
        i();
        ntw ntwVar = this.h;
        if (ntwVar != null) {
            ntwVar.c(this.e, this.g);
        }
    }

    public final void o(ntw ntwVar) {
        ntwVar.getClass();
        k();
        l();
        this.h = ntwVar;
        this.i.put("source", new Value(ntwVar.a));
        i();
        ntw ntwVar2 = this.h;
        if (ntwVar2 != null) {
            ntwVar2.c(this.e, this.g);
        }
    }

    public final String toString() {
        return "LayerNode(layerType=" + this.f + ", parameters=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
