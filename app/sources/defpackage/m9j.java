package defpackage;

import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m9j implements add {
    public final /* synthetic */ n9j b;

    public m9j(n9j n9jVar) {
        this.b = n9jVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        lcw lcwVar = (lcw) obj;
        y.a("LocationHighlightMarkerMapElementController", "we have a latlng: " + lcwVar);
        n9j n9jVar = this.b;
        CopyOnWriteArrayList copyOnWriteArrayList = n9jVar.c;
        copyOnWriteArrayList.clear();
        if (lcwVar != null && !lcwVar.equals(lcw.Companion.getEMPTY())) {
            Feature featureFromGeometry = Feature.fromGeometry(j740.b0(lcwVar), (JsonObject) null, "location highlight feature id");
            featureFromGeometry.getClass();
            featureFromGeometry.addStringProperty("path", n9jVar.b);
            copyOnWriteArrayList.add(featureFromGeometry);
        }
        n9jVar.j();
        return Unit.a;
    }
}
