package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g2i extends igh implements z210, v310 {
    public final String d;
    public final rgh e;
    public volatile List f;
    public final xvh g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2i(Object obj, rgh rghVar) {
        super(obj);
        obj.getClass();
        rghVar.getClass();
        this.d = "PluginConfigT";
        this.e = rghVar;
        this.g = myh.a(f2i.PUBLICATION, new y5h(obj, this, (byte) 11));
    }

    @Override // defpackage.igh
    public final String b() {
        return this.d;
    }

    @Override // defpackage.igh
    public final List getUpperBounds() {
        List list = this.f;
        if (list != null) {
            return list;
        }
        List listC = a.c(tos.a(Object.class));
        this.f = listC;
        return listC;
    }

    @Override // defpackage.igh
    public final rgh k() {
        return this.e;
    }

    public final void o(List list) {
        list.getClass();
        this.f = list;
    }
}
