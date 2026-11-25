package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gm3 {
    public final /* synthetic */ byte b;
    public int c;

    public /* synthetic */ gm3(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    public static String c(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static String f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    public void b(int i) {
        this.c = i | this.c;
    }

    public boolean e(int i) {
        return (this.c & i) == i;
    }

    public String toString() {
        switch (this.b) {
            case 2:
                return c(this.c);
            case 3:
            default:
                return super.toString();
            case 4:
                return f(this.c);
        }
    }
}
