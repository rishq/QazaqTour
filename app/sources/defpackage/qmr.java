package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qmr extends rhe {
    public int e;
    public int f;
    public int g;
    public List h;
    public pmr i;
    public int j;
    public pmr k;
    public int l;
    public List m;
    public List n;
    public List o;

    public static qmr i() {
        qmr qmrVar = new qmr();
        qmrVar.f = 6;
        List list = Collections.EMPTY_LIST;
        qmrVar.h = list;
        pmr pmrVar = pmr.v;
        qmrVar.i = pmrVar;
        qmrVar.k = pmrVar;
        qmrVar.m = list;
        qmrVar.n = list;
        qmrVar.o = list;
        return qmrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        rmr rmrVarH = h();
        if (rmrVarH.a()) {
            return rmrVarH;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        qmr qmrVarI = i();
        qmrVarI.j(h());
        return qmrVarI;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        rmr rmrVar = null;
        try {
            try {
                rmr.r.getClass();
                j(new rmr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                rmr rmrVar2 = (rmr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    rmrVar = rmrVar2;
                    if (rmrVar != null) {
                        j(rmrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (rmrVar != null) {
                j(rmrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        j((rmr) yheVar);
        return this;
    }

    public final rmr h() {
        int i;
        rmr rmrVar = new rmr(this);
        int i2 = this.e;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        rmrVar.e = this.f;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        rmrVar.f = this.g;
        if ((i2 & 4) == 4) {
            this.h = Collections.unmodifiableList(this.h);
            i = this.e & (-5);
            this.e = i;
        } else {
            i = i2;
        }
        rmrVar.g = this.h;
        if ((i2 & 8) == 8) {
            i3 |= 4;
        }
        rmrVar.h = this.i;
        if ((i2 & 16) == 16) {
            i3 |= 8;
        }
        rmrVar.i = this.j;
        if ((i2 & 32) == 32) {
            i3 |= 16;
        }
        rmrVar.j = this.k;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        rmrVar.k = this.l;
        if ((i & 128) == 128) {
            this.m = Collections.unmodifiableList(this.m);
            i = this.e & (-129);
            this.e = i;
        }
        rmrVar.l = this.m;
        if ((i & 256) == 256) {
            this.n = Collections.unmodifiableList(this.n);
            i = this.e & (-257);
            this.e = i;
        }
        rmrVar.m = this.n;
        if ((i & 512) == 512) {
            this.o = Collections.unmodifiableList(this.o);
            this.e &= -513;
        }
        rmrVar.n = this.o;
        rmrVar.d = i3;
        return rmrVar;
    }

    public final void j(rmr rmrVar) {
        pmr pmrVar;
        pmr pmrVar2;
        if (rmrVar == rmr.q) {
            return;
        }
        int i = rmrVar.d;
        if ((i & 1) == 1) {
            int i2 = rmrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = rmrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if (!rmrVar.g.isEmpty()) {
            if (this.h.isEmpty()) {
                this.h = rmrVar.g;
                this.e &= -5;
            } else {
                if ((this.e & 4) != 4) {
                    this.h = new ArrayList(this.h);
                    this.e |= 4;
                }
                this.h.addAll(rmrVar.g);
            }
        }
        if ((rmrVar.d & 4) == 4) {
            pmr pmrVar3 = rmrVar.h;
            if ((this.e & 8) != 8 || (pmrVar2 = this.i) == pmr.v) {
                this.i = pmrVar3;
            } else {
                omr omrVarR = pmr.r(pmrVar2);
                omrVarR.k(pmrVar3);
                this.i = omrVarR.j();
            }
            this.e |= 8;
        }
        int i4 = rmrVar.d;
        if ((i4 & 8) == 8) {
            int i5 = rmrVar.i;
            this.e |= 16;
            this.j = i5;
        }
        if ((i4 & 16) == 16) {
            pmr pmrVar4 = rmrVar.j;
            if ((this.e & 32) != 32 || (pmrVar = this.k) == pmr.v) {
                this.k = pmrVar4;
            } else {
                omr omrVarR2 = pmr.r(pmrVar);
                omrVarR2.k(pmrVar4);
                this.k = omrVarR2.j();
            }
            this.e |= 32;
        }
        if ((rmrVar.d & 32) == 32) {
            int i6 = rmrVar.k;
            this.e |= 64;
            this.l = i6;
        }
        if (!rmrVar.l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = rmrVar.l;
                this.e &= -129;
            } else {
                if ((this.e & 128) != 128) {
                    this.m = new ArrayList(this.m);
                    this.e |= 128;
                }
                this.m.addAll(rmrVar.l);
            }
        }
        if (!rmrVar.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = rmrVar.m;
                this.e &= -257;
            } else {
                if ((this.e & 256) != 256) {
                    this.n = new ArrayList(this.n);
                    this.e |= 256;
                }
                this.n.addAll(rmrVar.m);
            }
        }
        if (!rmrVar.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = rmrVar.n;
                this.e &= -513;
            } else {
                if ((this.e & 512) != 512) {
                    this.o = new ArrayList(this.o);
                    this.e |= 512;
                }
                this.o.addAll(rmrVar.n);
            }
        }
        g(rmrVar);
        this.b = this.b.f(rmrVar.c);
    }
}
