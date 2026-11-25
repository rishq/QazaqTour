package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vw20 extends c9h {
    public static final vw20 d = new vw20(tos.a.b(uw20.class));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c9h
    public final egh c(k9h k9hVar) {
        k9hVar.getClass();
        return ((k9hVar instanceof bah) && ((Map) k9hVar).containsKey("routeLength")) ? pw20.Companion.serializer() : mw20.INSTANCE.serializer();
    }
}
