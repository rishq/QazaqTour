package defpackage;

import android.view.View;
import com.mapbox.maps.MapView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class al20 implements l8i {
    public final WeakReference b;
    public boolean d;
    public l8i e;
    public final czd g;
    public final p8i c = new p8i(this, true);
    public final yj20 f = new yj20(this, (byte) 1);

    public al20(MapView mapView) {
        this.b = new WeakReference(mapView);
        czd czdVar = new czd(this, (byte) 2);
        this.g = czdVar;
        mapView.addOnAttachStateChangeListener(czdVar);
        if (mapView.isAttachedToWindow()) {
            a(mapView);
        }
    }

    public final void a(View view) {
        m7i lifecycle;
        if (this.d) {
            return;
        }
        l8i l8iVar = this.e;
        yj20 yj20Var = this.f;
        if (l8iVar != null && (lifecycle = l8iVar.getLifecycle()) != null) {
            lifecycle.c(yj20Var);
        }
        l8i l8iVarC = jiz.c(view);
        if (l8iVarC == null) {
            k530.f("Please ensure that the hosting activity/fragment is a valid LifecycleOwner");
            return;
        }
        this.c.h(l8iVarC.getLifecycle().b());
        l8iVarC.getLifecycle().a(yj20Var);
        this.e = l8iVarC;
        this.d = true;
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.c;
    }
}
