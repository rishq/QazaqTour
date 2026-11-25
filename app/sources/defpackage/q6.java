package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q6 implements f0a {
    public final /* synthetic */ byte a;
    public final xb4 b;
    public final lop c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public jbz h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public a m;
    public int n;
    public long o;

    public q6(byte b, int i, String str, String str2) {
        this.a = b;
        switch (b) {
            case 1:
                xb4 xb4Var = new xb4(new byte[16], 16, (byte) 1);
                this.b = xb4Var;
                this.c = new lop(xb4Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                xb4 xb4Var2 = new xb4(new byte[128], 128, (byte) 1);
                this.b = xb4Var2;
                this.c = new lop(xb4Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0369  */
    /* JADX WARN: Code duplicated, block: B:186:0x0377  */
    /* JADX WARN: Code duplicated, block: B:188:0x037f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0395 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0397  */
    /* JADX WARN: Code duplicated, block: B:197:0x039c  */
    /* JADX WARN: Code duplicated, block: B:199:0x039f  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b1  */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13341. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.f0a
    public final void a(lop lopVar) {
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int iG;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        lopVar = lopVar;
        byte b2 = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        xb4 xb4Var = this.b;
        long j2 = -9223372036854775807L;
        byte b3 = 0;
        byte b4 = 1;
        byte b5 = 2;
        lop lopVar2 = this.c;
        int i19 = 16;
        switch (b2) {
            case 0:
                this.h.getClass();
                while (lopVar.a() > 0) {
                    byte b6 = this.i;
                    if (b6 == 0) {
                        while (true) {
                            if (lopVar.a() <= 0) {
                                b3 = 0;
                                b4 = 1;
                                b5 = 2;
                            } else if (this.k) {
                                int iZ = lopVar.z();
                                if (iZ == 119) {
                                    this.k = false;
                                    b4 = 1;
                                    this.i = (byte) 1;
                                    byte[] bArr = lopVar2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    b5 = 2;
                                    b3 = 0;
                                } else {
                                    this.k = iZ == 11;
                                }
                            } else {
                                this.k = lopVar.z() == 11;
                            }
                        }
                    } else if (b6 == b4) {
                        byte[] bArr2 = lopVar2.a;
                        int iMin = Math.min(lopVar.a(), 128 - this.j);
                        lopVar.k(bArr2, this.j, iMin);
                        int i20 = this.j + iMin;
                        this.j = i20;
                        if (i20 == 128) {
                            xb4Var.m(b3);
                            int[] iArr = ta20.g;
                            int[] iArr2 = ta20.e;
                            int iE = xb4Var.e();
                            xb4Var.o(40);
                            byte b7 = xb4Var.g(5) > 10 ? b4 : (byte) 0;
                            xb4Var.m(iE);
                            if (b7 != 0) {
                                xb4Var.o(i19);
                                int iG2 = xb4Var.g(b5);
                                if (iG2 == 0) {
                                    b = 0;
                                } else if (iG2 != b4) {
                                    b = iG2 != b5 ? (byte) -1 : b5;
                                } else {
                                    b = b4;
                                }
                                xb4Var.o(3);
                                iG = (xb4Var.g(11) + b4) * b5;
                                int iG3 = xb4Var.g(b5);
                                if (iG3 == 3) {
                                    i5 = ta20.f[xb4Var.g(b5)];
                                    i6 = 3;
                                    i7 = 6;
                                } else {
                                    int iG4 = xb4Var.g(b5);
                                    int i21 = ta20.d[iG4];
                                    i5 = iArr2[iG3];
                                    i6 = iG4;
                                    i7 = i21;
                                }
                                i4 = i7 * 256;
                                int i22 = (iG * i5) / (i7 * 32);
                                int iG5 = xb4Var.g(3);
                                boolean zF = xb4Var.f();
                                int i23 = iArr[iG5] + (zF ? 1 : 0);
                                xb4Var.o(10);
                                if (xb4Var.f()) {
                                    xb4Var.o(8);
                                }
                                if (iG5 == 0) {
                                    xb4Var.o(5);
                                    if (xb4Var.f()) {
                                        xb4Var.o(8);
                                    }
                                }
                                if (b == 1 && xb4Var.f()) {
                                    xb4Var.o(16);
                                }
                                if (xb4Var.f()) {
                                    if (iG5 > 2) {
                                        xb4Var.o(2);
                                    }
                                    if ((iG5 & 1) == 0 || iG5 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        xb4Var.o(6);
                                    }
                                    if ((iG5 & 4) != 0) {
                                        xb4Var.o(i13);
                                    }
                                    if (zF && xb4Var.f()) {
                                        xb4Var.o(5);
                                    }
                                    if (b == 0) {
                                        if (xb4Var.f()) {
                                            i14 = 6;
                                            xb4Var.o(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (iG5 == 0 && xb4Var.f()) {
                                            xb4Var.o(i14);
                                        }
                                        if (xb4Var.f()) {
                                            xb4Var.o(i14);
                                        }
                                        i8 = i23;
                                        int iG6 = xb4Var.g(2);
                                        if (iG6 == 1) {
                                            xb4Var.o(5);
                                        } else if (iG6 == 2) {
                                            xb4Var.o(12);
                                        } else {
                                            if (iG6 == 3) {
                                                int iG7 = xb4Var.g(5);
                                                if (xb4Var.f()) {
                                                    xb4Var.o(5);
                                                    if (xb4Var.f()) {
                                                        i16 = 4;
                                                        xb4Var.o(4);
                                                    } else {
                                                        i16 = 4;
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(i16);
                                                    }
                                                    if (xb4Var.f()) {
                                                        if (xb4Var.f()) {
                                                            xb4Var.o(i16);
                                                        }
                                                        if (xb4Var.f()) {
                                                            xb4Var.o(i16);
                                                        }
                                                    }
                                                }
                                                if (xb4Var.f()) {
                                                    xb4Var.o(5);
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(7);
                                                        if (xb4Var.f()) {
                                                            xb4Var.o(8);
                                                            i15 = 2;
                                                        } else {
                                                            i15 = 2;
                                                        }
                                                    } else {
                                                        i15 = 2;
                                                    }
                                                } else {
                                                    i15 = 2;
                                                }
                                                xb4Var.o((iG7 + i15) * 8);
                                                xb4Var.c();
                                            }
                                            if (iG5 < i15) {
                                                if (xb4Var.f()) {
                                                    xb4Var.o(14);
                                                }
                                                if (iG5 == 0 && xb4Var.f()) {
                                                    xb4Var.o(14);
                                                }
                                            }
                                            i9 = i6;
                                            if (xb4Var.f()) {
                                                if (i9 == 0) {
                                                    xb4Var.o(5);
                                                } else {
                                                    for (i17 = 0; i17 < i7; i17++) {
                                                        if (xb4Var.f()) {
                                                            xb4Var.o(5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i15 = 2;
                                        if (iG5 < i15) {
                                            if (xb4Var.f()) {
                                                xb4Var.o(14);
                                            }
                                            if (iG5 == 0) {
                                                xb4Var.o(14);
                                            }
                                        }
                                        i9 = i6;
                                        if (xb4Var.f()) {
                                            if (i9 == 0) {
                                                xb4Var.o(5);
                                            } else {
                                                while (i17 < i7) {
                                                    if (xb4Var.f()) {
                                                        xb4Var.o(5);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i8 = i23;
                                        i9 = i6;
                                    }
                                } else {
                                    i8 = i23;
                                    i9 = i6;
                                }
                                if (xb4Var.f()) {
                                    xb4Var.o(5);
                                    if (iG5 == 2) {
                                        xb4Var.o(4);
                                    }
                                    if (iG5 >= 6) {
                                        xb4Var.o(2);
                                    }
                                    if (xb4Var.f()) {
                                        i12 = 8;
                                        xb4Var.o(8);
                                    } else {
                                        i12 = 8;
                                    }
                                    if (iG5 == 0 && xb4Var.f()) {
                                        xb4Var.o(i12);
                                    }
                                    i10 = 3;
                                    if (iG3 < 3) {
                                        xb4Var.n();
                                    }
                                } else {
                                    i10 = 3;
                                }
                                if (b == 0 && i9 != i10) {
                                    xb4Var.n();
                                }
                                if (b == 2 && (i9 == i10 || xb4Var.f())) {
                                    i11 = 6;
                                    xb4Var.o(6);
                                } else {
                                    i11 = 6;
                                }
                                str = (xb4Var.f() && xb4Var.g(i11) == 1 && xb4Var.g(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i = i22;
                                i3 = i8;
                            } else {
                                xb4Var.o(32);
                                int iG8 = xb4Var.g(2);
                                String str4 = iG8 == 3 ? null : "audio/ac3";
                                int iG9 = xb4Var.g(6);
                                i = ta20.h[iG9 / 2] * 1000;
                                int iD = ta20.D(iG8, iG9);
                                xb4Var.o(8);
                                int iG10 = xb4Var.g(3);
                                if ((iG10 & 1) == 0 || iG10 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    xb4Var.o(2);
                                }
                                if ((iG10 & 4) != 0) {
                                    xb4Var.o(i2);
                                }
                                if (iG10 == i2) {
                                    xb4Var.o(i2);
                                }
                                int i24 = iG8 < 3 ? iArr2[iG8] : -1;
                                i3 = iArr[iG10] + (xb4Var.f() ? 1 : 0);
                                i4 = 1536;
                                str = str4;
                                iG = iD;
                                i5 = i24;
                            }
                            a aVar = this.m;
                            if (aVar == null || i3 != aVar.J || i5 != aVar.L || !Objects.equals(str, aVar.p)) {
                                nud nudVar = new nud();
                                nudVar.a = this.g;
                                nudVar.n = b4l.n(str3);
                                nudVar.o = b4l.n(str);
                                nudVar.I = i3;
                                nudVar.K = i5;
                                nudVar.d = str2;
                                nudVar.f = i18;
                                nudVar.j = i;
                                if ("audio/ac3".equals(str)) {
                                    nudVar.i = i;
                                }
                                a aVar2 = new a(nudVar);
                                this.m = aVar2;
                                this.h.d(aVar2);
                            }
                            this.n = iG;
                            this.l = (((long) i4) * 1000000) / ((long) this.m.L);
                            lopVar2.M(0);
                            this.h.g(128, lopVar2);
                            this.i = (byte) 2;
                            b5 = 2;
                            b3 = 0;
                            b4 = 1;
                        } else {
                            lopVar = lopVar;
                        }
                    } else if (b6 == b5) {
                        int iMin2 = Math.min(lopVar.a(), this.n - this.j);
                        this.h.g(iMin2, lopVar);
                        int i25 = this.j + iMin2;
                        this.j = i25;
                        if (i25 == this.n) {
                            ln1.F(this.o != -9223372036854775807L ? b4 : b3);
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = b3;
                        }
                    }
                    i19 = 16;
                }
                break;
            default:
                this.h.getClass();
                while (lopVar.a() > 0) {
                    byte b8 = this.i;
                    if (b8 == 0) {
                        j = j2;
                        while (lopVar.a() > 0) {
                            if (this.k) {
                                int iZ2 = lopVar.z();
                                this.k = iZ2 == 172;
                                if (iZ2 == 64 || iZ2 == 65) {
                                    Object[] objArr = iZ2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = lopVar2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = lopVar.z() == 172;
                            }
                        }
                    } else if (b8 == 1) {
                        j = j2;
                        byte[] bArr4 = lopVar2.a;
                        int iMin3 = Math.min(lopVar.a(), 16 - this.j);
                        lopVar.k(bArr4, this.j, iMin3);
                        int i26 = this.j + iMin3;
                        this.j = i26;
                        if (i26 == 16) {
                            xb4Var.m(0);
                            t6 t6VarN = gn1.N(xb4Var);
                            int i27 = t6VarN.a;
                            a aVar3 = this.m;
                            if (aVar3 == null || 2 != aVar3.J || i27 != aVar3.L || !"audio/ac4".equals(aVar3.p)) {
                                nud nudVar2 = new nud();
                                nudVar2.a = this.g;
                                nudVar2.n = b4l.n(str3);
                                nudVar2.o = b4l.n("audio/ac4");
                                nudVar2.I = 2;
                                nudVar2.K = i27;
                                nudVar2.d = str2;
                                nudVar2.f = i18;
                                a aVar4 = new a(nudVar2);
                                this.m = aVar4;
                                this.h.d(aVar4);
                            }
                            this.n = t6VarN.b;
                            this.l = (((long) t6VarN.c) * 1000000) / ((long) this.m.L);
                            lopVar2.M(0);
                            this.h.g(16, lopVar2);
                            this.i = (byte) 2;
                        }
                    } else if (b8 == 2) {
                        int iMin4 = Math.min(lopVar.a(), this.n - this.j);
                        this.h.g(iMin4, lopVar);
                        int i28 = this.j + iMin4;
                        this.j = i28;
                        if (i28 == this.n) {
                            ln1.F(this.o != j2);
                            j = j2;
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = (byte) 0;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    @Override // defpackage.f0a
    public final void e() {
        switch (this.a) {
            case 0:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
            default:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.f0a
    public final void g(e7c e7cVar, a010 a010Var) {
        switch (this.a) {
            case 0:
                a010Var.a();
                a010Var.b();
                this.g = a010Var.e;
                a010Var.b();
                this.h = e7cVar.I(a010Var.d, 1);
                break;
            default:
                a010Var.a();
                a010Var.b();
                this.g = a010Var.e;
                a010Var.b();
                this.h = e7cVar.I(a010Var.d, 1);
                break;
        }
    }

    @Override // defpackage.f0a
    public final void k(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q6(String str) {
        this((byte) 0, 0, null, str);
        this.a = (byte) 0;
    }
}
