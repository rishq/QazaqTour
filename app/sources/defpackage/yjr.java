package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.opentelemetry.api.trace.StatusCode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yjr implements vtw {
    public static final yjr b = new yjr(mt2.g);
    public final mt2 a;

    public yjr(mt2 mt2Var) {
        this.a = mt2Var;
    }

    @Override // defpackage.vtw
    public final mt2 a() {
        return this.a;
    }

    @Override // defpackage.vtw
    public final boolean c() {
        return false;
    }

    public final String toString() {
        return "PropagatedSpan{" + this.a + CoreConstants.CURLY_RIGHT;
    }

    @Override // defpackage.vtw
    public final vtw d(String str) {
        return this;
    }

    @Override // defpackage.vtw
    public final void y(long j) {
    }

    @Override // defpackage.vtw
    public final void C(double d, String str) {
    }

    @Override // defpackage.vtw
    public final vtw H(StatusCode statusCode, String str) {
        return this;
    }

    @Override // defpackage.vtw
    public final void J(String str, boolean z) {
    }

    @Override // defpackage.vtw
    public final vtw g(iwg iwgVar, Object obj) {
        return this;
    }

    @Override // defpackage.vtw
    public final void o(String str, String str2) {
    }

    @Override // defpackage.vtw
    public final void w(long j, String str) {
    }

    @Override // defpackage.vtw
    public final vtw n(String str, o42 o42Var, long j) {
        return this;
    }
}
