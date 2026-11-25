package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class csq extends l23 {
    public final bsq f;
    public final ArrayList g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csq(MapboxMap mapboxMap, bsq bsqVar, to6 to6Var) {
        super(mapboxMap, to6Var);
        mapboxMap.getClass();
        this.f = bsqVar;
        this.g = new ArrayList();
    }

    @Override // defpackage.rth
    public final List c() {
        return this.f.k;
    }

    @Override // defpackage.l23
    public final void i() {
        this.g.clear();
        bsq bsqVar = this.f;
        LinkedHashMap linkedHashMap = bsqVar.h;
        LinkedHashMap linkedHashMap2 = bsqVar.g;
        if (!linkedHashMap2.isEmpty()) {
            linkedHashMap2.clear();
            bsqVar.p();
        }
        if (!linkedHashMap.isEmpty()) {
            linkedHashMap.clear();
            bsqVar.o();
        }
        bsqVar.h();
    }

    public final String toString() {
        return "PointAnnotationManagerNode(#" + hashCode() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
