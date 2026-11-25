package defpackage;

import android.view.View;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zgk implements k8i {
    public final /* synthetic */ MapView b;
    public final /* synthetic */ al20 c;
    public final /* synthetic */ MapView d;
    public final /* synthetic */ ahk e;

    public zgk(MapView mapView, al20 al20Var, MapView mapView2, ahk ahkVar) {
        this.b = mapView;
        this.c = al20Var;
        this.d = mapView2;
        this.e = ahkVar;
    }

    @h5o(j7i.ON_DESTROY)
    public final void onDestroy() {
        m7i lifecycle;
        MapboxLogger.logI("MapboxLifecyclePlugin", "onDestroy is called, MapboxLifecycleObserver will be notified.");
        this.b.onDestroy();
        al20 al20Var = this.c;
        al20Var.c.c(this);
        l8i l8iVar = al20Var.e;
        if (l8iVar != null && (lifecycle = l8iVar.getLifecycle()) != null) {
            lifecycle.c(al20Var.f);
        }
        View view = (View) al20Var.b.get();
        if (view != null) {
            view.removeOnAttachStateChangeListener(al20Var.g);
        }
        this.d.getContext().unregisterComponentCallbacks(this.e);
    }

    @h5o(j7i.ON_RESUME)
    public final void onResume() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onResume is called, MapboxLifecycleObserver will be notified.");
        this.b.onResume();
    }

    @h5o(j7i.ON_START)
    public final void onStart() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onStart is called, MapboxLifecycleObserver will be notified.");
        this.b.onStart();
    }

    @h5o(j7i.ON_STOP)
    public final void onStop() {
        MapboxLogger.logI("MapboxLifecyclePlugin", "onStop is called, MapboxLifecycleObserver will be notified.");
        this.b.onStop();
    }
}
