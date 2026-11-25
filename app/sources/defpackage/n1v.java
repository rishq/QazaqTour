package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n1v {
    public static final /* synthetic */ dgh[] e = {new lkr(n1v.class, "sessionIdsProvider", "getSessionIdsProvider()Lio/embrace/android/embracesdk/internal/session/id/SessionIdsProvider;", 0), new lkr(n1v.class, "deviceIdentifier", "getDeviceIdentifier()Ljava/lang/String;", 0), new lkr(n1v.class, "crashVerifier", "getCrashVerifier()Lio/embrace/android/embracesdk/internal/instrumentation/crash/LastRunCrashVerifier;", 0)};
    public final c9j a;
    public final i550 b;
    public final i550 c;
    public final i550 d;

    public n1v(cal calVar, c9j c9jVar) {
        this.a = c9jVar;
        byte b = 27;
        this.b = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 11));
        this.c = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 12));
        this.d = new i550(new e6(c9jVar, b), new yk3(calVar, HttpConstants.CR));
    }

    public final boolean a() {
        return ((AtomicBoolean) this.a.e).get();
    }
}
