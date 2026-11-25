package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qlr extends yhe {
    public static final qlr k;
    public static final glr l = new glr((byte) 1);
    public final as3 b;
    public int c;
    public olr d;
    public List e;
    public vlr f;
    public plr g;
    public nlr h;
    public byte i;
    public int j;

    static {
        qlr qlrVar = new qlr();
        k = qlrVar;
        qlrVar.d = olr.RETURNS_CONSTANT;
        qlrVar.e = Collections.EMPTY_LIST;
        qlrVar.f = vlr.m;
        qlrVar.g = plr.AT_MOST_ONCE;
        qlrVar.h = nlr.CONCLUSION_CONDITION;
    }

    public qlr(hs4 hs4Var, z5c z5cVar) {
        tlr tlrVarG;
        this.i = (byte) -1;
        this.j = -1;
        this.d = olr.RETURNS_CONSTANT;
        this.e = Collections.EMPTY_LIST;
        this.f = vlr.m;
        this.g = plr.AT_MOST_ONCE;
        this.h = nlr.CONCLUSION_CONDITION;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            int iK = hs4Var.k();
                            olr olrVarValueOf = olr.valueOf(iK);
                            if (olrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 1;
                                this.d = olrVarValueOf;
                            }
                        } else if (iN == 18) {
                            if ((c & 2) != 2) {
                                this.e = new ArrayList();
                                c = 2;
                            }
                            this.e.add(hs4Var.g(vlr.n, z5cVar));
                        } else if (iN == 26) {
                            if ((this.c & 2) == 2) {
                                vlr vlrVar = this.f;
                                vlrVar.getClass();
                                tlrVarG = tlr.g();
                                tlrVarG.h(vlrVar);
                            } else {
                                tlrVarG = null;
                            }
                            vlr vlrVar2 = (vlr) hs4Var.g(vlr.n, z5cVar);
                            this.f = vlrVar2;
                            if (tlrVarG != null) {
                                tlrVarG.h(vlrVar2);
                                this.f = tlrVarG.f();
                            }
                            this.c |= 2;
                        } else if (iN == 32) {
                            int iK2 = hs4Var.k();
                            plr plrVarValueOf = plr.valueOf(iK2);
                            if (plrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK2);
                            } else {
                                this.c |= 4;
                                this.g = plrVarValueOf;
                            }
                        } else if (iN == 40) {
                            int iK3 = hs4Var.k();
                            nlr nlrVarValueOf = nlr.valueOf(iK3);
                            if (nlrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK3);
                            } else {
                                this.c |= 8;
                                this.h = nlrVarValueOf;
                            }
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((c & 2) == 2) {
                        this.e = Collections.unmodifiableList(this.e);
                    }
                    try {
                        ps4VarK.l();
                    } catch (IOException unused) {
                    } finally {
                        this.b = zr3Var.c();
                    }
                    throw th;
                }
            } catch (InvalidProtocolBufferException e) {
                e.b = this;
                throw e;
            } catch (IOException e2) {
                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                invalidProtocolBufferException.b = this;
                throw invalidProtocolBufferException;
            }
        }
        if ((c & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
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
        for (int i = 0; i < this.e.size(); i++) {
            if (!((vlr) this.e.get(i)).a()) {
                this.i = (byte) 0;
                return false;
            }
        }
        if ((this.c & 2) != 2 || this.f.a()) {
            this.i = (byte) 1;
            return true;
        }
        this.i = (byte) 0;
        return false;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.j;
        if (i != -1) {
            return i;
        }
        int iA = (this.c & 1) == 1 ? ps4.a(1, this.d.getNumber()) : 0;
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            iA += ps4.d(2, (s4) this.e.get(i2));
        }
        if ((this.c & 2) == 2) {
            iA += ps4.d(3, this.f);
        }
        if ((this.c & 4) == 4) {
            iA += ps4.a(4, this.g.getNumber());
        }
        if ((this.c & 8) == 8) {
            iA += ps4.a(5, this.h.getNumber());
        }
        int size = this.b.size() + iA;
        this.j = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return mlr.g();
    }

    @Override // defpackage.s4
    public final mhe e() {
        mlr mlrVarG = mlr.g();
        mlrVarG.h(this);
        return mlrVarG;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.n(1, this.d.getNumber());
        }
        for (int i = 0; i < this.e.size(); i++) {
            ps4Var.q(2, (s4) this.e.get(i));
        }
        if ((this.c & 2) == 2) {
            ps4Var.q(3, this.f);
        }
        if ((this.c & 4) == 4) {
            ps4Var.n(4, this.g.getNumber());
        }
        if ((this.c & 8) == 8) {
            ps4Var.n(5, this.h.getNumber());
        }
        ps4Var.t(this.b);
    }

    public qlr() {
        this.i = (byte) -1;
        this.j = -1;
        this.b = as3.b;
    }

    public qlr(mlr mlrVar) {
        this.i = (byte) -1;
        this.j = -1;
        this.b = mlrVar.b;
    }
}
