package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qrh {
    public String a;
    public MapboxStyleManager b;
    public Value c;
    public final v2y d = myh.b(new v91(this, 10));

    public Expected a(MapboxStyleManager mapboxStyleManager, Value value, LayerPosition layerPosition) {
        mapboxStyleManager.getClass();
        return mapboxStyleManager.addStyleLayer(value, layerPosition);
    }

    public Expected b(MapboxStyleManager mapboxStyleManager, LayerPosition layerPosition) {
        return mapboxStyleManager.addPersistentStyleLayer(d(), layerPosition);
    }

    public final void c(MapboxStyleManager mapboxStyleManager, LayerPosition layerPosition) {
        mapboxStyleManager.getClass();
        this.b = mapboxStyleManager;
        Value valueD = this.c;
        if (valueD == null) {
            valueD = d();
        }
        String str = (String) a(mapboxStyleManager, valueD, layerPosition).getError();
        if (str != null) {
            throw new MapboxStyleException("Add layer failed: ".concat(str));
        }
        if (this.c != null) {
            Collection collectionValues = ((HashMap) this.d.getValue()).values();
            collectionValues.getClass();
            ArrayList<skr> arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                String str2 = ((skr) obj).a;
                if (!Intrinsics.f(str2, "id") && !Intrinsics.f(str2, LinkHeader.Parameters.Type) && !Intrinsics.f(str2, "source")) {
                    arrayList.add(obj);
                }
            }
            for (skr skrVar : arrayList) {
                mapboxStyleManager.setStyleLayerProperty(e(), skrVar.a, skrVar.c);
            }
        }
    }

    public final Value d() {
        HashMap map = new HashMap();
        Collection<skr> collectionValues = ((HashMap) this.d.getValue()).values();
        collectionValues.getClass();
        for (skr skrVar : collectionValues) {
            map.put(skrVar.a, skrVar.c);
        }
        return new Value((HashMap<String, Value>) map);
    }

    public abstract String e();

    public String f() {
        return "circle";
    }

    public final void g(skr skrVar) {
        HashMap map = (HashMap) this.d.getValue();
        String str = skrVar.a;
        map.put(str, skrVar);
        MapboxStyleManager mapboxStyleManager = this.b;
        if (mapboxStyleManager != null) {
            String strE = e();
            Value value = skrVar.c;
            String error = mapboxStyleManager.setStyleLayerProperty(strE, str, value).getError();
            if (error == null) {
                return;
            }
            throw new MapboxStyleException("Set layer property \"" + str + "\" failed:\n" + error + '\n' + value);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Collection collectionValues = ((HashMap) this.d.getValue()).values();
        collectionValues.getClass();
        return u.p(sb, CollectionsKt.b0(collectionValues, null, null, null, zoa.C, 31), "}]");
    }
}
