package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapInitOptionsKt;
import com.mapbox.maps.MapOptions;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kj5 {
    public final MapOptions a;
    public final String b;

    public kj5(float f) {
        MapOptions mapOptionsBuild = MapInitOptionsKt.applyDefaultParams(new MapOptions.Builder(), f).build();
        mapOptionsBuild.getClass();
        this.a = mapOptionsBuild;
        this.b = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj5)) {
            return false;
        }
        kj5 kj5Var = (kj5) obj;
        return this.a.equals(kj5Var.a) && this.b.equals(kj5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + d6e.a(1, this.a.hashCode() * 961, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComposeMapInitOptions(mapOptions=");
        sb.append(this.a);
        sb.append(", textureView=false, antialiasingSampleCount=1, mapName=");
        return u.o(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
