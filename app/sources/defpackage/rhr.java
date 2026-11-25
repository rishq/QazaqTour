package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rhr implements shr {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public rhr(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override // defpackage.shr
    public final int a() {
        return this.b;
    }

    @Override // defpackage.shr
    public final int b(int i) {
        return ((i - 1) * this.c) + (this.a * i) + this.d;
    }

    @Override // defpackage.shr
    public final int c(int i) {
        return this.b;
    }

    @Override // defpackage.shr
    public final int d() {
        return this.a;
    }
}
