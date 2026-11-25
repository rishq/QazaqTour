package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hdh extends yhe {
    public static final hdh k;
    public static final bdh l = new bdh((byte) 2);
    public final as3 b;
    public int c;
    public ddh d;
    public fdh e;
    public fdh f;
    public fdh g;
    public fdh h;
    public byte i;
    public int j;

    static {
        hdh hdhVar = new hdh();
        k = hdhVar;
        hdhVar.d = ddh.h;
        fdh fdhVar = fdh.h;
        hdhVar.e = fdhVar;
        hdhVar.f = fdhVar;
        hdhVar.g = fdhVar;
        hdhVar.h = fdhVar;
    }

    public hdh(hs4 hs4Var, z5c z5cVar) {
        this.i = (byte) -1;
        this.j = -1;
        this.d = ddh.h;
        fdh fdhVar = fdh.h;
        this.e = fdhVar;
        this.f = fdhVar;
        this.g = fdhVar;
        this.h = fdhVar;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        edh edhVarI = null;
                        cdh cdhVarF = null;
                        edh edhVarI2 = null;
                        edh edhVarI3 = null;
                        edh edhVarI4 = null;
                        if (iN == 10) {
                            if ((this.c & 1) == 1) {
                                ddh ddhVar = this.d;
                                ddhVar.getClass();
                                cdhVarF = cdh.f();
                                cdhVarF.h(ddhVar);
                            }
                            ddh ddhVar2 = (ddh) hs4Var.g(ddh.i, z5cVar);
                            this.d = ddhVar2;
                            if (cdhVarF != null) {
                                cdhVarF.h(ddhVar2);
                                this.d = cdhVarF.g();
                            }
                            this.c |= 1;
                        } else if (iN == 18) {
                            if ((this.c & 2) == 2) {
                                fdh fdhVar2 = this.e;
                                fdhVar2.getClass();
                                edhVarI2 = fdh.i(fdhVar2);
                            }
                            fdh fdhVar3 = (fdh) hs4Var.g(fdh.i, z5cVar);
                            this.e = fdhVar3;
                            if (edhVarI2 != null) {
                                edhVarI2.g(fdhVar3);
                                this.e = edhVarI2.f();
                            }
                            this.c |= 2;
                        } else if (iN == 26) {
                            if ((this.c & 4) == 4) {
                                fdh fdhVar4 = this.f;
                                fdhVar4.getClass();
                                edhVarI3 = fdh.i(fdhVar4);
                            }
                            fdh fdhVar5 = (fdh) hs4Var.g(fdh.i, z5cVar);
                            this.f = fdhVar5;
                            if (edhVarI3 != null) {
                                edhVarI3.g(fdhVar5);
                                this.f = edhVarI3.f();
                            }
                            this.c |= 4;
                        } else if (iN == 34) {
                            if ((this.c & 8) == 8) {
                                fdh fdhVar6 = this.g;
                                fdhVar6.getClass();
                                edhVarI4 = fdh.i(fdhVar6);
                            }
                            fdh fdhVar7 = (fdh) hs4Var.g(fdh.i, z5cVar);
                            this.g = fdhVar7;
                            if (edhVarI4 != null) {
                                edhVarI4.g(fdhVar7);
                                this.g = edhVarI4.f();
                            }
                            this.c |= 8;
                        } else if (iN == 42) {
                            if ((this.c & 16) == 16) {
                                fdh fdhVar8 = this.h;
                                fdhVar8.getClass();
                                edhVarI = fdh.i(fdhVar8);
                            }
                            fdh fdhVar9 = (fdh) hs4Var.g(fdh.i, z5cVar);
                            this.h = fdhVar9;
                            if (edhVarI != null) {
                                edhVarI.g(fdhVar9);
                                this.h = edhVarI.f();
                            }
                            this.c |= 16;
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    e.b = this;
                    throw e;
                } catch (IOException e2) {
                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                    invalidProtocolBufferException.b = this;
                    throw invalidProtocolBufferException;
                }
            } catch (Throwable th) {
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.b = zr3Var.c();
                }
                throw th;
            }
        }
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.b = zr3Var.c();
        }
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.i;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.i = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.j;
        if (i != -1) {
            return i;
        }
        int iD = (this.c & 1) == 1 ? ps4.d(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            iD += ps4.d(2, this.e);
        }
        if ((this.c & 4) == 4) {
            iD += ps4.d(3, this.f);
        }
        if ((this.c & 8) == 8) {
            iD += ps4.d(4, this.g);
        }
        if ((this.c & 16) == 16) {
            iD += ps4.d(5, this.h);
        }
        int size = this.b.size() + iD;
        this.j = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return gdh.g();
    }

    @Override // defpackage.s4
    public final mhe e() {
        gdh gdhVarG = gdh.g();
        gdhVarG.h(this);
        return gdhVarG;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.q(1, this.d);
        }
        if ((this.c & 2) == 2) {
            ps4Var.q(2, this.e);
        }
        if ((this.c & 4) == 4) {
            ps4Var.q(3, this.f);
        }
        if ((this.c & 8) == 8) {
            ps4Var.q(4, this.g);
        }
        if ((this.c & 16) == 16) {
            ps4Var.q(5, this.h);
        }
        ps4Var.t(this.b);
    }

    public final boolean i() {
        return (this.c & 4) == 4;
    }

    public hdh() {
        this.i = (byte) -1;
        this.j = -1;
        this.b = as3.b;
    }

    public hdh(gdh gdhVar) {
        this.i = (byte) -1;
        this.j = -1;
        this.b = gdhVar.b;
    }
}
