package defpackage;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ldh extends yhe {
    public static final ldh n;
    public static final bdh o = new bdh((byte) 4);
    public final as3 b;
    public int c;
    public int d;
    public int e;
    public Object f;
    public kdh g;
    public List h;
    public int i;
    public List j;
    public int k;
    public byte l;
    public int m;

    static {
        ldh ldhVar = new ldh();
        n = ldhVar;
        ldhVar.d = 1;
        ldhVar.e = 0;
        ldhVar.f = "";
        ldhVar.g = kdh.NONE;
        List list = Collections.EMPTY_LIST;
        ldhVar.h = list;
        ldhVar.j = list;
    }

    public ldh(hs4 hs4Var) {
        this.i = -1;
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        this.d = 1;
        boolean z = false;
        this.e = 0;
        this.f = "";
        this.g = kdh.NONE;
        List list = Collections.EMPTY_LIST;
        this.h = list;
        this.j = list;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.c |= 1;
                            this.d = hs4Var.k();
                        } else if (iN == 16) {
                            this.c |= 2;
                            this.e = hs4Var.k();
                        } else if (iN == 24) {
                            int iK = hs4Var.k();
                            kdh kdhVarValueOf = kdh.valueOf(iK);
                            if (kdhVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 8;
                                this.g = kdhVarValueOf;
                            }
                        } else if (iN == 32) {
                            if ((i & 16) != 16) {
                                this.h = new ArrayList();
                                i |= 16;
                            }
                            this.h.add(Integer.valueOf(hs4Var.k()));
                        } else if (iN == 34) {
                            int iE = hs4Var.e(hs4Var.k());
                            if ((i & 16) != 16 && hs4Var.c() > 0) {
                                this.h = new ArrayList();
                                i |= 16;
                            }
                            while (hs4Var.c() > 0) {
                                this.h.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE);
                        } else if (iN == 40) {
                            if ((i & 32) != 32) {
                                this.j = new ArrayList();
                                i |= 32;
                            }
                            this.j.add(Integer.valueOf(hs4Var.k()));
                        } else if (iN == 42) {
                            int iE2 = hs4Var.e(hs4Var.k());
                            if ((i & 32) != 32 && hs4Var.c() > 0) {
                                this.j = new ArrayList();
                                i |= 32;
                            }
                            while (hs4Var.c() > 0) {
                                this.j.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE2);
                        } else if (iN == 50) {
                            pqi pqiVarF = hs4Var.f();
                            this.c |= 4;
                            this.f = pqiVarF;
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.h = Collections.unmodifiableList(this.h);
                    }
                    if ((i & 32) == 32) {
                        this.j = Collections.unmodifiableList(this.j);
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
        if ((i & 16) == 16) {
            this.h = Collections.unmodifiableList(this.h);
        }
        if ((i & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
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
        byte b = this.l;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.l = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        List list2;
        as3 pqiVar;
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int iB = (this.c & 1) == 1 ? ps4.b(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            iB += ps4.b(2, this.e);
        }
        if ((this.c & 8) == 8) {
            iB += ps4.a(3, this.g.getNumber());
        }
        int i2 = 0;
        int iC = 0;
        while (true) {
            int size = this.h.size();
            list = this.h;
            if (i2 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iC2 = iB + iC;
        if (!list.isEmpty()) {
            iC2 = iC2 + 1 + ps4.c(iC);
        }
        this.i = iC;
        int i3 = 0;
        int iC3 = 0;
        while (true) {
            int size2 = this.j.size();
            list2 = this.j;
            if (i3 >= size2) {
                break;
            }
            iC3 += ps4.c(((Integer) list2.get(i3)).intValue());
            i3++;
        }
        int size3 = iC2 + iC3;
        if (!list2.isEmpty()) {
            size3 = size3 + 1 + ps4.c(iC3);
        }
        this.k = iC3;
        if ((this.c & 4) == 4) {
            Object obj = this.f;
            if (obj instanceof String) {
                try {
                    pqiVar = new pqi(((String) obj).getBytes("UTF-8"));
                    this.f = pqiVar;
                } catch (UnsupportedEncodingException e) {
                    rbc.i("UTF-8 not supported?", e);
                    return 0;
                }
            } else {
                pqiVar = (as3) obj;
            }
            size3 += pqiVar.size() + ps4.f(pqiVar.size()) + ps4.h(6);
        }
        int size4 = this.b.size() + size3;
        this.m = size4;
        return size4;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return jdh.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        jdh jdhVarF = jdh.f();
        jdhVarF.h(this);
        return jdhVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        as3 pqiVar;
        c();
        if ((this.c & 1) == 1) {
            ps4Var.o(1, this.d);
        }
        if ((this.c & 2) == 2) {
            ps4Var.o(2, this.e);
        }
        if ((this.c & 8) == 8) {
            ps4Var.n(3, this.g.getNumber());
        }
        if (this.h.size() > 0) {
            ps4Var.x(34);
            ps4Var.x(this.i);
        }
        for (int i = 0; i < this.h.size(); i++) {
            ps4Var.p(((Integer) this.h.get(i)).intValue());
        }
        if (this.j.size() > 0) {
            ps4Var.x(42);
            ps4Var.x(this.k);
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            ps4Var.p(((Integer) this.j.get(i2)).intValue());
        }
        if ((this.c & 4) == 4) {
            Object obj = this.f;
            if (obj instanceof String) {
                try {
                    pqiVar = new pqi(((String) obj).getBytes("UTF-8"));
                    this.f = pqiVar;
                } catch (UnsupportedEncodingException e) {
                    rbc.i("UTF-8 not supported?", e);
                    return;
                }
            } else {
                pqiVar = (as3) obj;
            }
            ps4Var.z(6, 2);
            ps4Var.x(pqiVar.size());
            ps4Var.t(pqiVar);
        }
        ps4Var.t(this.b);
    }

    public ldh() {
        this.i = -1;
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        this.b = as3.b;
    }

    public ldh(jdh jdhVar) {
        this.i = -1;
        this.k = -1;
        this.l = (byte) -1;
        this.m = -1;
        this.b = jdhVar.b;
    }
}
