package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ez00 extends c9h {
    public static final ez00 d = new ez00(tos.a.b(fz00.class));

    @Override // defpackage.c9h
    public final egh c(k9h k9hVar) {
        k9hVar.getClass();
        k9h k9hVar2 = (k9h) l9h.g(k9hVar).get("state");
        String strK = k9hVar2 != null ? l9h.h(k9hVar2).k() : null;
        Object obj = l9h.g(k9hVar).get("result");
        bah bahVar = obj instanceof bah ? (bah) obj : null;
        boolean z = (bahVar != null ? (k9h) bahVar.get("error") : null) != null;
        if (Intrinsics.f(strK, "completed")) {
            return z ? ny00.Companion.serializer() : zy00.Companion.serializer();
        }
        return dz00.Companion.serializer();
    }
}
