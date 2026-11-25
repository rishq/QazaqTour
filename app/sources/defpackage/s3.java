package defpackage;

import java.util.Iterator;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class s3 implements Iterator, efh {
    public final /* synthetic */ byte b;
    public int c;
    public final Object d;

    public s3(Object[] objArr) {
        this.b = (byte) 1;
        objArr.getClass();
        this.d = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                return this.c < ((v3) obj).d();
            case 1:
                return this.c < ((Object[]) obj).length;
            case 2:
                return ((Iterator) obj).hasNext();
            default:
                return this.c < ((yvw) obj).d();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    ea20.f();
                    return null;
                }
                int i = this.c;
                this.c = i + 1;
                return ((v3) obj).get(i);
            case 1:
                try {
                    int i2 = this.c;
                    this.c = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.c--;
                    wg3.r(e.getMessage());
                    return null;
                }
            case 2:
                int i3 = this.c;
                this.c = i3 + 1;
                if (i3 >= 0) {
                    return new IndexedValue(i3, ((Iterator) obj).next());
                }
                iz4.p();
                throw null;
            default:
                int i4 = this.c;
                this.c = i4 + 1;
                return ((yvw) obj).e(i4);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ s3(Object obj, byte b) {
        this.b = b;
        this.d = obj;
    }

    public s3(Iterator it) {
        this.b = (byte) 2;
        it.getClass();
        this.d = it;
    }
}
