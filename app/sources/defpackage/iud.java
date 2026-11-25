package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iud extends t6t {
    public static final usk c;
    public final List a;
    public final List b;

    static {
        Pattern pattern = usk.e;
        c = eo1.s(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
    }

    public iud(ArrayList arrayList, ArrayList arrayList2) {
        this.a = ua20.x(arrayList);
        this.b = ua20.x(arrayList2);
    }

    public final long a(xm3 xm3Var, boolean z) throws EOFException {
        fm3 buffer;
        if (z) {
            buffer = new fm3();
        } else {
            xm3Var.getClass();
            buffer = xm3Var.getBuffer();
        }
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                buffer.H(38);
            }
            buffer.Y((String) list.get(i));
            buffer.H(61);
            buffer.Y((String) this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = buffer.c;
        buffer.a();
        return j;
    }

    @Override // defpackage.t6t
    public final long contentLength() {
        return a(null, true);
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) throws EOFException {
        a(xm3Var, false);
    }
}
