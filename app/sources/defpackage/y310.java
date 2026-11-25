package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y310 extends igh {
    public static final x310 g = new x310(null);
    public final String d;
    public final rgh e;
    public volatile List f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y310(Object obj, rgh rghVar) {
        super(obj);
        obj.getClass();
        rghVar.getClass();
        this.d = "PluginConfigT";
        this.e = rghVar;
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
        if (this.f == null) {
            this.f = list;
        } else {
            ea20.h("Upper bounds of type parameter '", this, "' have already been initialized.");
        }
    }
}
