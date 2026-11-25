package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class snj {
    public int[] a;
    public int b;
    public float[] c;

    public snj(int[] iArr) {
        this.a = iArr;
        if (iArr.length == 0) {
            k530.o("Empty array can't be reduced.");
            throw null;
        }
        int i = iArr[0];
        int i2 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                i *= iArr[i2];
                if (i2 == length) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.b = i;
        this.c = new float[i];
    }
}
