package defpackage;

import ch.qos.logback.core.util.FileSize;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i92 extends k92 {
    public final byte[] b;
    public final l92 c;
    public final Map d;

    /* JADX WARN: Illegal instructions before constructor call */
    public i92(byte[] bArr, ha haVar) {
        String strF = rr4.f();
        super(strF);
        this.b = bArr;
        long length = bArr.length;
        l92 l92Var = !((Boolean) haVar.invoke()).booleanValue() ? l92.OVER_MAX_ATTACHMENTS : length > FileSize.MB_COEFFICIENT ? l92.ATTACHMENT_TOO_LARGE : null;
        this.c = l92Var;
        this.d = sjk.i(k92.a(strF, l92Var), new Pair("emb.attachment_size", String.valueOf(length)));
    }

    @Override // defpackage.k92
    public final Map b() {
        return this.d;
    }

    @Override // defpackage.k92
    public final l92 c() {
        return this.c;
    }

    public final byte[] f() {
        return this.b;
    }

    public final boolean g() {
        return this.c == null;
    }
}
