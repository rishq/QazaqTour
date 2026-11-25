package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.LayerPosition;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tth {
    public final Map a = new LinkedHashMap();

    public final void a(String str, gh5 gh5Var) {
        str.getClass();
        b(new LayerPosition(str, null, null), gh5Var);
    }

    public final void b(LayerPosition layerPosition, gh5 gh5Var) {
        layerPosition.getClass();
        Map map = this.a;
        if (map.containsKey(layerPosition)) {
            i1f.w("LayerPosition [", layerPosition, "] already has content.");
        } else {
            map.put(layerPosition, gh5Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tth) && this.a.equals(((tth) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return fbu.m(new StringBuilder("LayerPositionedContent(entries="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
