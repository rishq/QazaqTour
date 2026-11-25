package defpackage;

import android.graphics.Bitmap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lrq {
    public final String a;
    public final JsonObject b;
    public Geometry c;
    public boolean d;
    public boolean e;
    public final og1 f;
    public Bitmap g;

    public lrq(String str, og1 og1Var, JsonObject jsonObject, Point point) {
        str.getClass();
        point.getClass();
        str.getClass();
        point.getClass();
        this.a = str;
        this.b = jsonObject;
        this.c = point;
        this.f = og1Var;
        jsonObject.addProperty("PointAnnotation", str);
    }

    public final String a() {
        JsonElement jsonElement = this.b.get("icon-image");
        if (jsonElement != null) {
            return jsonElement.getAsString().toString();
        }
        return null;
    }

    public final void b(Bitmap bitmap) {
        JsonObject jsonObject = this.b;
        if (bitmap == null) {
            this.g = null;
            jsonObject.remove("icon-image");
            return;
        }
        if (Intrinsics.f(this.g, bitmap)) {
            return;
        }
        this.g = bitmap;
        if (a() != null) {
            String strA = a();
            strA.getClass();
            if (!c.t(strA, "icon_default_name_", false)) {
                return;
            }
        }
        jsonObject.addProperty("icon-image", "icon_default_name_" + bitmap.hashCode());
    }
}
