package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i960 implements a350 {
    public static final i960 d;
    public static final i960 e;
    public static final i960 f;
    public static final i960 g;
    public static final i960 h;
    public static final i960 i;
    public static i960 j;
    public final /* synthetic */ byte b;
    public String c;

    static {
        byte b = 0;
        d = new i960("ASSUME_AES_GCM", b);
        e = new i960("ASSUME_XCHACHA20POLY1305", b);
        f = new i960("ASSUME_CHACHA20POLY1305", b);
        g = new i960("ASSUME_AES_CTR_HMAC", b);
        h = new i960("ASSUME_AES_EAX", b);
        i = new i960("ASSUME_AES_GCM_SIV", b);
    }

    public /* synthetic */ i960(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((b450) obj).t(this.c);
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ i960() {
        this.b = (byte) 1;
    }
}
