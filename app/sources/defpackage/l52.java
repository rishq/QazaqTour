package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l52 extends i52 {
    public Object[] b = new Object[20];
    public int c = 0;

    @Override // defpackage.i52
    public final int d() {
        return this.c;
    }

    @Override // defpackage.i52
    public final void f(int i, Object obj) {
        obj.getClass();
        Object[] objArrCopyOf = this.b;
        if (objArrCopyOf.length <= i) {
            int length = objArrCopyOf.length;
            do {
                length *= 2;
            } while (length <= i);
            objArrCopyOf = Arrays.copyOf(this.b, length);
            this.b = objArrCopyOf;
        }
        if (objArrCopyOf[i] == null) {
            this.c++;
        }
        objArrCopyOf[i] = obj;
    }

    @Override // defpackage.i52
    public final Object get(int i) {
        return w52.C(i, this.b);
    }

    @Override // defpackage.i52, java.lang.Iterable
    public final Iterator iterator() {
        return new k52(this);
    }
}
