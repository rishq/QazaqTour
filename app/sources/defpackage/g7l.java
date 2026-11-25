package defpackage;

import com.google.android.filament.Engine;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.FilamentInstance;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g7l extends v1t {
    public final FilamentInstance q;

    /* JADX WARN: Illegal instructions before constructor call */
    public g7l(FilamentInstance filamentInstance, int i) {
        filamentInstance.getClass();
        Engine engine = u2j.G(filamentInstance).getEngine();
        engine.getClass();
        super(engine, i);
        this.q = filamentInstance;
        FilamentAsset asset = this.q.getAsset();
        asset.getClass();
        asset.getName(i);
    }
}
