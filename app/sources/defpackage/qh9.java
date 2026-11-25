package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qh9 {
    public final String a;
    public final long[] b;
    public final File[] c;
    public final File[] d;
    public boolean e;
    public rc2 f;
    public final /* synthetic */ xh9 g;

    public qh9(xh9 xh9Var, String str) {
        this.g = xh9Var;
        this.a = str;
        int i = xh9Var.h;
        File file = xh9Var.b;
        this.b = new long[i];
        this.c = new File[i];
        this.d = new File[i];
        StringBuilder sbT = d6e.t(str, CoreConstants.DOT);
        int length = sbT.length();
        for (int i2 = 0; i2 < i; i2++) {
            sbT.append(i2);
            this.c[i2] = new File(file, sbT.toString());
            sbT.append(DiskFileUpload.postfix);
            this.d[i2] = new File(file, sbT.toString());
            sbT.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
