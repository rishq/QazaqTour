package defpackage;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g84 extends p14 {
    public final /* synthetic */ byte a;
    public final Object b;

    public g84(no20 no20Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(no20Var);
    }

    @Override // defpackage.p14
    public void b(int i, b24 b24Var) {
        switch (this.a) {
            case 1:
                r2l r2lVar = (r2l) this.b;
                synchronized (r2lVar.b) {
                    try {
                        if (r2lVar.f) {
                            return;
                        }
                        r2lVar.j.put(b24Var.b(), new c24(b24Var));
                        r2lVar.i();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 2:
                no20 no20Var = (no20) ((WeakReference) this.b).get();
                if (no20Var != null) {
                    Iterator it = no20Var.b.iterator();
                    while (it.hasNext()) {
                        gqv gqvVar = ((iq10) it.next()).o;
                        Iterator it2 = gqvVar.g.e.iterator();
                        while (it2.hasNext()) {
                            ((p14) it2.next()).b(i, new el30(b24Var, gqvVar.g.g, -1L));
                        }
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.p14
    public void d(int i) {
        switch (this.a) {
            case 0:
                ((dif) doj.D()).execute(new a7(this, (byte) 23));
                break;
        }
    }

    public /* synthetic */ g84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
