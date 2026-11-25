package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.internal.connection.RouteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qv5 implements nvg {
    public static final qv5 a = new qv5();

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) throws IOException {
        mvgVar.getClass();
        w1s w1sVar = (w1s) mvgVar;
        n1s n1sVar = w1sVar.a;
        synchronized (n1sVar) {
            if (!n1sVar.p) {
                throw new IllegalStateException("released");
            }
            if (n1sVar.o) {
                throw new IllegalStateException("Check failed.");
            }
            if (n1sVar.n) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.a;
        }
        qza qzaVar = n1sVar.j;
        qzaVar.getClass();
        OkHttpClient okHttpClient = n1sVar.b;
        try {
            oza ozaVar = new oza(n1sVar, n1sVar.f, qzaVar, qzaVar.a(w1sVar.f, w1sVar.g, w1sVar.h, okHttpClient.retryOnConnectionFailure(), okHttpClient.pingIntervalMillis(), !Intrinsics.f(w1sVar.e.b, "GET")).j(okHttpClient, w1sVar));
            n1sVar.m = ozaVar;
            n1sVar.r = ozaVar;
            synchronized (n1sVar) {
                n1sVar.n = true;
                n1sVar.o = true;
            }
            if (!n1sVar.q) {
                return w1s.a(w1sVar, 0, ozaVar, null, 0, 0, 0, 61).b(w1sVar.e);
            }
            k530.n("Canceled");
            return null;
        } catch (IOException e) {
            qzaVar.b(e);
            throw new RouteException(e);
        } catch (RouteException e2) {
            qzaVar.b(e2.c);
            throw e2;
        }
    }
}
