package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x82 implements yqw {
    public final /* synthetic */ byte b;
    public int c;
    public long d;
    public int e;

    public x82(int i, int i2, long j) {
        this.b = (byte) 0;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public String toString() {
        switch (this.b) {
            case 0:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                sb.append(va20.b0(this.c));
                sb.append(", size=");
                sb.append(this.d);
                sb.append(", minHeaderSize=");
                return d6e.q(sb, "}", this.e);
            default:
                return super.toString();
        }
    }
}
