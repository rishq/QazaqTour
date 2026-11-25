package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.TileRegion;
import com.mapbox.common.TileRegionError;
import com.mapbox.common.TileRegionsCallback;
import com.mapbox.maps.StylePackError;
import com.mapbox.maps.StylePacksCallback;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nik implements TileRegionsCallback, StylePacksCallback {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ d74 c;

    public nik(d74 d74Var) {
        this.c = d74Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [fct] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.ArrayList] */
    @Override // com.mapbox.common.TileRegionsCallback
    public final void run(Expected expected) {
        Object fctVar;
        String message;
        String message2;
        byte b = this.b;
        String str = "unknown Mapbox error";
        d74 d74Var = this.c;
        expected.getClass();
        switch (b) {
            case 0:
                if (d74Var.p() instanceof q6n) {
                    List list = (List) expected.getValue();
                    if (list != null) {
                        ect ectVar = gct.c;
                        List<TileRegion> list2 = list;
                        fctVar = new ArrayList(jz4.q(10, list2));
                        for (TileRegion tileRegion : list2) {
                            String id = tileRegion.getId();
                            id.getClass();
                            long requiredResourceCount = tileRegion.getRequiredResourceCount();
                            long completedResourceCount = tileRegion.getCompletedResourceCount();
                            long completedResourceSize = tileRegion.getCompletedResourceSize();
                            Date expires = tileRegion.getExpires();
                            fctVar.add(new pik(id, requiredResourceCount, completedResourceCount, completedResourceSize, expires != null ? expires.toInstant() : null));
                        }
                    } else {
                        ect ectVar2 = gct.c;
                        TileRegionError tileRegionError = (TileRegionError) expected.getError();
                        if (tileRegionError != null && (message = tileRegionError.getMessage()) != null) {
                            str = message;
                        }
                        fctVar = new fct(new IllegalStateException(str));
                    }
                    d74Var.resumeWith(new gct(fctVar));
                    return;
                }
                return;
            default:
                if (d74Var.p() instanceof q6n) {
                    List list3 = (List) expected.getValue();
                    if (list3 != null) {
                        ect ectVar3 = gct.c;
                        d74Var.resumeWith(list3);
                        return;
                    } else {
                        StylePackError stylePackError = (StylePackError) expected.getError();
                        if (stylePackError != null && (message2 = stylePackError.getMessage()) != null) {
                            str = message2;
                        }
                        throw new IllegalStateException(str);
                    }
                }
                return;
        }
    }

    public nik(d74 d74Var, k3l k3lVar) {
        this.c = d74Var;
    }
}
