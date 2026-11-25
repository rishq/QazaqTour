package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.LayerPosition;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ifx extends gex {
    public final LayerPosition b;
    public ack c;

    public ifx(LayerPosition layerPosition) {
        layerPosition.getClass();
        this.b = layerPosition;
    }

    @Override // defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        ack ackVar = (ack) t5kVar;
        ackVar.getClass();
        this.c = ackVar;
    }

    @Override // defpackage.t5k
    public final void e() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((t5k) it.next()).e();
        }
    }

    @Override // defpackage.t5k
    public final void g(t5k t5kVar) {
        t5kVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((t5k) it.next()).e();
        }
    }

    @Override // defpackage.gex
    public final ack h() {
        ack ackVar = this.c;
        if (ackVar != null) {
            return ackVar;
        }
        Intrinsics.l("mapStyleNode");
        throw null;
    }

    public final String toString() {
        return "StyleLayerPositionNode(layerPosition=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
