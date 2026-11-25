package defpackage;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bu8 implements URLStreamHandlerFactory {
    public final URLStreamHandlerFactory a;
    public final ijd b;
    public final cr4 c;
    public final u5g d;

    public bu8(URLStreamHandlerFactory uRLStreamHandlerFactory, ijd ijdVar, cr4 cr4Var, u5g u5gVar) {
        this.a = uRLStreamHandlerFactory;
        this.b = ijdVar;
        this.c = cr4Var;
        this.d = u5gVar;
    }

    @Override // java.net.URLStreamHandlerFactory
    public final URLStreamHandler createURLStreamHandler(String str) {
        URLStreamHandler uRLStreamHandlerCreateURLStreamHandler;
        try {
            uRLStreamHandlerCreateURLStreamHandler = this.a.createURLStreamHandler(str);
        } catch (Throwable unused) {
            uRLStreamHandlerCreateURLStreamHandler = null;
        }
        return uRLStreamHandlerCreateURLStreamHandler != null ? new cu8(uRLStreamHandlerCreateURLStreamHandler, this.c, this.d) : ((xtg) this.b.invoke()).createURLStreamHandler(str);
    }
}
