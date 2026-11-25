package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TileRegionError;
import com.mapbox.common.TileRegionErrorType;
import com.mapbox.common.TileRegionLoadProgress;
import com.mapbox.common.TileStoreObserver;
import com.mapbox.geojson.Geometry;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aty implements TileStoreObserver {
    public final g4y a;
    public final Object b;
    public final x42 c;
    public volatile int d;

    public aty(g4y g4yVar) {
        g4yVar.getClass();
        this.a = g4yVar;
        this.b = new Object();
        this.c = new x42();
    }

    @Override // com.mapbox.common.TileStoreObserver
    public final void onRegionGeometryChanged(String str, Geometry geometry) {
        str.getClass();
        geometry.getClass();
    }

    @Override // com.mapbox.common.TileStoreObserver
    public final void onRegionLoadFinished(String str, Expected expected) {
        str.getClass();
        expected.getClass();
        TileRegionError tileRegionError = (TileRegionError) expected.getError();
        if (tileRegionError == null) {
            synchronized (this.b) {
                this.d++;
            }
            return;
        }
        TileRegionErrorType type = tileRegionError.getType();
        type.getClass();
        String message = tileRegionError.getMessage();
        message.getClass();
        ((duy) this.a).getClass();
        zsy zsyVar = new zsy(str, type, message, System.currentTimeMillis());
        synchronized (this.b) {
            try {
                this.c.addLast(zsyVar);
                while (true) {
                    x42 x42Var = this.c;
                    if (x42Var.d > 50) {
                        x42Var.removeFirst();
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.common.TileStoreObserver
    public final void onRegionLoadProgress(String str, TileRegionLoadProgress tileRegionLoadProgress) {
        str.getClass();
        tileRegionLoadProgress.getClass();
    }

    @Override // com.mapbox.common.TileStoreObserver
    public final void onRegionMetadataChanged(String str, Value value) {
        str.getClass();
        value.getClass();
    }

    @Override // com.mapbox.common.TileStoreObserver
    public final void onRegionRemoved(String str) {
        str.getClass();
        synchronized (this.b) {
        }
    }
}
