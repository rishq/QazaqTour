package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vgv {
    public static final bx9 a = new bx9(new a8j(HttpConstants.CR), (byte) 0);

    public static final boolean a(tgv tgvVar, long j) {
        qgl qglVarA = ((ugv) tgvVar).a();
        if (qglVarA != null) {
            return qglVarA.b(j);
        }
        return false;
    }
}
