package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 implements dr1 {
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public Object e;

    public b1(bvt bvtVar) {
        this.b = (byte) 3;
        bvtVar.getClass();
        this.c = bvtVar;
        this.d = new AtomicBoolean(false);
        this.e = myh.b(new de1(this, (byte) 26));
    }

    public y0e b() {
        bvt bvtVar = (bvt) this.c;
        bvtVar.a();
        if (((AtomicBoolean) this.d).compareAndSet(false, true)) {
            return (y0e) ((v2y) this.e).getValue();
        }
        String strI = i();
        bvtVar.getClass();
        bvtVar.a();
        bvtVar.b();
        return bvtVar.l().L0().c(strI);
    }

    public void e(MapboxStyleManager mapboxStyleManager, LayerPosition layerPosition) {
        mapboxStyleManager.getClass();
        this.e = mapboxStyleManager;
        String error = mapboxStyleManager.addPersistentStyleLayer(new Value((HashMap<String, Value>) this.d), layerPosition).getError();
        if (error != null) {
            throw new MapboxLocationComponentException("Add layer failed: ".concat(error));
        }
    }

    public void g() {
        ((ArrayList) this.e).clear();
        this.d = this.c;
        o();
    }

    public abstract String i();

    @Override // defpackage.dr1
    public Object j() {
        return this.d;
    }

    @Override // defpackage.dr1
    public void l(Object obj) {
        ((ArrayList) this.e).add(this.d);
        this.d = obj;
    }

    public abstract evd n();

    public void o() {
        ((bvh) this.c).S();
    }

    public void p(y0e y0eVar) {
        y0eVar.getClass();
        if (y0eVar == ((y0e) ((v2y) this.e).getValue())) {
            ((AtomicBoolean) this.d).set(false);
        }
    }

    @Override // defpackage.dr1
    public void q() {
        ArrayList arrayList = (ArrayList) this.e;
        this.d = arrayList.remove(arrayList.size() - 1);
    }

    public void r(String str, Value value) {
        String error;
        ((HashMap) this.d).put(str, value);
        MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) this.e;
        if (mapboxStyleManager == null || (error = mapboxStyleManager.setStyleLayerProperty((String) this.c, str, value).getError()) == null) {
            return;
        }
        StringBuilder sbW = rr4.w("Set layer property \"", str, "\" failed:\nError: ", error, "\nValue set: ");
        sbW.append(value);
        MapboxLogger.logE("MapboxLocationLayerWrapper", sbW.toString());
    }

    public String toString() {
        switch (this.b) {
            case 2:
                return getClass().getSimpleName() + ": " + n();
            default:
                return super.toString();
        }
    }

    public b1(dkl dklVar, p410 p410Var, ysw yswVar) {
        this.b = (byte) 2;
        this.c = dklVar;
        this.d = p410Var;
        this.e = yswVar;
    }

    public b1(String str) {
        this.b = (byte) 1;
        this.c = str;
        this.d = new HashMap();
    }

    public b1(Object obj) {
        this.b = (byte) 0;
        this.c = obj;
        this.e = new ArrayList();
        this.d = obj;
    }
}
