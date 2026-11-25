package defpackage;

import com.qazaqtour.qazaqtour.worker.map.MapDownloadException;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileRegion;
import com.mapbox.common.TileRegionCallback;
import com.mapbox.common.TileRegionError;
import com.mapbox.common.TileRegionLoadProgress;
import com.mapbox.common.TileRegionLoadProgressCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pb20 implements TileRegionLoadProgressCallback, TileRegionCallback {
    public final /* synthetic */ rb20 b;
    public final /* synthetic */ ogk c;

    public /* synthetic */ pb20(rb20 rb20Var, ogk ogkVar) {
        this.b = rb20Var;
        this.c = ogkVar;
    }

    @Override // com.mapbox.common.TileRegionLoadProgressCallback
    public void run(TileRegionLoadProgress tileRegionLoadProgress) {
        byte b;
        tileRegionLoadProgress.getClass();
        rb20 rb20Var = this.b;
        m79 m79Var = rb20Var.b;
        m9h m9hVar = rb20Var.c;
        ofy ofyVar = rb20Var.d;
        ogk ogkVar = this.c;
        on9 on9Var = (on9) m79Var.invoke(ogkVar);
        if (on9Var == null) {
            b = -1;
        } else {
            b = on9Var instanceof jn9 ? (byte) 0 : (byte) -2;
        }
        if (b == -1) {
            tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "Creating In Progress download for " + ogkVar, null, 12);
            m9hVar.invoke(ogkVar, new jn9(tileRegionLoadProgress.getCompletedResourceSize(), rb20.b(tileRegionLoadProgress)));
            return;
        }
        if (b != 0) {
            tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "not updating status, was already " + on9Var, null, 12);
            return;
        }
        jn9 jn9Var = (jn9) on9Var;
        float f = jn9Var.a;
        long j = jn9Var.b;
        if (f > rb20.b(tileRegionLoadProgress)) {
            tfj.k(ofyVar.a(), "V11OfflineManagerBehavior", jn9Var.a + " greater than " + rb20.b(tileRegionLoadProgress), null, null, null, 28);
            return;
        }
        if (j > tileRegionLoadProgress.getCompletedResourceSize()) {
            tfj.k(ofyVar.a(), "V11OfflineManagerBehavior", j + " greater than " + tileRegionLoadProgress.getCompletedResourceSize(), null, null, null, 28);
            return;
        }
        tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "Updating In Progress download for " + ogkVar + " at " + (rb20.b(tileRegionLoadProgress) * 100.0f) + "%", null, 12);
        m9hVar.invoke(ogkVar, new jn9(tileRegionLoadProgress.getCompletedResourceSize(), rb20.b(tileRegionLoadProgress)));
    }

    @Override // com.mapbox.common.TileRegionCallback
    public void run(Expected expected) {
        MapDownloadException mapboxTileCountLimitExceeded;
        Object hn9Var;
        expected.getClass();
        boolean zIsValue = expected.isValue();
        rb20 rb20Var = this.b;
        ogk ogkVar = this.c;
        if (zIsValue) {
            tfj.i(rb20Var.d.a(), "V11OfflineManagerBehavior", "Download Complete for " + ogkVar, null, 12);
            TileRegion tileRegion = (TileRegion) expected.getValue();
            if (tileRegion != null) {
                hn9Var = new en9(tileRegion.getCompletedResourceSize(), tileRegion.getCompletedResourceCount());
            } else {
                hn9Var = new hn9(new MapDownloadException.MapboxGetOfflineRegions("Completion event was called for " + ogkVar + " but expected value was null."));
            }
            rb20Var.c.invoke(ogkVar, hn9Var);
        }
        TileRegionError tileRegionError = (TileRegionError) expected.getError();
        if (tileRegionError != null) {
            tfj.i(rb20Var.d.a(), "V11OfflineManagerBehavior", "Completion Error for " + ogkVar + ": " + tileRegionError.getMessage(), null, 12);
            switch (qb20.a[tileRegionError.getType().ordinal()]) {
                case 1:
                    mapboxTileCountLimitExceeded = MapDownloadException.MapboxDownloadCancelled.c;
                    break;
                case 2:
                    String message = tileRegionError.getMessage();
                    message.getClass();
                    mapboxTileCountLimitExceeded = new MapDownloadException.MapboxTileCountLimitExceeded(message);
                    break;
                case 3:
                    String message2 = tileRegionError.getMessage();
                    message2.getClass();
                    mapboxTileCountLimitExceeded = new MapDownloadException.MapboxDiskFull(message2);
                    break;
                case 4:
                case 5:
                    String message3 = tileRegionError.getMessage();
                    message3.getClass();
                    mapboxTileCountLimitExceeded = new MapDownloadException.MapboxResourcesMissing(message3);
                    break;
                case 6:
                    String message4 = tileRegionError.getMessage();
                    message4.getClass();
                    mapboxTileCountLimitExceeded = new MapDownloadException.MapboxResponseError(message4);
                    break;
                default:
                    k530.a();
                    return;
            }
            rb20Var.c.invoke(ogkVar, new hn9(mapboxTileCountLimitExceeded));
        }
        rb20Var.a(ogkVar);
    }
}
