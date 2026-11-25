package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dvm {
    public final ArrayList a;

    public dvm(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public synchronized rat a(Class cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            sat satVar = (sat) this.a.get(i);
            if (satVar.a.isAssignableFrom(cls)) {
                return satVar.b;
            }
        }
        return null;
    }

    public void b() {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).d();
        }
    }

    public void c(t7f t7fVar, int i, Object obj) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).c(t7fVar, i, obj);
        }
    }

    public void d(t7f t7fVar, int i, int i2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).h(t7fVar, i, i2);
        }
    }

    public void e(t7f t7fVar, int i, int i2, Object obj) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).b(t7fVar, i, i2, obj);
        }
    }

    public void f(d8v d8vVar, int i, int i2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).j(d8vVar, i, i2);
        }
    }

    public void g(d8v d8vVar, int i, int i2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((y7f) arrayList.get(size)).f(d8vVar, i, i2);
        }
    }
}
