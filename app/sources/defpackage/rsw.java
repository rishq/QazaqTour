package defpackage;

import android.util.Log;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rsw {
    public final String a;
    public final v2y b;
    public final v2y c;
    public MapboxStyleManager d;

    public rsw(String str) {
        str.getClass();
        this.a = str;
        this.b = myh.b(new v91(this, (byte) 16));
        this.c = myh.b(vuh.m);
    }

    public Expected a(MapboxStyleManager mapboxStyleManager) {
        mapboxStyleManager.getClass();
        return mapboxStyleManager.addStyleSource(this.a, c());
    }

    public void b(MapboxStyleManager mapboxStyleManager) {
        mapboxStyleManager.getClass();
        this.d = mapboxStyleManager;
        String str = (String) a(mapboxStyleManager).getError();
        if (str != null) {
            Log.e("Mbgl-Source", c().toString());
            throw new MapboxStyleException("Add source failed: ".concat(str));
        }
        Iterator it = f().entrySet().iterator();
        while (it.hasNext()) {
            skr skrVar = (skr) ((Map.Entry) it.next()).getValue();
            MapboxStyleManager mapboxStyleManager2 = this.d;
            if (mapboxStyleManager2 != null) {
                String str2 = skrVar.a;
                Value value = skrVar.c;
                String error = mapboxStyleManager2.setStyleSourceProperty(this.a, str2, value).getError();
                if (error != null) {
                    StringBuilder sb = new StringBuilder("Set source property \"");
                    rr4.B(sb, skrVar.a, "\" failed:\nError: ", error, "\nValue set: ");
                    sb.append(value);
                    throw new MapboxStyleException(sb.toString());
                }
            }
        }
    }

    public final Value c() {
        HashMap map = new HashMap();
        Collection<skr> collectionValues = d().values();
        collectionValues.getClass();
        for (skr skrVar : collectionValues) {
            map.put(skrVar.a, skrVar.c);
        }
        return new Value((HashMap<String, Value>) map);
    }

    public final HashMap d() {
        return (HashMap) this.b.getValue();
    }

    public String e() {
        return "geojson";
    }

    public final HashMap f() {
        return (HashMap) this.c.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[sourceId = ");
        sb.append(this.a);
        sb.append(", ");
        Collection collectionValues = d().values();
        collectionValues.getClass();
        return u.p(sb, CollectionsKt.b0(collectionValues, null, null, null, bro.n, 31), "}]");
    }
}
