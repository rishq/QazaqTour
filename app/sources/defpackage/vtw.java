package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.opentelemetry.api.trace.StatusCode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface vtw extends tgg {
    static yjr I(mt2 mt2Var) {
        if (mt2Var != null) {
            return new yjr(mt2Var);
        }
        wj1.a("wrap", vtw.class, "spanContext");
        return yjr.b;
    }

    static vtw m(ri6 ri6Var) {
        if (ri6Var == null) {
            wj1.a("fromContext", vtw.class, CoreConstants.CONTEXT_SCOPE_VALUE);
            return yjr.b;
        }
        vtw vtwVar = (vtw) ri6Var.b(oo3.i);
        return vtwVar == null ? yjr.b : vtwVar;
    }

    default void C(double d, String str) {
        g(iwg.a(ra2.DOUBLE, str), Double.valueOf(d));
    }

    vtw H(StatusCode statusCode, String str);

    default void J(String str, boolean z) {
        g(iwg.a(ra2.BOOLEAN, str), Boolean.valueOf(z));
    }

    mt2 a();

    boolean c();

    vtw d(String str);

    @Override // defpackage.tgg
    default ri6 f(ri6 ri6Var) {
        return ri6Var.a(oo3.i, this);
    }

    vtw g(iwg iwgVar, Object obj);

    vtw n(String str, o42 o42Var, long j);

    default void o(String str, String str2) {
        g(iwg.a(ra2.STRING, str), str2);
    }

    default void w(long j, String str) {
        g(iwg.a(ra2.LONG, str), Long.valueOf(j));
    }

    void y(long j);

    default void E(mt2 mt2Var, o42 o42Var) {
    }
}
