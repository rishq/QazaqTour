package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wkr extends mhe implements r1l {
    public final /* synthetic */ byte c;
    public int d;
    public int e;
    public Object f;

    public /* synthetic */ wkr(byte b) {
        this.c = b;
    }

    public static wkr f() {
        wkr wkrVar = new wkr((byte) 2);
        wkrVar.f = Collections.EMPTY_LIST;
        wkrVar.e = -1;
        return wkrVar;
    }

    public static wkr g() {
        wkr wkrVar = new wkr((byte) 0);
        wkrVar.f = zkr.q;
        return wkrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        switch (this.c) {
            case 0:
                alr alrVarH = h();
                if (alrVarH.a()) {
                    return alrVarH;
                }
                throw new UninitializedMessageException();
            case 1:
                hlr hlrVarI = i();
                if (hlrVarI.a()) {
                    return hlrVarI;
                }
                throw new UninitializedMessageException();
            default:
                vmr vmrVarJ = j();
                if (vmrVarJ.a()) {
                    return vmrVarJ;
                }
                throw new UninitializedMessageException();
        }
    }

    public final Object clone() {
        switch (this.c) {
            case 0:
                wkr wkrVar = new wkr((byte) 0);
                wkrVar.f = zkr.q;
                wkrVar.k(h());
                return wkrVar;
            case 1:
                wkr wkrVar2 = new wkr((byte) 1);
                wkrVar2.f = as3.b;
                wkrVar2.l(i());
                return wkrVar2;
            default:
                wkr wkrVar3 = new wkr((byte) 2);
                wkrVar3.f = Collections.EMPTY_LIST;
                wkrVar3.e = -1;
                wkrVar3.m(j());
                return wkrVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        hlr hlrVar = null;
        vmr vmrVar = null;
        alr alrVar = null;
        try {
            try {
                switch (this.c) {
                    case 0:
                        try {
                            alr.i.getClass();
                            k(new alr(hs4Var, z5cVar));
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            alr alrVar2 = (alr) e.b;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                alrVar = alrVar2;
                                if (alrVar != null) {
                                    k(alrVar);
                                }
                                throw th;
                            }
                        }
                    case 1:
                        try {
                            hlr.i.getClass();
                            l(new hlr(hs4Var));
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            hlr hlrVar2 = (hlr) e2.b;
                            try {
                                throw e2;
                            } catch (Throwable th2) {
                                th = th2;
                                hlrVar = hlrVar2;
                                if (hlrVar != null) {
                                    l(hlrVar);
                                }
                                throw th;
                            }
                        }
                    default:
                        try {
                            try {
                                vmr.i.getClass();
                                m(new vmr(hs4Var, z5cVar));
                                return this;
                            } catch (InvalidProtocolBufferException e3) {
                                vmr vmrVar2 = (vmr) e3.b;
                                try {
                                    throw e3;
                                } catch (Throwable th3) {
                                    th = th3;
                                    vmrVar = vmrVar2;
                                    if (vmrVar != null) {
                                        m(vmrVar);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            if (vmrVar != null) {
                                m(vmrVar);
                            }
                            throw th;
                        }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        switch (this.c) {
            case 0:
                k((alr) yheVar);
                break;
            case 1:
                l((hlr) yheVar);
                break;
            default:
                m((vmr) yheVar);
                break;
        }
        return this;
    }

    public alr h() {
        alr alrVar = new alr(this);
        int i = this.d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        alrVar.d = this.e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        alrVar.e = (zkr) this.f;
        alrVar.c = i2;
        return alrVar;
    }

    public hlr i() {
        hlr hlrVar = new hlr(this);
        int i = this.d;
        int i2 = (i & 1) != 1 ? 0 : 1;
        hlrVar.d = this.e;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        hlrVar.e = (pqi) this.f;
        hlrVar.c = i2;
        return hlrVar;
    }

    public vmr j() {
        vmr vmrVar = new vmr(this);
        int i = this.d;
        if ((i & 1) == 1) {
            this.f = Collections.unmodifiableList((List) this.f);
            this.d &= -2;
        }
        vmrVar.d = (List) this.f;
        int i2 = (i & 2) != 2 ? 0 : 1;
        vmrVar.e = this.e;
        vmrVar.c = i2;
        return vmrVar;
    }

    public void k(alr alrVar) {
        zkr zkrVar;
        if (alrVar == alr.h) {
            return;
        }
        int i = alrVar.c;
        if ((i & 1) == 1) {
            int i2 = alrVar.d;
            this.d = 1 | this.d;
            this.e = i2;
        }
        if ((i & 2) == 2) {
            zkr zkrVar2 = alrVar.e;
            if ((this.d & 2) != 2 || (zkrVar = (zkr) this.f) == zkr.q) {
                this.f = zkrVar2;
            } else {
                xkr xkrVarF = xkr.f();
                xkrVarF.h(zkrVar);
                xkrVarF.h(zkrVar2);
                this.f = xkrVarF.g();
            }
            this.d |= 2;
        }
        this.b = this.b.f(alrVar.b);
    }

    public void l(hlr hlrVar) {
        if (hlrVar == hlr.h) {
            return;
        }
        int i = hlrVar.c;
        if ((i & 1) == 1) {
            int i2 = hlrVar.d;
            this.d = 1 | this.d;
            this.e = i2;
        }
        if ((i & 2) == 2) {
            pqi pqiVar = hlrVar.e;
            pqiVar.getClass();
            this.d = 2 | this.d;
            this.f = pqiVar;
        }
        this.b = this.b.f(hlrVar.b);
    }

    public void m(vmr vmrVar) {
        if (vmrVar == vmr.h) {
            return;
        }
        if (!vmrVar.d.isEmpty()) {
            if (((List) this.f).isEmpty()) {
                this.f = vmrVar.d;
                this.d &= -2;
            } else {
                if ((this.d & 1) != 1) {
                    this.f = new ArrayList((List) this.f);
                    this.d |= 1;
                }
                ((List) this.f).addAll(vmrVar.d);
            }
        }
        if ((vmrVar.c & 1) == 1) {
            int i = vmrVar.e;
            this.d |= 2;
            this.e = i;
        }
        this.b = this.b.f(vmrVar.b);
    }
}
