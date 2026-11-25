package defpackage;

import android.content.Context;
import com.google.android.filament.Engine;
import com.google.android.filament.EntityManager;
import com.google.android.filament.gltfio.AssetLoader;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.ResourceLoader;
import com.google.android.filament.gltfio.UbershaderProvider;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t6l {
    public final to6 a;
    public final UbershaderProvider b;
    public final AssetLoader c;
    public final ResourceLoader d;
    public final ArrayList e;

    public t6l(Engine engine, Context context) {
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(yn8.b);
        engine.getClass();
        context.getClass();
        this.a = mj6VarJ;
        UbershaderProvider ubershaderProvider = new UbershaderProvider(engine);
        this.b = ubershaderProvider;
        this.c = new AssetLoader(engine, ubershaderProvider, EntityManager.get());
        this.d = new ResourceLoader(engine, true);
        this.e = new ArrayList();
    }

    public final void a() {
        ResourceLoader resourceLoader;
        ArrayList arrayList;
        Iterator it;
        try {
            ect ectVar = gct.c;
            al6.Z(this.a, null);
            Unit unit = Unit.a;
            while (true) {
                boolean zHasNext = it.hasNext();
                AssetLoader assetLoader = this.c;
                if (!zHasNext) {
                    arrayList.clear();
                    assetLoader.destroy();
                    UbershaderProvider ubershaderProvider = this.b;
                    ubershaderProvider.destroyMaterials();
                    ubershaderProvider.destroy();
                    resourceLoader.destroy();
                    return;
                }
                FilamentAsset filamentAsset = (FilamentAsset) it.next();
                filamentAsset.getClass();
                try {
                    ect ectVar2 = gct.c;
                    filamentAsset.releaseSourceData();
                    Unit unit2 = Unit.a;
                } catch (Throwable unused) {
                    ect ectVar3 = gct.c;
                }
                try {
                    assetLoader.destroyAsset(filamentAsset);
                    Unit unit3 = Unit.a;
                } catch (Throwable unused2) {
                    ect ectVar4 = gct.c;
                }
                arrayList.remove(filamentAsset);
            }
        } catch (Throwable unused3) {
            ect ectVar5 = gct.c;
        }
        resourceLoader = this.d;
        resourceLoader.asyncCancelLoad();
        resourceLoader.evictResourceData();
        arrayList = this.e;
        it = CollectionsKt.M0(arrayList).iterator();
    }
}
