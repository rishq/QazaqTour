package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lth implements Expected.Action {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nth c;

    public /* synthetic */ lth(nth nthVar, byte b) {
        this.b = b;
        this.c = nthVar;
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public final void run(Object obj) {
        byte b = this.b;
        nth nthVar = this.c;
        None none = (None) obj;
        switch (b) {
            case 0:
                none.getClass();
                MapboxLogger.logD("LayerNode", "Added persistent layer: " + nthVar.i);
                ntw ntwVar = nthVar.h;
                if (ntwVar != null) {
                    ntwVar.c(nthVar.e, nthVar.g);
                }
                break;
            default:
                none.getClass();
                MapboxLogger.logD("LayerNode", "Added layer: " + nthVar.i);
                ntw ntwVar2 = nthVar.h;
                if (ntwVar2 != null) {
                    ntwVar2.c(nthVar.e, nthVar.g);
                }
                break;
        }
    }
}
