package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qhr implements shr {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public qhr(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    @Override // defpackage.shr
    public final int a() {
        return this.b;
    }

    @Override // defpackage.shr
    public final int b(int i) {
        byte b = this.e;
        if (i >= b) {
            i = b;
        }
        return ((i - 1) * this.c) + (this.a * i) + this.d;
    }

    @Override // defpackage.shr
    public final int c(int i) {
        byte b = this.e;
        int i2 = (i % b) + (i / b);
        return ((i2 - 1) * this.c) + (this.b * i2);
    }

    @Override // defpackage.shr
    public final int d() {
        return this.a;
    }
}
