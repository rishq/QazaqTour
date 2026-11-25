package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r310 {
    public static final r310 i = new r310(new r310(null, 2047), 2012);
    public final boolean a;
    public final boolean b;
    public final r310 c;
    public final boolean d;
    public final r310 e;
    public final r310 f;
    public final boolean g;
    public final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ r310(r310 r310Var, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        r310 r310Var2 = (i2 & 32) != 0 ? null : r310Var;
        this(z, z2, r310Var2, true, r310Var2, r310Var2, (i2 & 512) == 0, (i2 & 1024) == 0);
    }

    public r310(boolean z, boolean z2, r310 r310Var, boolean z3, r310 r310Var2, r310 r310Var3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = r310Var;
        this.d = z3;
        this.e = r310Var2;
        this.f = r310Var3;
        this.g = z4;
        this.h = z5;
    }
}
