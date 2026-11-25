package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vz60 {
    public final r670 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final vs40 i;

    public vz60(r670 r670Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, vs40 vs40Var) {
        this.a = r670Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = vs40Var;
    }

    public final vzi a() {
        return new vzi(this.g, this.e, this.f, this.c == 1, this.h);
    }
}
