package defpackage;

import java.net.URL;
import java.net.URLStreamHandlerFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r5g extends v4e implements Function1 {
    public static final r5g b = new r5g(1, URL.class, "setURLStreamHandlerFactory", "setURLStreamHandlerFactory(Ljava/net/URLStreamHandlerFactory;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        URL.setURLStreamHandlerFactory((URLStreamHandlerFactory) obj);
        return Unit.a;
    }
}
