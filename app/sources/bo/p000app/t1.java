package bo.p000app;

import ch.qos.logback.classic.Level;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"Lbo/app/t1;", "", "Lbo/app/h2;", "a", "()Lbo/app/h2;", "getHttpConnector$annotations", "()V", "httpConnector", "<init>", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class t1 {
    public static final t1 a = new t1();
    private static final int b = Level.TRACE_INT;
    private static h2 c;

    private t1() {
    }

    public static final h2 a() {
        h2 h2Var = c;
        return h2Var == null ? new i3(new s1(b)) : h2Var;
    }
}
