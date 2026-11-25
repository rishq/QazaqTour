package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tf1 implements Appendable {
    public final StringBuilder b;
    public final ArrayList c;
    public final ArrayList d;

    public tf1() {
        this.b = new StringBuilder(16);
        this.c = new ArrayList();
        this.d = new ArrayList();
        new ArrayList();
    }

    public final void a(nvw nvwVar, int i, int i2) {
        this.d.add(new sf1(nvwVar, i, i2, 8));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof vf1) {
            c((vf1) charSequence);
            return this;
        }
        this.b.append(charSequence);
        return this;
    }

    public final void b(aq10 aq10Var, int i, int i2) {
        this.d.add(new sf1(aq10Var, i, i2, 8));
    }

    public final void c(vf1 vf1Var) {
        StringBuilder sb = this.b;
        int length = sb.length();
        sb.append(vf1Var.c);
        List list = vf1Var.b;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                uf1 uf1Var = (uf1) list.get(i);
                this.d.add(new sf1(uf1Var.b + length, uf1Var.c + length, uf1Var.a, uf1Var.d));
            }
        }
    }

    public final void d(vf1 vf1Var, int i, int i2) {
        StringBuilder sb = this.b;
        int length = sb.length();
        sb.append((CharSequence) vf1Var.c, i, i2);
        List listA = wf1.a(vf1Var, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                uf1 uf1Var = (uf1) listA.get(i3);
                this.d.add(new sf1(uf1Var.b + length, uf1Var.c + length, uf1Var.a, uf1Var.d));
            }
        }
    }

    public final void e(String str) {
        this.b.append(str);
    }

    public final void f() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            hmg.c("Nothing to pop.");
        }
        ((sf1) arrayList.remove(arrayList.size() - 1)).c = this.b.length();
    }

    public final void g(int i) {
        ArrayList arrayList = this.c;
        if (i >= arrayList.size()) {
            hmg.c(i + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i) {
            f();
        }
    }

    public final int h(nvw nvwVar) {
        sf1 sf1Var = new sf1(nvwVar, this.b.length(), 0, 12);
        ArrayList arrayList = this.c;
        arrayList.add(sf1Var);
        this.d.add(sf1Var);
        return arrayList.size() - 1;
    }

    public final vf1 i() {
        StringBuilder sb = this.b;
        String string = sb.toString();
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((sf1) arrayList.get(i)).a(sb.length()));
        }
        return new vf1(string, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof vf1) {
            d((vf1) charSequence, i, i2);
            return this;
        }
        this.b.append(charSequence, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.b.append(c);
        return this;
    }

    public tf1(vf1 vf1Var) {
        this();
        c(vf1Var);
    }
}
