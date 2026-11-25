package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class yms extends a1 {
    public static final yms d;

    static {
        dnh dnhVar = dnh.g;
        dnhVar.getClass();
        p6h p6hVar = o6h.d;
        dnh dnhVar2 = p6hVar.b;
        z5t z5tVar = (dnhVar2 == null || dnhVar2.e - dnhVar.e > 0) ? p6hVar.a : p6hVar.c;
        z5tVar.getClass();
        d = new yms(new dyg(new zah(z5tVar, z5tVar == z5t.WARN ? null : z5tVar), new c1(dnhVar, (byte) 14)));
    }

    @Override // defpackage.a1
    public final Iterable a(Object obj, boolean z) {
        ((Annotation) obj).getClass();
        throw new zo6("Should not be called because kotlin-reflect doesn't support JSR-305 annotations.");
    }

    @Override // defpackage.a1
    public final evd d(Object obj) {
        Annotation annotation = (Annotation) obj;
        annotation.getClass();
        String strT = vbh.A(annotation).t();
        if (strT != null) {
            return new evd(strT);
        }
        return null;
    }

    @Override // defpackage.a1
    public final Object e(Object obj) {
        Annotation annotation = (Annotation) obj;
        annotation.getClass();
        return vbh.A(annotation);
    }

    @Override // defpackage.a1
    public final Iterable f(Object obj) {
        ((Annotation) obj).getClass();
        return y9a.b;
    }

    @Override // defpackage.a1
    public final boolean h() {
        return true;
    }
}
