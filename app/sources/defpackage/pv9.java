package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pv9 implements f0a, zy30 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public pv9(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.f = new rd50(10);
                this.c = -9223372036854775807L;
                break;
            default:
                this.f = new lop(10);
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.f0a
    public void a(lop lopVar) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (lopVar.a() == 0) {
                            z2 = false;
                        } else {
                            if (lopVar.z() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (lopVar.a() == 0) {
                            z = false;
                        } else {
                            if (lopVar.z() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = lopVar.b;
                    int iA = lopVar.a();
                    for (jbz jbzVar : (jbz[]) this.g) {
                        lopVar.M(i);
                        jbzVar.g(iA, lopVar);
                    }
                    this.e += iA;
                }
                break;
            default:
                lop lopVar2 = (lop) this.f;
                ((jbz) this.g).getClass();
                if (this.b) {
                    int iA2 = lopVar.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iA2, 10 - i2);
                        System.arraycopy(lopVar.a, lopVar.b, lopVar2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            lopVar2.M(0);
                            if (73 == lopVar2.z() && 68 == lopVar2.z() && 51 == lopVar2.z()) {
                                lopVar2.N(3);
                                this.d = lopVar2.y() + 10;
                            } else {
                                sm30.I("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((jbz) this.g).g(iMin2, lopVar);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
        int i;
        switch (this.a) {
            case 3:
                if (this.b) {
                    i150.f(this.c != -9223372036854775807L);
                    for (xs30 xs30Var : (xs30[]) this.g) {
                        xs30Var.c(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                }
                break;
            default:
                i150.c((xs30) this.g);
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    i150.f(this.c != -9223372036854775807L);
                    ((xs30) this.g).c(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zy30
    public void c() {
        switch (this.a) {
            case 3:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.zy30
    public void d(rd50 rd50Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 3:
                if (this.b) {
                    if (this.d == 2) {
                        if (rd50Var.n() == 0) {
                            z2 = false;
                        } else {
                            if (rd50Var.t() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (rd50Var.n() == 0) {
                            z = false;
                        } else {
                            if (rd50Var.t() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = rd50Var.b;
                    int iN = rd50Var.n();
                    for (xs30 xs30Var : (xs30[]) this.g) {
                        rd50Var.j(i);
                        xs30Var.b(iN, rd50Var);
                    }
                    this.e += iN;
                }
                break;
            default:
                rd50 rd50Var2 = (rd50) this.f;
                i150.c((xs30) this.g);
                if (this.b) {
                    int iN2 = rd50Var.n();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iN2, 10 - i2);
                        System.arraycopy(rd50Var.a, rd50Var.b, rd50Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            rd50Var2.j(0);
                            if (rd50Var2.t() == 73 && rd50Var2.t() == 68 && rd50Var2.t() == 51) {
                                rd50Var2.k(3);
                                this.d = rd50Var2.s() + 10;
                            } else {
                                uwm.T("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iN2, this.d - this.e);
                    ((xs30) this.g).b(iMin2, rd50Var);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f0a
    public void e() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        switch (this.a) {
            case 0:
                jbz[] jbzVarArr = (jbz[]) this.g;
                for (int i = 0; i < jbzVarArr.length; i++) {
                    zz00 zz00Var = (zz00) ((List) this.f).get(i);
                    a010Var.a();
                    a010Var.b();
                    jbz jbzVarI = e7cVar.I(a010Var.d, 3);
                    nud nudVar = new nud();
                    a010Var.b();
                    nudVar.a = a010Var.e;
                    nudVar.n = b4l.n("video/mp2t");
                    nudVar.o = b4l.n("application/dvbsubs");
                    nudVar.r = Collections.singletonList(zz00Var.b);
                    nudVar.d = zz00Var.a;
                    yjx.s(nudVar, jbzVarI);
                    jbzVarArr[i] = jbzVarI;
                }
                break;
            default:
                a010Var.a();
                a010Var.b();
                jbz jbzVarI2 = e7cVar.I(a010Var.d, 5);
                this.g = jbzVarI2;
                nud nudVar2 = new nud();
                a010Var.b();
                nudVar2.a = a010Var.e;
                nudVar2.n = b4l.n("video/mp2t");
                nudVar2.o = b4l.n("application/id3");
                yjx.s(nudVar2, jbzVarI2);
                break;
        }
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        switch (this.a) {
            case 3:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        switch (this.a) {
            case 3:
                xs30[] xs30VarArr = (xs30[]) this.g;
                for (int i = 0; i < xs30VarArr.length; i++) {
                    qz30 qz30Var = (qz30) ((List) this.f).get(i);
                    a010Var.c();
                    a010Var.d();
                    xs30 xs30VarV = es30Var.v(a010Var.d, 3);
                    r570 r570Var = new r570();
                    a010Var.d();
                    r570Var.a = a010Var.e;
                    r570Var.a("video/mp2t");
                    r570Var.c("application/dvbsubs");
                    r570Var.o = Collections.singletonList(qz30Var.b);
                    r570Var.d = qz30Var.a;
                    xs30VarV.f(new r670(r570Var));
                    xs30VarArr[i] = xs30VarV;
                }
                break;
            default:
                a010Var.c();
                a010Var.d();
                xs30 xs30VarV2 = es30Var.v(a010Var.d, 5);
                this.g = xs30VarV2;
                r570 r570Var2 = new r570();
                a010Var.d();
                r570Var2.a = a010Var.e;
                r570Var2.a("video/mp2t");
                r570Var2.c("application/id3");
                xs30VarV2.f(new r670(r570Var2));
                break;
        }
    }

    @Override // defpackage.f0a
    public void j() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    ln1.F(this.c != -9223372036854775807L);
                    for (jbz jbzVar : (jbz[]) this.g) {
                        jbzVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                }
                break;
            default:
                ((jbz) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    ln1.F(this.c != -9223372036854775807L);
                    ((jbz) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        switch (this.a) {
            case 0:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    public pv9(List list, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.f = list;
                this.g = new xs30[list.size()];
                this.c = -9223372036854775807L;
                break;
            default:
                this.f = list;
                this.g = new jbz[list.size()];
                this.c = -9223372036854775807L;
                break;
        }
    }

    public pv9(boolean z, f7i f7iVar, long j, lbr lbrVar, int i, int i2) {
        this.a = (byte) 2;
        f7iVar.getClass();
        lbrVar.getClass();
        this.b = z;
        this.f = f7iVar;
        this.c = j;
        this.g = lbrVar;
        this.d = i;
        this.e = i2;
    }
}
