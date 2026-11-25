package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kh9 {
    public static final kh9 b = new kh9(0);
    public static final kh9 c = new kh9(1);
    public static final kh9 d = new kh9(2);
    public static final kh9 e = new kh9(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ kh9(byte b2) {
        this.a = b2;
    }

    public final boolean a(c98 c98Var) {
        switch (this.a) {
            case 0:
                return c98Var == c98.REMOTE;
            case 1:
                return false;
            case 2:
                return (c98Var == c98.DATA_DISK_CACHE || c98Var == c98.MEMORY_CACHE) ? false : true;
            default:
                return c98Var == c98.REMOTE;
        }
    }
}
