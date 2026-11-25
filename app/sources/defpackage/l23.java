package defpackage;

import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l23 extends jfx implements rth {
    public boolean e;

    @Override // defpackage.rth
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.rth
    public final LayerPosition b(t5k t5kVar) {
        return eg4.L(this, t5kVar);
    }

    @Override // defpackage.jfx, defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        MapboxLogger.logD("BaseAnnotationNode", "[" + this + "] onAttached() called with: parent = " + t5kVar);
        super.d(t5kVar);
        h(new k23(t5kVar, this));
    }

    @Override // defpackage.t5k
    public final void e() {
        i();
    }

    @Override // defpackage.t5k
    public final void f(t5k t5kVar) {
        t5kVar.getClass();
        h(new k23(this, t5kVar));
    }

    @Override // defpackage.t5k
    public final void g(t5k t5kVar) {
        t5kVar.getClass();
        i();
    }

    public abstract void i();
}
