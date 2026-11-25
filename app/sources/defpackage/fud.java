package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fud implements Comparable {
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public fud(String str, int i, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fud fudVar = (fud) obj;
        fudVar.getClass();
        int i = this.b - fudVar.b;
        return i == 0 ? this.c - fudVar.c : i;
    }
}
