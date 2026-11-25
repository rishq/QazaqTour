package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mdh extends yhe {
    public static final mdh h;
    public static final bdh i = new bdh((byte) 3);
    public final as3 b;
    public List c;
    public List d;
    public int e;
    public byte f;
    public int g;

    static {
        mdh mdhVar = new mdh();
        h = mdhVar;
        List list = Collections.EMPTY_LIST;
        mdhVar.c = list;
        mdhVar.d = list;
    }

    public mdh(hs4 hs4Var, z5c z5cVar) {
        this.e = -1;
        this.f = (byte) -1;
        this.g = -1;
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.d = list;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iN = hs4Var.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if ((i2 & 1) != 1) {
                                    this.c = new ArrayList();
                                    i2 |= 1;
                                }
                                this.c.add(hs4Var.g(ldh.o, z5cVar));
                            } else if (iN == 40) {
                                if ((i2 & 2) != 2) {
                                    this.d = new ArrayList();
                                    i2 |= 2;
                                }
                                this.d.add(Integer.valueOf(hs4Var.k()));
                            } else if (iN == 42) {
                                int iE = hs4Var.e(hs4Var.k());
                                if ((i2 & 2) != 2 && hs4Var.c() > 0) {
                                    this.d = new ArrayList();
                                    i2 |= 2;
                                }
                                while (hs4Var.c() > 0) {
                                    this.d.add(Integer.valueOf(hs4Var.k()));
                                }
                                hs4Var.d(iE);
                            } else if (!hs4Var.q(iN, ps4VarK)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        e.b = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                    invalidProtocolBufferException.b = this;
                    throw invalidProtocolBufferException;
                }
            } catch (Throwable th) {
                if ((i2 & 1) == 1) {
                    this.c = Collections.unmodifiableList(this.c);
                }
                if ((i2 & 2) == 2) {
                    this.d = Collections.unmodifiableList(this.d);
                }
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.b = zr3Var.c();
                }
                throw th;
            }
        }
        if ((i2 & 1) == 1) {
            this.c = Collections.unmodifiableList(this.c);
        }
        if ((i2 & 2) == 2) {
            this.d = Collections.unmodifiableList(this.d);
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
        byte b = this.f;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.f = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        int i2 = this.g;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        int iD = 0;
        for (int i4 = 0; i4 < this.c.size(); i4++) {
            iD += ps4.d(1, (s4) this.c.get(i4));
        }
        int iC = 0;
        while (true) {
            int size = this.d.size();
            list = this.d;
            if (i3 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i3)).intValue());
            i3++;
        }
        int iC2 = iD + iC;
        if (!list.isEmpty()) {
            iC2 = iC2 + 1 + ps4.c(iC);
        }
        this.e = iC;
        int size2 = this.b.size() + iC2;
        this.g = size2;
        return size2;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return idh.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        idh idhVarF = idh.f();
        idhVarF.h(this);
        return idhVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            ps4Var.q(1, (s4) this.c.get(i2));
        }
        if (this.d.size() > 0) {
            ps4Var.x(42);
            ps4Var.x(this.e);
        }
        for (int i3 = 0; i3 < this.d.size(); i3++) {
            ps4Var.p(((Integer) this.d.get(i3)).intValue());
        }
        ps4Var.t(this.b);
    }

    public mdh() {
        this.e = -1;
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public mdh(idh idhVar) {
        this.e = -1;
        this.f = (byte) -1;
        this.g = -1;
        this.b = idhVar.b;
    }
}
