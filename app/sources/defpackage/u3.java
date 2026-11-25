package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u3 extends v3 implements RandomAccess {
    public final /* synthetic */ byte c = 1;
    public int d;
    public int e;
    public final List f;

    public u3(v3 v3Var, int i, int i2) {
        this.f = v3Var;
        this.d = i;
        r3 r3Var = v3.b;
        int iD = v3Var.d();
        r3Var.getClass();
        r3.d(i, i2, iD);
        this.e = i2 - i;
    }

    @Override // defpackage.x1
    public final int d() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.e;
    }

    public void f(int i, int i2) {
        r3 r3Var = v3.b;
        int size = this.f.size();
        r3Var.getClass();
        r3.d(i, i2, size);
        this.d = i;
        this.e = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.c;
        List list = this.f;
        switch (b) {
            case 0:
                r3 r3Var = v3.b;
                int i2 = this.e;
                r3Var.getClass();
                r3.b(i, i2);
                return ((v3) list).get(this.d + i);
            default:
                r3 r3Var2 = v3.b;
                int i3 = this.e;
                r3Var2.getClass();
                r3.b(i, i3);
                return list.get(this.d + i);
        }
    }

    @Override // defpackage.v3, java.util.List
    public List subList(int i, int i2) {
        switch (this.c) {
            case 0:
                r3 r3Var = v3.b;
                int i3 = this.e;
                r3Var.getClass();
                r3.d(i, i2, i3);
                v3 v3Var = (v3) this.f;
                int i4 = this.d;
                return new u3(v3Var, i + i4, i4 + i2);
            default:
                return super.subList(i, i2);
        }
    }

    public u3(List list) {
        this.f = list;
    }
}
