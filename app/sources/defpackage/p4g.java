package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p4g implements u6l {
    public static final xao b = xao.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    public final ykg a;

    public p4g(ykg ykgVar) {
        this.a = ykgVar;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        q0f q0fVar = (q0f) obj;
        n6l n6lVar = (n6l) this.a.c;
        o6l o6lVarA = o6l.a(q0fVar);
        Object objC = n6lVar.c(o6lVarA);
        ArrayDeque arrayDeque = o6l.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(o6lVarA);
        }
        q0f q0fVar2 = (q0f) objC;
        if (q0fVar2 == null) {
            n6lVar.i(o6l.a(q0fVar), q0fVar);
        } else {
            q0fVar = q0fVar2;
        }
        return new s6l(q0fVar, new o5g(q0fVar, ((Integer) bboVar.c(b)).intValue()));
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        return true;
    }
}
