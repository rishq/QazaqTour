package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qut {
    public double a = 0.0d;
    public double b = 0.0d;
    public int c = 0;

    public final void a(double d) {
        int i = this.c;
        if (i == 0) {
            this.a = d;
            this.b = 0.0d;
            this.c = 1;
            return;
        }
        double d2 = this.a;
        double d3 = ((((double) i) * d2) + d) / ((double) (i + 1));
        this.a = d3;
        int i2 = i + 1;
        this.c = i2;
        if (i2 < 2) {
            return;
        }
        this.b = (Math.pow(d - d3, 2.0d) + ((Math.pow(d2 - d3, 2.0d) * ((double) i)) + (this.b * ((double) (i - 1))))) / ((double) (this.c - 1));
    }
}
