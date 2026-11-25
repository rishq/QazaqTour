package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ua2 implements Iterator {
    public final /* synthetic */ byte b;
    public int c = 0;
    public final /* synthetic */ Iterable d;

    public /* synthetic */ ua2(Iterable iterable, byte b) {
        this.b = b;
        this.d = iterable;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Iterable iterable = this.d;
        switch (b) {
            case 0:
                ob2 ob2Var = (ob2) iterable;
                while (true) {
                    int i = this.c;
                    if (i < ob2Var.b && ob2.t(ob2Var.c[i])) {
                        this.c++;
                    }
                }
                return this.c < ob2Var.b;
            default:
                nl60 nl60Var = (nl60) iterable;
                return this.c < nl60Var.b.size() || nl60Var.c.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Iterable iterable = this.d;
        switch (b) {
            case 0:
                ob2 ob2Var = (ob2) iterable;
                String[] strArr = ob2Var.c;
                int i = this.c;
                ja2 ja2Var = new ja2(strArr[i], (String) ob2Var.d[i], ob2Var);
                this.c++;
                return ja2Var;
            default:
                int i2 = this.c;
                nl60 nl60Var = (nl60) iterable;
                ArrayList arrayList = nl60Var.b;
                if (i2 >= arrayList.size()) {
                    arrayList.add(nl60Var.c.next());
                    return next();
                }
                int i3 = this.c;
                this.c = i3 + 1;
                return arrayList.get(i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                ob2 ob2Var = (ob2) this.d;
                int i = this.c - 1;
                this.c = i;
                ob2Var.x(i);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
