package defpackage;

import com.mapbox.geojson.Feature;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hev extends pkk implements tzj {
    public final al5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hev(String str, xak xakVar) {
        super(str);
        str.getClass();
        xakVar.getClass();
        this.e = new al5();
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        feature.getClass();
        String stringProperty = feature.getStringProperty("path");
        String str = this.b;
        y.a("SelectableMarkerMapElementController", "handleFeatureTap: " + (stringProperty == null ? false : stringProperty.equals(str)));
        String stringProperty2 = feature.getStringProperty("path");
        if (!(stringProperty2 == null ? false : stringProperty2.equals(str))) {
            return false;
        }
        o(feature);
        return true;
    }

    public final void k() {
        ArrayList arrayListM = m();
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListM));
        Iterator it = arrayListM.iterator();
        while (it.hasNext()) {
            ((Feature) it.next()).addBooleanProperty("selected", Boolean.FALSE);
            arrayList.add(Unit.a);
        }
        j();
        arrayListM.isEmpty();
    }

    public abstract xak l();

    public final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (Intrinsics.f(((Feature) obj).getBooleanProperty("selected"), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public abstract void n(Feature feature);

    public final void o(Feature feature) {
        Object next;
        feature.getClass();
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((Feature) next).id(), feature.id()));
        Feature feature2 = (Feature) next;
        if (feature2 == null) {
            y.c("SelectableMarkerMapElementController", "Unable to locate feature " + feature.id() + ServerSentEventKt.SPACE + feature.properties(), true);
            return;
        }
        ArrayList arrayListM = m();
        Boolean booleanProperty = feature2.hasProperty("selected") ? feature2.getBooleanProperty("selected") : Boolean.FALSE;
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListM));
        Iterator it2 = arrayListM.iterator();
        while (it2.hasNext()) {
            ((Feature) it2.next()).addBooleanProperty("selected", Boolean.FALSE);
            arrayList.add(Unit.a);
        }
        if (booleanProperty.booleanValue()) {
            l().a.g(new nak(false));
            return;
        }
        feature2.addBooleanProperty("selected", Boolean.TRUE);
        y.a("SelectableMarkerMapElementController", "selecting feature for " + tos.a.b(getClass()).A());
        j();
        n(feature);
    }
}
