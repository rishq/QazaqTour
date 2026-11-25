package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum kta {
    L(1),
    M(0),
    Q(3),
    H(2);

    public static final kta[] c;
    public final byte b;

    static {
        kta ktaVar = L;
        kta ktaVar2 = M;
        kta ktaVar3 = Q;
        c = new kta[]{ktaVar2, ktaVar, H, ktaVar3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    kta(int i) {
        this.b = i;
    }

    public static kta forBits(int i) {
        if (i >= 0 && i < 4) {
            return c[i];
        }
        qfu.e();
        return null;
    }

    public int getBits() {
        return this.b;
    }
}
