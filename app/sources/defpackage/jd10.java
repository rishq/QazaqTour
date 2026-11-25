package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum jd10 {
    UBYTE(oie.x("kotlin/UByte", false)),
    USHORT(oie.x("kotlin/UShort", false)),
    UINT(oie.x("kotlin/UInt", false)),
    ULONG(oie.x("kotlin/ULong", false));

    public final jn4 b;
    public final ckl c;
    public final jn4 d;

    jd10(jn4 jn4Var) {
        this.b = jn4Var;
        ckl cklVarF = jn4Var.f();
        this.c = cklVarF;
        this.d = new jn4(jn4Var.a, ckl.e(cklVarF.b() + "Array"));
    }

    public final jn4 getArrayClassId() {
        return this.d;
    }

    public final jn4 getClassId() {
        return this.b;
    }

    public final ckl getTypeName() {
        return this.c;
    }
}
