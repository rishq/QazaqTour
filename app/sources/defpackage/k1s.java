package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k1s implements Runnable {
    public final jw3 b;
    public volatile AtomicInteger c = new AtomicInteger(0);
    public final /* synthetic */ n1s d;

    public k1s(n1s n1sVar, jw3 jw3Var) {
        this.d = n1sVar;
        this.b = jw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OkHttpClient okHttpClient;
        String strConcat = "OkHttp ".concat(this.d.c.a.h());
        n1s n1sVar = this.d;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            n1sVar.g.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.b.onResponse(n1sVar, n1sVar.f());
                        okHttpClient = n1sVar.b;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            yeq yeqVar = yeq.a;
                            yeq yeqVar2 = yeq.a;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            StringBuilder sb2 = new StringBuilder(n1sVar.q ? "canceled " : "");
                            sb2.append(n1sVar.d ? "web socket" : "call");
                            sb2.append(" to ");
                            sb2.append(n1sVar.c.a.h());
                            sb.append(sb2.toString());
                            String string = sb.toString();
                            yeqVar2.getClass();
                            yeq.i(4, string, e);
                        } else {
                            this.b.onFailure(n1sVar, e);
                        }
                        okHttpClient = n1sVar.b;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        n1sVar.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            lza.a(iOException, th);
                            this.b.onFailure(n1sVar, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    n1sVar.b.dispatcher().c(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            okHttpClient.dispatcher().c(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
