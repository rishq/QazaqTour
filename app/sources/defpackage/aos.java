package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class aos extends pns implements c5h {
    public final yns a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;

    public aos(yns ynsVar, Annotation[] annotationArr, String str, boolean z) {
        annotationArr.getClass();
        this.a = ynsVar;
        this.b = annotationArr;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.c5h
    public final ans a(evd evdVar) {
        evdVar.getClass();
        return b3j.x(this.b, evdVar);
    }

    public final ckl b() {
        String str = this.c;
        if (str != null) {
            return ckl.d(str);
        }
        return null;
    }

    public final yns c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return b3j.z(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(aos.class.getName());
        sb.append(": ");
        sb.append(this.d ? "vararg " : "");
        sb.append(b());
        sb.append(": ");
        sb.append(this.a);
        return sb.toString();
    }
}
