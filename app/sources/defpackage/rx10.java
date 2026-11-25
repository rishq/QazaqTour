package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rx10 {
    public static final String getFullName(wq10 wq10Var) {
        wq10Var.getClass();
        return d6e.o(wq10Var.getFirstName(), ServerSentEventKt.SPACE, wq10Var.getLastName());
    }
}
