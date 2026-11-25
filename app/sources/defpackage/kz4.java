package defpackage;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kz4 implements Iterator, efh {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public kz4(t2q t2qVar) {
        as00[] as00VarArr = new as00[8];
        for (int i = 0; i < 8; i++) {
            as00VarArr[i] = new ds00(this);
        }
        this.c = new u2q(t2qVar, as00VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Enumeration) obj).hasMoreElements();
            case 1:
                return ((u2q) obj).d;
            default:
                return ((s3) obj).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Enumeration) obj).nextElement();
            case 1:
                return (Map.Entry) ((u2q) obj).next();
            default:
                return ((s3) obj).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ((u2q) this.c).remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public kz4(Object[] objArr) {
        objArr.getClass();
        this.c = new s3(objArr);
    }

    public kz4(Enumeration enumeration) {
        this.c = enumeration;
    }
}
