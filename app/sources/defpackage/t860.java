package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t860 implements thy, c660 {
    public static final t860 d;
    public static final t860 e;
    public static final t860 f;
    public final /* synthetic */ byte b;
    public final String c;

    static {
        byte b = 0;
        d = new t860("TINK", b);
        e = new t860("CRUNCHY", b);
        f = new t860("NO_PREFIX", b);
    }

    public /* synthetic */ t860(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(rr4.l("text_", this.c));
    }

    @Override // defpackage.thy
    public String getName() {
        return "LengthAndDifficultyText";
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        g470.A.g.h(this.c, th);
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
    }
}
