package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jz30 implements tz30 {
    public final zy30 a;
    public final xb4 b = new xb4(new byte[10], 10, (byte) 4);
    public int c = 0;
    public int d;
    public uh50 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public jz30(zy30 zy30Var) {
        this.a = zy30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [xb4] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [zy30] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v13, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.tz30
    public final void a(int i, rd50 rd50Var) {
        int i2;
        ?? r5;
        int i3;
        int i4;
        long jB;
        i150.c(this.e);
        int i5 = i & 1;
        ?? r3 = this.a;
        int i6 = -1;
        int i7 = 2;
        ?? r7 = 0;
        if (i5 != 0) {
            int i8 = this.c;
            if (i8 != 0 && i8 != 1) {
                if (i8 != 2) {
                    int i9 = this.j;
                    if (i9 != -1) {
                        uwm.T("PesReader", "Unexpected start indicator: expected " + i9 + " more bytes");
                    }
                    r3.b(rd50Var.c == 0);
                } else {
                    uwm.T("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i10 = i;
        while (rd50Var.n() > 0) {
            int i11 = this.c;
            if (i11 != 0) {
                ?? r10 = this.b;
                if (i11 != 1) {
                    if (i11 != i7) {
                        int iN = rd50Var.n();
                        int i12 = this.j;
                        ?? r11 = i12 == i6 ? r7 : iN - i12;
                        if (r11 > 0) {
                            iN -= r11;
                            rd50Var.i(rd50Var.b + iN);
                        }
                        r3.d(rd50Var);
                        int i13 = this.j;
                        if (i13 != i6) {
                            int i14 = i13 - iN;
                            this.j = i14;
                            if (i14 == 0) {
                                r3.b(r7);
                                this.c = 1;
                                this.d = r7;
                            }
                        }
                    } else {
                        if (b(rd50Var, r10.b, Math.min(10, this.i)) && b(rd50Var, null, this.i)) {
                            r10.I(r7);
                            if (this.f) {
                                r10.K(4);
                                long jV = r10.v(3);
                                r10.K(1);
                                int iV = r10.v(15) << 15;
                                r10.K(1);
                                long jV2 = r10.v(15);
                                r10.K(1);
                                if (!this.h && this.g) {
                                    r10.K(4);
                                    long jV3 = ((long) r10.v(3)) << 30;
                                    r10.K(1);
                                    int iV2 = r10.v(15) << 15;
                                    r10.K(1);
                                    long jV4 = r10.v(15);
                                    r10.K(1);
                                    this.e.b(jV3 | ((long) iV2) | jV4);
                                    this.h = true;
                                }
                                jB = this.e.b(jV2 | (jV << 30) | ((long) iV));
                            } else {
                                jB = -9223372036854775807L;
                            }
                            i10 |= true != this.k ? 0 : 4;
                            r3.h(i10, jB);
                            this.c = 3;
                            this.d = 0;
                            r7 = 0;
                            i6 = -1;
                            i7 = 2;
                        }
                    }
                    i2 = i6;
                    r5 = r7;
                    i3 = i7;
                } else {
                    ?? r6 = r7;
                    if (b(rd50Var, r10.b, 9)) {
                        r10.I(r6 == true ? 1 : 0);
                        int iV3 = r10.v(24);
                        if (iV3 != 1) {
                            n830.i(iV3, "Unexpected start code prefix: ", "PesReader");
                            this.j = -1;
                            i2 = -1;
                            i4 = 0;
                            i3 = 2;
                        } else {
                            r10.K(8);
                            int iV4 = r10.v(16);
                            r10.K(5);
                            this.k = r10.M();
                            i3 = 2;
                            r10.K(2);
                            this.f = r10.M();
                            this.g = r10.M();
                            r10.K(6);
                            int iV5 = r10.v(8);
                            this.i = iV5;
                            i2 = -1;
                            if (iV4 == 0) {
                                this.j = -1;
                            } else {
                                int i15 = (iV4 - 3) - iV5;
                                this.j = i15;
                                if (i15 < 0) {
                                    n830.i(i15, "Found negative packet payload size: ", "PesReader");
                                    this.j = -1;
                                }
                            }
                            i4 = 2;
                        }
                        this.c = i4;
                        r5 = 0;
                        this.d = 0;
                    } else {
                        i3 = 2;
                        i2 = -1;
                        r5 = r6;
                    }
                }
            } else {
                i2 = i6;
                r5 = r7;
                i3 = i7;
                rd50Var.k(rd50Var.n());
            }
            i7 = i3;
            r7 = r5;
            i6 = i2;
        }
    }

    public final boolean b(rd50 rd50Var, byte[] bArr, int i) {
        int iMin = Math.min(rd50Var.n(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            rd50Var.k(iMin);
        } else {
            rd50Var.f(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    @Override // defpackage.tz30
    public final void e(uh50 uh50Var, es30 es30Var, a010 a010Var) {
        this.e = uh50Var;
        this.a.i(es30Var, a010Var);
    }

    @Override // defpackage.tz30
    public final void i() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }
}
