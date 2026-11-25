package defpackage;

import java.util.Map;
import java.util.UUID;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j92 extends k92 {
    public final String b;
    public final l92 c;
    public final Map d;

    public j92(String str, String str2, ha haVar) {
        l92 l92Var;
        super(str);
        this.b = str2;
        if (!((Boolean) haVar.invoke()).booleanValue()) {
            l92Var = l92.OVER_MAX_ATTACHMENTS;
        } else if (str2.length() == 0) {
            l92Var = l92.UNKNOWN;
        } else {
            try {
                UUID.fromString(str);
                l92Var = null;
            } catch (IllegalArgumentException unused) {
                l92Var = l92.UNKNOWN;
            }
        }
        this.c = l92Var;
        this.d = sjk.i(k92.a(str, l92Var), new Pair("emb.attachment_url", this.b));
    }

    @Override // defpackage.k92
    public final Map b() {
        return this.d;
    }

    @Override // defpackage.k92
    public final l92 c() {
        return this.c;
    }
}
