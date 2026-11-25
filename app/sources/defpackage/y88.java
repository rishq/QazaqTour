package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y88 implements x88 {
    public Object b;

    public y88(Class cls, Class[] clsArr) {
        this.b = new j1i(cls, clsArr);
    }

    @Override // defpackage.x88
    public Object a() {
        return this.b;
    }

    public Method b(dgh dghVar) throws Throwable {
        dghVar.getClass();
        Object obj = this.b;
        if (obj instanceof Method) {
            return (Method) obj;
        }
        if (!(obj instanceof j1i)) {
            if (obj instanceof Throwable) {
                throw ((Throwable) obj);
            }
            k530.n(rr4.j(obj, "Unknown state "));
            return null;
        }
        try {
            j1i j1iVar = (j1i) obj;
            Method methodF = z7j.F(j1iVar.a, j1iVar.b);
            methodF.getClass();
            this.b = methodF;
        } catch (NoSuchMethodException unused) {
            this.b = new IOException("Failed to instrument ".concat(((j1i) obj).a.getSimpleName()));
        }
        return b(dghVar);
    }

    @Override // defpackage.x88
    public void c() {
    }
}
