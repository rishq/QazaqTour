package defpackage;

import com.mapbox.geojson.GeoJson;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vje {
    public final String a;
    public final HashMap b;
    public final HashMap c;
    public GeoJson d;
    public String e;
    public String f;

    public vje(String str) {
        str.getClass();
        this.a = str;
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = "";
    }

    public final wje a() {
        this.b.put("data", new skr("data", uny.e("")));
        return new wje(this);
    }
}
