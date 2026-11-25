package defpackage;

import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aio implements add {
    public final /* synthetic */ cio b;

    public aio(cio cioVar) {
        this.b = cioVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        lcw lcwVar = (lcw) obj;
        cio cioVar = this.b;
        CopyOnWriteArrayList copyOnWriteArrayList = cioVar.c;
        copyOnWriteArrayList.clear();
        if (lcwVar != null && !lcwVar.equals(lcw.Companion.getEMPTY())) {
            Feature featureFromGeometry = Feature.fromGeometry(j740.b0(lcwVar), (JsonObject) null, "OverlayLocationMarkerMapElementController.FeatureId");
            featureFromGeometry.getClass();
            featureFromGeometry.addStringProperty("path", cioVar.b);
            copyOnWriteArrayList.add(featureFromGeometry);
        }
        cioVar.j();
        return Unit.a;
    }
}
