package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class amr extends rhe {
    public final /* synthetic */ byte e;
    public int f;
    public List g;
    public List h;
    public Object i;
    public yhe j;
    public yhe k;

    public /* synthetic */ amr(byte b) {
        this.e = b;
    }

    public static amr h() {
        amr amrVar = new amr((byte) 0);
        List list = Collections.EMPTY_LIST;
        amrVar.g = list;
        amrVar.h = list;
        amrVar.i = list;
        amrVar.j = vmr.h;
        amrVar.k = cnr.f;
        return amrVar;
    }

    public static amr i() {
        amr amrVar = new amr((byte) 1);
        amrVar.i = kmr.f;
        amrVar.j = imr.f;
        amrVar.k = bmr.l;
        List list = Collections.EMPTY_LIST;
        amrVar.g = list;
        amrVar.h = list;
        return amrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        switch (this.e) {
            case 0:
                bmr bmrVarJ = j();
                if (bmrVarJ.a()) {
                    return bmrVarJ;
                }
                throw new UninitializedMessageException();
            default:
                cmr cmrVarK = k();
                if (cmrVarK.a()) {
                    return cmrVarK;
                }
                throw new UninitializedMessageException();
        }
    }

    public final Object clone() {
        switch (this.e) {
            case 0:
                amr amrVar = new amr((byte) 0);
                List list = Collections.EMPTY_LIST;
                amrVar.g = list;
                amrVar.h = list;
                amrVar.i = list;
                amrVar.j = vmr.h;
                amrVar.k = cnr.f;
                amrVar.l(j());
                return amrVar;
            default:
                amr amrVar2 = new amr((byte) 1);
                amrVar2.i = kmr.f;
                amrVar2.j = imr.f;
                amrVar2.k = bmr.l;
                List list2 = Collections.EMPTY_LIST;
                amrVar2.g = list2;
                amrVar2.h = list2;
                amrVar2.m(k());
                return amrVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        bmr bmrVar = null;
        cmr cmrVar = null;
        try {
            switch (this.e) {
                case 0:
                    try {
                        bmr.m.getClass();
                        l(new bmr(hs4Var, z5cVar));
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        bmr bmrVar2 = (bmr) e.b;
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            bmrVar = bmrVar2;
                            if (bmrVar != null) {
                                l(bmrVar);
                            }
                            throw th;
                        }
                    }
                default:
                    try {
                        try {
                            cmr.m.getClass();
                            m(new cmr(hs4Var, z5cVar));
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            cmr cmrVar2 = (cmr) e2.b;
                            try {
                                throw e2;
                            } catch (Throwable th2) {
                                th = th2;
                                cmrVar = cmrVar2;
                                if (cmrVar != null) {
                                    m(cmrVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cmrVar != null) {
                            m(cmrVar);
                        }
                        throw th;
                    }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        switch (this.e) {
            case 0:
                l((bmr) yheVar);
                break;
            default:
                m((cmr) yheVar);
                break;
        }
        return this;
    }

    public bmr j() {
        int i;
        bmr bmrVar = new bmr(this);
        int i2 = this.f;
        if ((i2 & 1) == 1) {
            this.g = Collections.unmodifiableList(this.g);
            i = this.f & (-2);
            this.f = i;
        } else {
            i = i2;
        }
        bmrVar.e = this.g;
        if ((i & 2) == 2) {
            this.h = Collections.unmodifiableList(this.h);
            i = this.f & (-3);
            this.f = i;
        }
        bmrVar.f = this.h;
        if ((i & 4) == 4) {
            this.i = Collections.unmodifiableList((List) this.i);
            this.f &= -5;
        }
        bmrVar.g = (List) this.i;
        int i3 = (i2 & 8) != 8 ? 0 : 1;
        bmrVar.h = (vmr) this.j;
        if ((i2 & 16) == 16) {
            i3 |= 2;
        }
        bmrVar.i = (cnr) this.k;
        bmrVar.d = i3;
        return bmrVar;
    }

    public cmr k() {
        cmr cmrVar = new cmr(this);
        int i = this.f;
        int i2 = (i & 1) != 1 ? 0 : 1;
        cmrVar.e = (kmr) this.i;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        cmrVar.f = (imr) this.j;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        cmrVar.g = (bmr) this.k;
        if ((i & 8) == 8) {
            this.g = Collections.unmodifiableList(this.g);
            i = this.f & (-9);
            this.f = i;
        }
        cmrVar.h = this.g;
        if ((i & 16) == 16) {
            this.h = Collections.unmodifiableList(this.h);
            this.f &= -17;
        }
        cmrVar.i = this.h;
        cmrVar.d = i2;
        return cmrVar;
    }

    public void l(bmr bmrVar) {
        cnr cnrVar;
        vmr vmrVar;
        if (bmrVar == bmr.l) {
            return;
        }
        if (!bmrVar.e.isEmpty()) {
            if (this.g.isEmpty()) {
                this.g = bmrVar.e;
                this.f &= -2;
            } else {
                if ((this.f & 1) != 1) {
                    this.g = new ArrayList(this.g);
                    this.f |= 1;
                }
                this.g.addAll(bmrVar.e);
            }
        }
        if (!bmrVar.f.isEmpty()) {
            if (this.h.isEmpty()) {
                this.h = bmrVar.f;
                this.f &= -3;
            } else {
                if ((this.f & 2) != 2) {
                    this.h = new ArrayList(this.h);
                    this.f |= 2;
                }
                this.h.addAll(bmrVar.f);
            }
        }
        if (!bmrVar.g.isEmpty()) {
            if (((List) this.i).isEmpty()) {
                this.i = bmrVar.g;
                this.f &= -5;
            } else {
                if ((this.f & 4) != 4) {
                    this.i = new ArrayList((List) this.i);
                    this.f |= 4;
                }
                ((List) this.i).addAll(bmrVar.g);
            }
        }
        if ((bmrVar.d & 1) == 1) {
            vmr vmrVar2 = bmrVar.h;
            if ((this.f & 8) != 8 || (vmrVar = (vmr) this.j) == vmr.h) {
                this.j = vmrVar2;
            } else {
                wkr wkrVarI = vmr.i(vmrVar);
                wkrVarI.m(vmrVar2);
                this.j = wkrVarI.j();
            }
            this.f |= 8;
        }
        if ((bmrVar.d & 2) == 2) {
            cnr cnrVar2 = bmrVar.i;
            if ((this.f & 16) != 16 || (cnrVar = (cnr) this.k) == cnr.f) {
                this.k = cnrVar2;
            } else {
                klr klrVarH = klr.h();
                klrVarH.q(cnrVar);
                klrVarH.q(cnrVar2);
                this.k = klrVarH.m();
            }
            this.f |= 16;
        }
        g(bmrVar);
        this.b = this.b.f(bmrVar.c);
    }

    public void m(cmr cmrVar) {
        bmr bmrVar;
        imr imrVar;
        kmr kmrVar;
        if (cmrVar == cmr.l) {
            return;
        }
        if ((cmrVar.d & 1) == 1) {
            kmr kmrVar2 = cmrVar.e;
            if ((this.f & 1) != 1 || (kmrVar = (kmr) this.i) == kmr.f) {
                this.i = kmrVar2;
            } else {
                klr klrVarF = klr.f();
                klrVarF.p(kmrVar);
                klrVarF.p(kmrVar2);
                this.i = klrVarF.l();
            }
            this.f |= 1;
        }
        if ((cmrVar.d & 2) == 2) {
            imr imrVar2 = cmrVar.f;
            if ((this.f & 2) != 2 || (imrVar = (imr) this.j) == imr.f) {
                this.j = imrVar2;
            } else {
                klr klrVarG = klr.g();
                klrVarG.o(imrVar);
                klrVarG.o(imrVar2);
                this.j = klrVarG.k();
            }
            this.f |= 2;
        }
        if ((cmrVar.d & 4) == 4) {
            bmr bmrVar2 = cmrVar.g;
            if ((this.f & 4) != 4 || (bmrVar = (bmr) this.k) == bmr.l) {
                this.k = bmrVar2;
            } else {
                amr amrVarH = h();
                amrVarH.l(bmrVar);
                amrVarH.l(bmrVar2);
                this.k = amrVarH.j();
            }
            this.f |= 4;
        }
        if (!cmrVar.h.isEmpty()) {
            if (this.g.isEmpty()) {
                this.g = cmrVar.h;
                this.f &= -9;
            } else {
                if ((this.f & 8) != 8) {
                    this.g = new ArrayList(this.g);
                    this.f |= 8;
                }
                this.g.addAll(cmrVar.h);
            }
        }
        if (!cmrVar.i.isEmpty()) {
            if (this.h.isEmpty()) {
                this.h = cmrVar.i;
                this.f &= -17;
            } else {
                if ((this.f & 16) != 16) {
                    this.h = new ArrayList(this.h);
                    this.f |= 16;
                }
                this.h.addAll(cmrVar.i);
            }
        }
        g(cmrVar);
        this.b = this.b.f(cmrVar.c);
    }
}
