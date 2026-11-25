package defpackage;

import com.qazaqtour.infra.image.precache.ImagePreCacheWorker;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class amg {
    public final wvh a;
    public final u8h b;

    public amg(wvh wvhVar, u8h u8hVar) {
        wvhVar.getClass();
        u8hVar.getClass();
        this.a = wvhVar;
        this.b = u8hVar;
    }

    public final void a(long j, Set set) {
        set.getClass();
        Object obj = this.a.get();
        obj.getClass();
        u8h u8hVar = this.b;
        u8hVar.getClass();
        oh9 oh9Var = new oh9(ImagePreCacheWorker.class);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.UNMETERED;
        l0nVar.getClass();
        ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        HashMap map = new HashMap();
        map.put("Keys.ImagePreCacheWorker.CanonicalId", Long.valueOf(j));
        map.put("Keys.ImagePreCacheWorker.Images", u8hVar.c(new a52(yag.Companion.serializer(), (byte) 1), set));
        map.put("WORKER_CLASS_KEY", "ImagePreCacheWorker");
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        ((t930) oh9Var.b).e = z58Var;
        oh9Var.i(new UUID(3L, j));
        String strI = d6e.i(j, "image_pre_cache_canonical_id:");
        Set set2 = (Set) oh9Var.d;
        set2.add(strI);
        set2.add("ImagePreCacheWorker");
        ((y830) obj).c(new UUID(3L, j).toString(), v1b.REPLACE, oh9Var.b());
    }
}
