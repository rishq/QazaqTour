package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class t6h extends a5h {
    public static final /* synthetic */ dgh[] g = {new lkr(t6h.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0)};
    public final bcj f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6h(ans ansVar, opv opvVar) {
        super(opvVar, ansVar, j2x.t);
        opvVar.getClass();
        this.f = new bcj((fcj) ((b00) opvVar.b).a, new a6h(this, (byte) 3));
    }

    @Override // defpackage.a5h, defpackage.hg1
    public final Map d() {
        return (Map) bb20.V(this.f, g[0]);
    }
}
