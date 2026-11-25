package defpackage;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xtg implements URLStreamHandlerFactory {
    public final URLStreamHandler a;
    public final cr4 b;
    public final u5g c;

    public xtg(URLStreamHandler uRLStreamHandler, cr4 cr4Var, u5g u5gVar) {
        this.a = uRLStreamHandler;
        this.b = cr4Var;
        this.c = u5gVar;
    }

    @Override // java.net.URLStreamHandlerFactory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final wtg createURLStreamHandler(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (!Intrinsics.f(lowerCase, "https")) {
            return null;
        }
        return new wtg(this.a, this.b, this.c);
    }
}
