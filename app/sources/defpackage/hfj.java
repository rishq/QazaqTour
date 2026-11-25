package defpackage;

import com.mapbox.geojson.Feature;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hfj extends v3 {
    public final List c;

    public hfj(List list) {
        list.getClass();
        this.c = list;
    }

    @Override // defpackage.x1, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Feature) {
            return super.contains((Feature) obj);
        }
        return false;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.size();
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (Feature) this.c.get(i);
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Feature) {
            return super.indexOf((Feature) obj);
        }
        return -1;
    }

    @Override // defpackage.v3, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Feature) {
            return super.lastIndexOf((Feature) obj);
        }
        return -1;
    }

    @Override // defpackage.x1
    public final String toString() {
        return fbu.f(d(), "GeoJSON features size=");
    }
}
