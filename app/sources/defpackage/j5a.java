package defpackage;

import io.ktor.server.engine.EmbeddedServer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j5a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ EmbeddedServer c;

    public /* synthetic */ j5a(EmbeddedServer embeddedServer, byte b) {
        this.b = b;
        this.c = embeddedServer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        EmbeddedServer embeddedServer = this.c;
        switch (b) {
            case 0:
                return EmbeddedServer.modules_delegate$lambda$2(embeddedServer);
            default:
                return EmbeddedServer.start$lambda$21(embeddedServer);
        }
    }
}
