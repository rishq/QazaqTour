package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class klr extends mhe implements r1l {
    public final /* synthetic */ byte c;
    public int d;
    public List e;

    public /* synthetic */ klr(byte b) {
        this.c = b;
    }

    public static klr f() {
        klr klrVar = new klr((byte) 3);
        klrVar.e = y1i.c;
        return klrVar;
    }

    public static klr g() {
        klr klrVar = new klr((byte) 1);
        klrVar.e = Collections.EMPTY_LIST;
        return klrVar;
    }

    public static klr h() {
        klr klrVar = new klr((byte) 2);
        klrVar.e = Collections.EMPTY_LIST;
        return klrVar;
    }

    public static klr i() {
        klr klrVar = new klr((byte) 0);
        klrVar.e = Collections.EMPTY_LIST;
        return klrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        switch (this.c) {
            case 0:
                llr llrVarJ = j();
                if (llrVarJ.a()) {
                    return llrVarJ;
                }
                throw new UninitializedMessageException();
            case 1:
                imr imrVarK = k();
                if (imrVarK.a()) {
                    return imrVarK;
                }
                throw new UninitializedMessageException();
            case 2:
                cnr cnrVarM = m();
                if (cnrVarM.a()) {
                    return cnrVarM;
                }
                throw new UninitializedMessageException();
            default:
                kmr kmrVarL = l();
                if (kmrVarL.a()) {
                    return kmrVarL;
                }
                throw new UninitializedMessageException();
        }
    }

    public final Object clone() {
        switch (this.c) {
            case 0:
                klr klrVar = new klr((byte) 0);
                klrVar.e = Collections.EMPTY_LIST;
                klrVar.n(j());
                return klrVar;
            case 1:
                klr klrVar2 = new klr((byte) 1);
                klrVar2.e = Collections.EMPTY_LIST;
                klrVar2.o(k());
                return klrVar2;
            case 2:
                klr klrVar3 = new klr((byte) 2);
                klrVar3.e = Collections.EMPTY_LIST;
                klrVar3.q(m());
                return klrVar3;
            default:
                klr klrVar4 = new klr((byte) 3);
                klrVar4.e = y1i.c;
                klrVar4.p(l());
                return klrVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:54:0x007a  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        cnr cnrVar = null;
        kmr kmrVar = null;
        llr llrVar = null;
        imr imrVar = null;
        try {
            try {
                switch (this.c) {
                    case 0:
                        try {
                            try {
                                llr.g.getClass();
                                n(new llr(hs4Var, z5cVar));
                                return this;
                            } catch (InvalidProtocolBufferException e) {
                                llr llrVar2 = (llr) e.b;
                                try {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    llrVar = llrVar2;
                                    if (llrVar != null) {
                                        n(llrVar);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (llrVar != null) {
                                n(llrVar);
                            }
                            throw th;
                        }
                    case 1:
                        try {
                            imr.g.getClass();
                            o(new imr(hs4Var, z5cVar));
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            imr imrVar2 = (imr) e2.b;
                            try {
                                throw e2;
                            } catch (Throwable th3) {
                                th = th3;
                                imrVar = imrVar2;
                                if (imrVar != null) {
                                    o(imrVar);
                                }
                                throw th;
                            }
                        }
                    case 2:
                        try {
                            cnr.g.getClass();
                            q(new cnr(hs4Var, z5cVar));
                            return this;
                        } catch (InvalidProtocolBufferException e3) {
                            cnr cnrVar2 = (cnr) e3.b;
                            try {
                                throw e3;
                            } catch (Throwable th4) {
                                th = th4;
                                cnrVar = cnrVar2;
                                if (cnrVar != null) {
                                    q(cnrVar);
                                }
                                throw th;
                            }
                        }
                    default:
                        try {
                            try {
                                kmr.g.getClass();
                                p(new kmr(hs4Var));
                                return this;
                            } catch (InvalidProtocolBufferException e4) {
                                kmr kmrVar2 = (kmr) e4.b;
                                try {
                                    throw e4;
                                } catch (Throwable th5) {
                                    th = th5;
                                    kmrVar = kmrVar2;
                                    if (kmrVar != null) {
                                        p(kmrVar);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            if (kmrVar != null) {
                                p(kmrVar);
                            }
                            throw th;
                        }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        switch (this.c) {
            case 0:
                n((llr) yheVar);
                break;
            case 1:
                o((imr) yheVar);
                break;
            case 2:
                q((cnr) yheVar);
                break;
            default:
                p((kmr) yheVar);
                break;
        }
        return this;
    }

    public llr j() {
        llr llrVar = new llr(this);
        if ((this.d & 1) == 1) {
            this.e = Collections.unmodifiableList(this.e);
            this.d &= -2;
        }
        llrVar.c = this.e;
        return llrVar;
    }

    public imr k() {
        imr imrVar = new imr(this);
        if ((this.d & 1) == 1) {
            this.e = Collections.unmodifiableList(this.e);
            this.d &= -2;
        }
        imrVar.c = this.e;
        return imrVar;
    }

    public kmr l() {
        kmr kmrVar = new kmr(this);
        if ((this.d & 1) == 1) {
            this.e = ((c2i) this.e).j();
            this.d &= -2;
        }
        kmrVar.c = (c2i) this.e;
        return kmrVar;
    }

    public cnr m() {
        cnr cnrVar = new cnr(this);
        if ((this.d & 1) == 1) {
            this.e = Collections.unmodifiableList(this.e);
            this.d &= -2;
        }
        cnrVar.c = this.e;
        return cnrVar;
    }

    public void n(llr llrVar) {
        if (llrVar == llr.f) {
            return;
        }
        if (!llrVar.c.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = llrVar.c;
                this.d &= -2;
            } else {
                if ((this.d & 1) != 1) {
                    this.e = new ArrayList(this.e);
                    this.d |= 1;
                }
                this.e.addAll(llrVar.c);
            }
        }
        this.b = this.b.f(llrVar.b);
    }

    public void o(imr imrVar) {
        if (imrVar == imr.f) {
            return;
        }
        if (!imrVar.c.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = imrVar.c;
                this.d &= -2;
            } else {
                if ((this.d & 1) != 1) {
                    this.e = new ArrayList(this.e);
                    this.d |= 1;
                }
                this.e.addAll(imrVar.c);
            }
        }
        this.b = this.b.f(imrVar.b);
    }

    public void p(kmr kmrVar) {
        if (kmrVar == kmr.f) {
            return;
        }
        if (!kmrVar.c.isEmpty()) {
            if (((c2i) this.e).isEmpty()) {
                this.e = kmrVar.c;
                this.d &= -2;
            } else {
                if ((this.d & 1) != 1) {
                    this.e = new y1i((c2i) this.e);
                    this.d |= 1;
                }
                ((c2i) this.e).addAll(kmrVar.c);
            }
        }
        this.b = this.b.f(kmrVar.b);
    }

    public void q(cnr cnrVar) {
        if (cnrVar == cnr.f) {
            return;
        }
        if (!cnrVar.c.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = cnrVar.c;
                this.d &= -2;
            } else {
                if ((this.d & 1) != 1) {
                    this.e = new ArrayList(this.e);
                    this.d |= 1;
                }
                this.e.addAll(cnrVar.c);
            }
        }
        this.b = this.b.f(cnrVar.b);
    }
}
