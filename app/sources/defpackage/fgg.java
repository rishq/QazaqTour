package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fgg {
    public static final fgg[] c;
    public static final fgg d;
    public final String a;
    public final byte b;

    static {
        fgg[] fggVarArr = new fgg[256];
        for (int i = 0; i < 256; i++) {
            fggVarArr[i] = new fgg((byte) i);
        }
        c = fggVarArr;
        d = fggVarArr[0];
    }

    public fgg(byte b) {
        char[] cArr = new char[2];
        tbo.a(b, cArr, 0);
        this.a = new String(cArr);
        this.b = b;
    }

    public final String toString() {
        return this.a;
    }
}
