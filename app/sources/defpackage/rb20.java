package defpackage;

import com.mapbox.common.Cancelable;
import com.mapbox.common.TileRegionLoadProgress;
import com.mapbox.common.TileStore;
import com.mapbox.maps.OfflineManager;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rb20 {
    public final bo9 a;
    public final m79 b;
    public final m9h c;
    public final ofy d;
    public final aty e;
    public final boolean f;
    public final ConcurrentHashMap g;
    public final OfflineManager h;
    public final v2y i;

    public rb20(scn scnVar, m79 m79Var, m9h m9hVar, ofy ofyVar, aty atyVar, boolean z) {
        scnVar.getClass();
        ofyVar.getClass();
        atyVar.getClass();
        this.a = scnVar;
        this.b = m79Var;
        this.c = m9hVar;
        this.d = ofyVar;
        this.e = atyVar;
        this.f = z;
        this.g = new ConcurrentHashMap();
        this.h = new OfflineManager();
        this.i = myh.b(new gc10((Object) this, (byte) 9));
    }

    public static float b(TileRegionLoadProgress tileRegionLoadProgress) {
        if (tileRegionLoadProgress.getRequiredResourceCount() > 0) {
            return tileRegionLoadProgress.getCompletedResourceCount() / tileRegionLoadProgress.getRequiredResourceCount();
        }
        return 0.0f;
    }

    public final void a(ogk ogkVar) {
        Cancelable cancelable = (Cancelable) this.g.remove(ogkVar);
        ofy ofyVar = this.d;
        if (cancelable == null) {
            tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "No active download found for " + ogkVar, null, 12);
            return;
        }
        tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "Active download found for " + ogkVar, null, 12);
        cancelable.cancel();
    }

    public final void c(ogk ogkVar, boolean z) {
        tfj.i(this.d.a(), "V11OfflineManagerBehavior", "attempting purge for " + ogkVar + " from " + Thread.currentThread(), null, 12);
        a(ogkVar);
        ((TileStore) this.i.getValue()).removeTileRegion(ogkVar.toString(), new n8k(this, ogkVar, z, (byte) 3));
    }
}
