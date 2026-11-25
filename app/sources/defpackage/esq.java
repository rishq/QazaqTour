package defpackage;

import android.graphics.Bitmap;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxAnnotationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class esq {
    public boolean a;
    public JsonObject b;
    public Point c;
    public Bitmap d;
    public r7g e;
    public tfg f;
    public Double g;
    public Double h;
    public why i;
    public String j;
    public Double k;
    public String l;
    public String m;
    public Double n;

    public final lrq a(String str, og1 og1Var) {
        str.getClass();
        if (this.c == null) {
            throw new MapboxAnnotationException("geometry field is required");
        }
        JsonObject jsonObject = new JsonObject();
        r7g r7gVar = this.e;
        if (r7gVar != null) {
            jsonObject.addProperty("icon-anchor", r7gVar.a);
        }
        tfg tfgVar = this.f;
        if (tfgVar != null) {
            JsonArray jsonArray = new JsonArray();
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                jsonArray.add(Double.valueOf(Double.parseDouble(it.next().toString())));
            }
            jsonObject.add("icon-offset", jsonArray);
        }
        Double d = this.g;
        if (d != null) {
            jsonObject.addProperty("icon-size", Double.valueOf(d.doubleValue()));
        }
        Double d2 = this.h;
        if (d2 != null) {
            jsonObject.addProperty("symbol-sort-key", Double.valueOf(d2.doubleValue()));
        }
        why whyVar = this.i;
        if (whyVar != null) {
            jsonObject.addProperty("text-anchor", whyVar.a);
        }
        String str2 = this.j;
        if (str2 != null) {
            jsonObject.addProperty("text-field", str2);
        }
        Double d3 = this.k;
        if (d3 != null) {
            jsonObject.addProperty("text-size", Double.valueOf(d3.doubleValue()));
        }
        String str3 = this.l;
        if (str3 != null) {
            jsonObject.addProperty("text-color", str3);
        }
        String str4 = this.m;
        if (str4 != null) {
            jsonObject.addProperty("text-halo-color", str4);
        }
        Double d4 = this.n;
        if (d4 != null) {
            jsonObject.addProperty("text-halo-width", Double.valueOf(d4.doubleValue()));
        }
        Point point = this.c;
        point.getClass();
        lrq lrqVar = new lrq(str, og1Var, jsonObject, point);
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            lrqVar.b(bitmap);
        }
        lrqVar.d = this.a;
        jsonObject.add("custom_data", this.b);
        return lrqVar;
    }
}
