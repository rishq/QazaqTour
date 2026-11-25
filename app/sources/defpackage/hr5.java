package defpackage;

import com.typesafe.config.b;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hr5 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ClassLoader c;

    public /* synthetic */ hr5(ClassLoader classLoader, byte b) {
        this.b = b;
        this.c = classLoader;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.b) {
            case 0:
                ClassLoader classLoader = this.c;
                try {
                    wbw wbwVar = pr5.a.c.b.N(qr5.a(classLoader, "unresolvedReference", new hr5(classLoader, (byte) 1))).c;
                    return wbwVar.h(wbwVar, new b());
                } catch (ExceptionInInitializerError e) {
                    throw rr5.b(e);
                }
            default:
                lp3 lp3Var = new lp3((et5) null, (String) null, true, (y1e) null, (ClassLoader) null);
                ClassLoader classLoader2 = this.c;
                if (classLoader2 != null) {
                    lp3Var = new lp3((et5) null, (String) null, true, (y1e) null, classLoader2);
                }
                return yop.e("reference.conf", lp3Var).g().c;
        }
    }
}
