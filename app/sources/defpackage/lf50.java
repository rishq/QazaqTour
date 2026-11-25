package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lf50 {
    public static final lf50 b;
    public static final lf50 c;
    public final Throwable a;

    static {
        if (lx60.e) {
            c = null;
            b = null;
        } else {
            c = new lf50(null);
            b = new lf50(null);
        }
    }

    public lf50(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
