package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p460 {
    public static final p460 b = new p460(new q2("Failure occurred while trying to finish a future.", HttpConstants.CR));
    public final Throwable a;

    public p460(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
