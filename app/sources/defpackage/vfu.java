package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vfu extends v4e implements Function1 {
    public static final vfu b = new vfu(1, ifu.class, "toSqlCreateLineString", "toSqlCreateLineString()Ljava/lang/String;", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ifu ifuVar = (ifu) obj;
        ifuVar.getClass();
        StringBuilder sb = new StringBuilder(d6e.o(ifuVar.a, ServerSentEventKt.SPACE, ifuVar.b.getSqliteString()));
        Iterator it = ifuVar.c.iterator();
        while (it.hasNext()) {
            sb.append(ServerSentEventKt.SPACE + ((mfu) it.next()).a());
        }
        return sb.toString();
    }
}
