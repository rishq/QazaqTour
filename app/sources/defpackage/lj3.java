package defpackage;

import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.gson.GeometryGeoJson;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lj3 {
    public static final JSONArray a;

    static {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONArray().put(0).put(90)).put(new JSONArray().put(180).put(90)).put(new JSONArray().put(180).put(-90)).put(new JSONArray().put(0).put(-90)).put(new JSONArray().put(-180).put(-90)).put(new JSONArray().put(-180).put(0)).put(new JSONArray().put(-180).put(90)).put(new JSONArray().put(0).put(90));
        jSONArrayPut.getClass();
        a = jSONArrayPut;
    }

    public static String a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        Geometry geometryFromJson = GeometryGeoJson.fromJson(str);
        boolean z = geometryFromJson instanceof MultiPolygon;
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = a;
        if (z) {
            JSONArray jSONArrayPut = new JSONArray().put(jSONArray2);
            List<List<List<Point>>> listCoordinates = ((MultiPolygon) geometryFromJson).coordinates();
            listCoordinates.getClass();
            int i = 0;
            for (Object obj : listCoordinates) {
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                Object obj2 = jSONObject.getJSONArray("coordinates").get(i);
                JSONArray jSONArray3 = obj2 instanceof JSONArray ? (JSONArray) obj2 : null;
                Object obj3 = jSONArray3 != null ? jSONArray3.get(0) : null;
                if (obj3 != null) {
                    jSONArrayPut.put(obj3);
                }
                i = i2;
            }
            jSONArray = jSONArray.put(jSONArrayPut);
            jSONArray.getClass();
        } else {
            Object obj4 = jSONObject.getJSONArray("coordinates").get(0);
            jSONArray.put(jSONArray2);
            jSONArray.put(obj4);
        }
        jSONObject.put("coordinates", jSONArray);
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }
}
