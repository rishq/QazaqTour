package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h42 implements i42 {
    public final /* synthetic */ byte b;

    public /* synthetic */ h42(byte b) {
        this.b = b;
    }

    @Override // defpackage.i42
    public final void f(j39 j39Var, int i, int[] iArr, huh huhVar, int[] iArr2) {
        int i2 = 0;
        switch (this.b) {
            case 0:
                if (huhVar == huh.Ltr) {
                    int i3 = 0;
                    for (int i4 : iArr) {
                        i3 += i4;
                    }
                    int length = iArr.length;
                    int i5 = i - i3;
                    int i6 = 0;
                    while (i2 < length) {
                        int i7 = iArr[i2];
                        iArr2[i6] = i5;
                        i5 += i7;
                        i2++;
                        i6++;
                    }
                } else {
                    for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                        int i8 = iArr[length2];
                        iArr2[length2] = i2;
                        i2 += i8;
                    }
                }
                break;
            default:
                if (huhVar == huh.Ltr) {
                    int length3 = iArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i2 < length3) {
                        int i11 = iArr[i2];
                        iArr2[i9] = i10;
                        i10 += i11;
                        i2++;
                        i9++;
                    }
                } else {
                    int length4 = iArr.length;
                    int i12 = 0;
                    while (i2 < length4) {
                        i12 += iArr[i2];
                        i2++;
                    }
                    int i13 = i - i12;
                    for (int length5 = iArr.length - 1; -1 < length5; length5--) {
                        int i14 = iArr[length5];
                        iArr2[length5] = i13;
                        i13 += i14;
                    }
                }
                break;
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
