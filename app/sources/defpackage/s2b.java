package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s2b {
    public boolean a;
    public int b;
    public boolean c;
    public int d;
    public Object e;

    public void a(int i) {
        this.a |= i > 0;
        this.b += i;
    }

    public void b(int i) {
        this.a = 1 == ((this.a ? 1 : 0) | i);
        this.b += i;
    }
}
