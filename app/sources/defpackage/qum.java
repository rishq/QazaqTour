package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qum implements sg6 {
    public final skd a;
    public final ti00 b;

    public qum(skd skdVar, ti00 ti00Var) {
        ti00Var.getClass();
        this.a = skdVar;
        this.b = ti00Var;
    }

    @Override // defpackage.sg6
    public final qgn a() {
        return cn1.j(new cgu(new ibd(this, null, HttpConstants.CR)), h.b);
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        return he5.b;
    }

    @Override // defpackage.sg6
    public final ycd c() {
        return w9a.b;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        return whn.b;
    }
}
