package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dsq extends l23 {
    public final bsq f;
    public final lrq g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsq(MapboxMap mapboxMap, bsq bsqVar, lrq lrqVar, to6 to6Var) {
        super(mapboxMap, to6Var);
        mapboxMap.getClass();
        this.f = bsqVar;
        this.g = lrqVar;
    }

    @Override // defpackage.rth
    public final List c() {
        return this.f.k;
    }

    @Override // defpackage.l23
    public final void i() {
        bsq bsqVar = this.f;
        LinkedHashMap linkedHashMap = bsqVar.g;
        lrq lrqVar = this.g;
        String str = lrqVar.a;
        if (linkedHashMap.remove(str) != null) {
            bsqVar.p();
        } else if (bsqVar.h.remove(str) != null) {
            bsqVar.o();
        } else {
            MapboxLogger.logW("AnnotationManagerImpl", "Can't delete annotation: " + lrqVar + ", the annotation isn't an active annotation.");
        }
        bsqVar.h();
    }

    public final String toString() {
        return "PointAnnotationNode(#" + hashCode() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
