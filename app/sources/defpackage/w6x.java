package defpackage;

import io.ktor.server.http.content.StaticContentKt;
import io.ktor.server.routing.Route;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w6x implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ w6x(boolean z, Function2 function2, byte b) {
        this.b = b;
        this.c = z;
        this.d = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                return StaticContentKt.staticContentRoute$lambda$8$lambda$7(this.c, this.d, (Route) obj);
            default:
                return StaticContentKt.staticContentRoute$lambda$8$lambda$7$lambda$6(this.c, this.d, (Route) obj);
        }
    }
}
