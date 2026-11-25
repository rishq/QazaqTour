package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapboxStyleManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wje extends rsw {
    public static final HandlerThread j;
    public GeoJson e;
    public String f;
    public String g;
    public final v2y h;
    public final v2y i;

    static {
        HandlerThread handlerThread = new HandlerThread("GEOJSON_PARSER", 0);
        handlerThread.start();
        j = handlerThread;
    }

    public wje(vje vjeVar) {
        super(vjeVar.a);
        d().putAll(vjeVar.b);
        f().putAll(vjeVar.c);
        this.e = vjeVar.d;
        this.f = vjeVar.e;
        this.g = vjeVar.f;
        this.h = myh.b(p41.K);
        this.i = myh.b(qp.A);
    }

    @Override // defpackage.rsw
    public final void b(MapboxStyleManager mapboxStyleManager) {
        wje wjeVar;
        mapboxStyleManager.getClass();
        super.b(mapboxStyleManager);
        GeoJson geoJson = this.e;
        if (geoJson != null) {
            g(geoJson, this.g);
        }
        String str = this.f;
        if (str != null) {
            String str2 = this.g;
            GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(str);
            geoJSONSourceDataValueOf.getClass();
            MapboxStyleManager mapboxStyleManager2 = this.d;
            if (mapboxStyleManager2 != null) {
                v2y v2yVar = this.h;
                ((Handler) v2yVar.getValue()).removeCallbacksAndMessages(null);
                wjeVar = this;
                ((Handler) v2yVar.getValue()).post(new fr8(mapboxStyleManager2, wjeVar, str2, geoJSONSourceDataValueOf, (byte) 2));
            } else {
                wjeVar = this;
            }
            wjeVar.f = str;
            wjeVar.g = str2;
            wjeVar.e = null;
        }
    }

    public final void g(GeoJson geoJson, String str) {
        GeoJSONSourceData geoJSONSourceDataValueOf;
        wje wjeVar;
        String str2;
        geoJson.getClass();
        if (geoJson instanceof Feature) {
            geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf((Feature) geoJson);
            geoJSONSourceDataValueOf.getClass();
        } else if (geoJson instanceof Geometry) {
            geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf((Geometry) geoJson);
            geoJSONSourceDataValueOf.getClass();
        } else {
            if (!(geoJson instanceof FeatureCollection)) {
                k530.m("Incorrect GeoJson data format");
                return;
            }
            List<Feature> listFeatures = ((FeatureCollection) geoJson).features();
            listFeatures.getClass();
            geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(listFeatures);
            geoJSONSourceDataValueOf.getClass();
        }
        GeoJSONSourceData geoJSONSourceData = geoJSONSourceDataValueOf;
        MapboxStyleManager mapboxStyleManager = this.d;
        if (mapboxStyleManager != null) {
            v2y v2yVar = this.h;
            ((Handler) v2yVar.getValue()).removeCallbacksAndMessages(null);
            wjeVar = this;
            str2 = str;
            ((Handler) v2yVar.getValue()).post(new fr8(mapboxStyleManager, wjeVar, str2, geoJSONSourceData, (byte) 2));
        } else {
            wjeVar = this;
            str2 = str;
        }
        wjeVar.e = geoJson;
        wjeVar.g = str2;
        wjeVar.f = null;
    }
}
