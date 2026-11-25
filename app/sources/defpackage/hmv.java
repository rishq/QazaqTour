package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hmv implements Iterator, efh {
    public final /* synthetic */ byte b;
    public int c;
    public final Object d;

    public hmv(vra vraVar) {
        this.b = (byte) 0;
        this.d = vraVar;
        this.c = vraVar.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                return this.c > 0;
            case 1:
                return this.c < ((byte[]) obj).length;
            case 2:
                return this.c < ((int[]) obj).length;
            case 3:
                return this.c < ((long[]) obj).length;
            default:
                return this.c < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                vra vraVar = (vra) obj;
                int i = vraVar.c;
                int i2 = this.c;
                this.c = i2 - 1;
                return vraVar.e[i - i2];
            case 1:
                int i3 = this.c;
                byte[] bArr = (byte[]) obj;
                if (i3 < bArr.length) {
                    this.c = i3 + 1;
                    return new v510(bArr[i3]);
                }
                wg3.r(String.valueOf(i3));
                return null;
            case 2:
                int i4 = this.c;
                int[] iArr = (int[]) obj;
                if (i4 < iArr.length) {
                    this.c = i4 + 1;
                    return new f610(iArr[i4]);
                }
                wg3.r(String.valueOf(i4));
                return null;
            case 3:
                int i5 = this.c;
                long[] jArr = (long[]) obj;
                if (i5 < jArr.length) {
                    this.c = i5 + 1;
                    return new l610(jArr[i5]);
                }
                wg3.r(String.valueOf(i5));
                return null;
            default:
                int i6 = this.c;
                short[] sArr = (short[]) obj;
                if (i6 < sArr.length) {
                    this.c = i6 + 1;
                    return new u610(sArr[i6]);
                }
                wg3.r(String.valueOf(i6));
                return null;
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
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ hmv(Object obj, byte b) {
        this.b = b;
        this.d = obj;
    }
}
