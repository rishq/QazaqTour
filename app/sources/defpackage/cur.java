package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cur {
    public static final cur d;
    public final /* synthetic */ byte a;
    public int b;
    public int c;

    static {
        int i = 0;
        d = new cur(i, i, (byte) 0);
    }

    public /* synthetic */ cur(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(cur.class.getSimpleName());
                sb.append("[position = ");
                sb.append(this.b);
                sb.append(", length = ");
                return d6e.q(sb, "]", this.c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ cur() {
        this.a = (byte) 2;
    }
}
