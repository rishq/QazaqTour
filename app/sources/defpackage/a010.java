package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a010 {
    public final String a;
    public final int b;
    public final short c;
    public int d;
    public String e;

    /* JADX WARN: Multi-variable type inference failed */
    public a010(int i, int i2, byte b, int i3) {
        switch (b) {
            case 1:
                this.a = i != Integer.MIN_VALUE ? rr4.h(i, "/") : "";
                this.b = i2;
                this.c = i3;
                this.d = Level.ALL_INT;
                this.e = "";
                break;
            default:
                this.a = i != Integer.MIN_VALUE ? rr4.h(i, "/") : "";
                this.b = i2;
                this.c = i3;
                this.d = Level.ALL_INT;
                this.e = "";
                break;
        }
    }

    public void a() {
        int i = this.d;
        this.d = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.e = this.a + this.d;
    }

    public void b() {
        if (this.d != Integer.MIN_VALUE) {
            return;
        }
        k530.f("generateNewId() must be called before retrieving ids.");
    }

    public void c() {
        int i = this.d;
        int i2 = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.d = i2;
        this.e = fbu.f(i2, this.a);
    }

    public void d() {
        if (this.d != Integer.MIN_VALUE) {
            return;
        }
        k530.f("generateNewId() must be called before retrieving ids.");
    }

    public a010(int i, int i2) {
        this(Level.ALL_INT, i, (byte) 0, i2);
    }
}
