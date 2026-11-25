package defpackage;

import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.LineString;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.Style;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cc5 implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cc5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int i = ec5.a;
                for (uex uexVar : ((tfg) obj).b) {
                    style.removeStyleImage(uexVar.a);
                    yex.a(style, uexVar);
                }
                return;
            case 1:
                ijd ijdVar = (ijd) obj;
                int i2 = FlyoverAnimationView.l;
                style.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                int i3 = FlyoverAnimationView.l;
                map.put(RtspHeaders.Values.URL, new skr(RtspHeaders.Values.URL, uny.e("mapbox://mapbox.mapbox-terrain-dem-v1")));
                map.put("tileSize", new skr("tileSize", uny.e(512L)));
                map.put("maxzoom", new skr("maxzoom", uny.e(22L)));
                Unit unit = Unit.a;
                kxr kxrVar = new kxr("mapbox-dem");
                kxrVar.d().putAll(map);
                kxrVar.f().putAll(map2);
                kxrVar.b(style);
                HashMap map3 = new HashMap();
                map3.put("exaggeration", new skr("exaggeration", Double.valueOf(1.0d)));
                Unit unit2 = Unit.a;
                HashMap map4 = new HashMap();
                map4.put("source", new Value("mapbox-dem"));
                for (Map.Entry entry : map3.entrySet()) {
                    map4.put(entry.getKey(), ((skr) entry.getValue()).c);
                }
                String error = style.setStyleTerrain(new Value((HashMap<String, Value>) map4)).getError();
                if (error != null) {
                    throw new MapboxStyleException("Set terrain failed: ".concat(error));
                }
                py2 py2Var = new py2("sky_layer_id", (byte) 8);
                int i4 = FlyoverAnimationView.l;
                py2Var.g(new skr("sky-type", giw.a));
                Double dValueOf = Double.valueOf(0.0d);
                List listJ = iz4.j(dValueOf, dValueOf);
                listJ.getClass();
                py2Var.g(new skr("sky-atmosphere-sun", listJ));
                py2Var.g(new skr("sky-atmosphere-sun-intensity", Double.valueOf(15.0d)));
                Unit unit3 = Unit.a;
                py2Var.c(style, null);
                ijdVar.invoke();
                return;
            case 2:
                int i5 = FlyoverAnimationView.l;
                style.getClass();
                int i6 = 0;
                for (Object obj2 : ((hjd) obj).b) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        iz4.p();
                        throw null;
                    }
                    LineString lineString = (LineString) obj2;
                    int i8 = FlyoverAnimationView.l;
                    vje vjeVar = new vje(fbu.f(i6, "full_route_geo_json_source_id_"));
                    lineString.getClass();
                    vjeVar.d = lineString;
                    vjeVar.f = "";
                    vjeVar.e = null;
                    Unit unit4 = Unit.a;
                    vjeVar.a().b(style);
                    i6 = i7;
                }
                vje vjeVar2 = new vje("animation_route_geo_json_source_id");
                vjeVar2.d = null;
                vjeVar2.e = "";
                vjeVar2.f = "";
                Unit unit5 = Unit.a;
                vjeVar2.a().b(style);
                return;
            case 3:
                ((Function0) obj).invoke();
                return;
            default:
                q9d q9dVar = (q9d) obj;
                if (style.styleLayerExists("at_polyline_anchor")) {
                    for (String str : q9dVar.a) {
                        if (style.styleLayerExists(str)) {
                            style.moveStyleLayer(str, new LayerPosition(null, "at_polyline_anchor", null));
                        }
                    }
                    return;
                }
                return;
        }
    }
}
