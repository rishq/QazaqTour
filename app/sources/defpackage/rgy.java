package defpackage;

import com.google.android.filament.Box;
import com.google.android.filament.Engine;
import com.google.android.filament.LightManager;
import com.google.android.filament.RenderableManager;
import com.google.android.filament.gltfio.Animator;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.FilamentInstance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rgy extends l4n {
    public final FilamentInstance q;
    public final ArrayList r;
    public final ArrayList s;
    public final ArrayList t;
    public final ArrayList u;
    public final Animator v;
    public final LinkedHashMap w;

    /* JADX WARN: Code duplicated, block: B:54:0x01ee  */
    /* JADX WARN: Illegal instructions before constructor call */
    public rgy(FilamentInstance filamentInstance) {
        uz4 uz4Var;
        l4n l4nVar;
        Engine engine = u2j.G(filamentInstance).getEngine();
        engine.getClass();
        super(engine, filamentInstance.getRoot());
        this.q = filamentInstance;
        int[] entities = filamentInstance.getEntities();
        entities.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i : entities) {
            RenderableManager renderableManager = u2j.E(filamentInstance).getRenderableManager();
            renderableManager.getClass();
            if (renderableManager.hasComponent(i)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new g7l(this.q, ((Number) it.next()).intValue()));
        }
        this.r = arrayList2;
        FilamentInstance filamentInstance2 = this.q;
        filamentInstance2.getClass();
        int[] entities2 = filamentInstance2.getEntities();
        entities2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 : entities2) {
            LightManager lightManager = u2j.E(filamentInstance2).getLightManager();
            lightManager.getClass();
            if (lightManager.hasComponent(i2)) {
                arrayList3.add(Integer.valueOf(i2));
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            e7l e7lVar = new e7l(this.q, ((Number) it2.next()).intValue());
            e7lVar.y(this);
            arrayList4.add(e7lVar);
        }
        this.s = arrayList4;
        FilamentInstance filamentInstance3 = this.q;
        filamentInstance3.getClass();
        int[] entities3 = filamentInstance3.getEntities();
        entities3.getClass();
        ArrayList arrayList5 = new ArrayList();
        for (int i3 : entities3) {
            FilamentAsset asset = filamentInstance3.getAsset();
            asset.getClass();
            if (asset.getEngine().getCameraComponent(i3) != null) {
                arrayList5.add(Integer.valueOf(i3));
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            c7l c7lVar = new c7l(this.q, ((Number) it3.next()).intValue());
            c7lVar.y(this);
            arrayList6.add(c7lVar);
        }
        this.t = arrayList6;
        FilamentInstance filamentInstance4 = this.q;
        filamentInstance4.getClass();
        int[] entities4 = filamentInstance4.getEntities();
        entities4.getClass();
        ArrayList arrayList7 = new ArrayList();
        for (int i4 : entities4) {
            RenderableManager renderableManager2 = u2j.E(filamentInstance4).getRenderableManager();
            renderableManager2.getClass();
            if (!renderableManager2.hasComponent(i4)) {
                LightManager lightManager2 = u2j.E(filamentInstance4).getLightManager();
                lightManager2.getClass();
                if (!lightManager2.hasComponent(i4)) {
                    FilamentAsset asset2 = filamentInstance4.getAsset();
                    asset2.getClass();
                    if (asset2.getEngine().getCameraComponent(i4) == null) {
                        arrayList7.add(Integer.valueOf(i4));
                    }
                }
            }
        }
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            arrayList8.add(new d7l(this.q, ((Number) it4.next()).intValue()));
        }
        ArrayList arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(this.r, arrayList8), this.s), this.t);
        this.u = arrayListS0;
        Animator animator = this.q.getAnimator();
        animator.getClass();
        this.v = animator;
        this.w = new LinkedHashMap();
        Iterator it5 = arrayListS0.iterator();
        while (true) {
            Object obj = null;
            if (!it5.hasNext()) {
                break;
            }
            l4n l4nVar2 = (l4n) it5.next();
            Integer numB = l4nVar2.b();
            int i5 = this.c;
            if (numB != null && numB.intValue() == i5) {
                l4nVar = this;
            } else {
                for (Object obj2 : this.u) {
                    int i6 = ((l4n) obj2).c;
                    if (numB != null && i6 == numB.intValue()) {
                        obj = obj2;
                        break;
                    }
                }
                l4nVar = (l4n) obj;
                if (l4nVar == null) {
                    l4nVar = this;
                }
            }
            l4nVar2.y(l4nVar);
        }
        if (this.v.getAnimationCount() > 0) {
            int animationCount = this.v.getAnimationCount();
            for (int i7 = 0; i7 < animationCount; i7++) {
                if (i7 < this.v.getAnimationCount()) {
                    this.w.put(Integer.valueOf(i7), new f7l());
                }
            }
        }
        FilamentAsset filamentAssetG = u2j.G(this.q);
        filamentAssetG.getClass();
        Box boundingBox = filamentAssetG.getBoundingBox();
        boundingBox.getClass();
        float[] halfExtent = boundingBox.getHalfExtent();
        halfExtent.getClass();
        hd20 hd20Var = new hd20(halfExtent[0] * 2.0f, halfExtent[1] * 2.0f, halfExtent[2] * 2.0f);
        float[] center = boundingBox.getCenter();
        center.getClass();
        n640 n640Var = new n640(hd20Var, new hd20(center[0], center[1], center[2]));
        sz4 sz4Var = this.l;
        if (sz4Var == null) {
            sz4 sz4Var2 = new sz4();
            sz4Var2.f = 0;
            sz4Var2.g = new z340(sz4Var2, (byte) 11);
            sz4Var2.a = this;
            if (!Intrinsics.f(sz4Var, sz4Var2)) {
                sz4 sz4Var3 = this.l;
                if (sz4Var3 != null && (uz4Var = this.j) != null) {
                    uz4Var.b.remove(sz4Var3);
                }
                this.l = sz4Var2;
                uz4 uz4Var2 = this.j;
                if (uz4Var2 != null) {
                    uz4Var2.b.add(sz4Var2);
                }
            }
            sz4Var = sz4Var2;
        }
        if (sz4Var.c != n640Var) {
            sz4Var.c = n640Var;
            sz4Var.d = null;
        }
        v();
    }

    @Override // defpackage.l4n
    public final void l(long j) {
        super.l(j);
        u2j.G(this.q).popRenderable();
        Iterator it = this.w.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Animator animator = this.v;
            if (!zHasNext) {
                animator.updateBoneMatrices();
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            f7l f7lVar = (f7l) entry.getValue();
            f7lVar.getClass();
            float fAbs = Math.abs(1.0f) * ((float) hvo.D(j, Long.valueOf(f7lVar.a)));
            animator.getAnimationDuration(iIntValue);
            animator.applyAnimation(iIntValue, fAbs);
        }
    }
}
