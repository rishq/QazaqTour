package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iug {
    public static final igl a = new igl(0);

    public static final igl a() {
        return a;
    }

    public static final igl b(int... iArr) {
        igl iglVar = new igl(iArr.length);
        int i = iglVar.b;
        if (i < 0) {
            wg3.m("");
            return null;
        }
        if (iArr.length == 0) {
            return iglVar;
        }
        iglVar.d(iArr.length + i);
        int[] iArr2 = iglVar.a;
        int i2 = iglVar.b;
        if (i != i2) {
            t52.f(iArr2, iArr.length + i, i, iArr2, i2);
        }
        t52.i(iArr, i, 0, iArr2, 12);
        iglVar.b += iArr.length;
        return iglVar;
    }

    public static final igl c(int i) {
        igl iglVar = new igl(1);
        iglVar.b(i);
        return iglVar;
    }
}
