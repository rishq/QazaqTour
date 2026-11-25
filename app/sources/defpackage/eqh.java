package defpackage;

import android.net.Uri;
import java.net.URLDecoder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eqh extends bl20 {
    public final spu c;
    public final f2w d;
    public final e6x e;
    public final m4w f;
    public final e1s g;

    public eqh(spu spuVar, e89 e89Var, f2w f2wVar) {
        e89Var.getClass();
        this.c = spuVar;
        this.d = f2wVar;
        this.e = al6.O(new fqh(e89.b(e89Var, false, false, false, false, 28), B6()));
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.f = m4wVarC;
        this.g = oo3.r(m4wVarC);
    }

    public final Uri B6() {
        spu spuVar = this.c;
        spuVar.getClass();
        String str = (String) spuVar.b.h("uri-key");
        if (str == null) {
            return null;
        }
        String strDecode = URLDecoder.decode(str, "UTF-8");
        strDecode.getClass();
        Uri uri = Uri.parse(strDecode);
        uri.getClass();
        return uri;
    }
}
