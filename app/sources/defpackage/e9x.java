package defpackage;

import io.opentelemetry.api.trace.StatusCode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface e9x {
    static nt2 a(StatusCode statusCode, String str) {
        if (str == null) {
            str = "";
        }
        nt2 nt2Var = nt2.c;
        if (str.isEmpty()) {
            int i = egg.a[statusCode.ordinal()];
            if (i == 1) {
                return nt2.d;
            }
            if (i == 2) {
                return nt2.c;
            }
            if (i == 3) {
                return nt2.e;
            }
        }
        return new nt2(statusCode, str);
    }
}
