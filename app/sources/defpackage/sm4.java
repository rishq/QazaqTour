package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sm4 {
    public final /* synthetic */ byte a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public sm4(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
                this.e = iHighestOneBit - 1;
                this.b = new int[iHighestOneBit];
                break;
            default:
                this.e = 7;
                this.b = new int[8];
                break;
        }
    }

    public final void a(int i) {
        switch (this.a) {
            case 0:
                int[] iArr = this.b;
                int i2 = this.d;
                iArr[i2] = i;
                int i3 = this.e & (i2 + 1);
                this.d = i3;
                int i4 = this.c;
                if (i3 == i4) {
                    int length = iArr.length;
                    int i5 = length - i4;
                    int i6 = length << 1;
                    int[] iArr2 = new int[i6];
                    System.arraycopy(iArr, i4, iArr2, 0, i5);
                    System.arraycopy(this.b, 0, iArr2, i5, this.c);
                    this.b = iArr2;
                    this.c = 0;
                    this.d = length;
                    this.e = i6 - 1;
                }
                break;
            default:
                int[] iArr3 = this.b;
                int i7 = this.d;
                iArr3[i7] = i;
                int i8 = this.e & (i7 + 1);
                this.d = i8;
                int i9 = this.c;
                if (i8 == i9) {
                    int length2 = iArr3.length;
                    int i10 = length2 - i9;
                    int i11 = length2 << 1;
                    if (i11 < 0) {
                        k530.m("Max array capacity exceeded");
                    } else {
                        int[] iArr4 = new int[i11];
                        t52.f(iArr3, 0, i9, iArr4, length2);
                        t52.f(this.b, i10, 0, iArr4, this.c);
                        this.b = iArr4;
                        this.c = 0;
                        this.d = length2;
                        this.e = i11 - 1;
                    }
                }
                break;
        }
    }
}
