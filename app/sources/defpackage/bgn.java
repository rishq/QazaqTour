package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bgn {
    public final cgn a;
    public final List b;
    public final q0b c;
    public final q0b d;
    public List e;

    public bgn(cgn cgnVar, y9a y9aVar) {
        cgnVar.getClass();
        y9aVar.getClass();
        this.a = cgnVar;
        this.b = y9aVar;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, new lkl("otc-write"));
        qvu qvuVar = awu.a;
        this.c = new q0b(executorServiceNewFixedThreadPool);
        this.d = new q0b(Executors.newFixedThreadPool(10, new lkl("otc-read")));
    }

    public final dfw a(boolean z) {
        return new dfw(new bfw(new rew(new agn(this, (byte) 2), (byte) 1), new lgk(new le2(z, this, (byte) 5), HttpConstants.CR), (byte) 0), new lgk(new xfn(this, (byte) 0), (byte) 14));
    }
}
