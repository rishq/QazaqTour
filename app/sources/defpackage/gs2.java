package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gs2 {
    public String a;
    public int b;
    public int c;
    public boolean d;
    public byte e;

    public final hs2 a() {
        String str;
        if (this.e == 7 && (str = this.a) != null) {
            return new hs2(str, this.b, this.c, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" processName");
        }
        if ((this.e & 1) == 0) {
            sb.append(" pid");
        }
        if ((this.e & 2) == 0) {
            sb.append(" importance");
        }
        if ((this.e & 4) == 0) {
            sb.append(" defaultProcess");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }
}
