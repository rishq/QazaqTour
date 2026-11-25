package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wmr extends rhe {
    public int e;
    public int f;
    public int g;
    public pmr h;
    public int i;
    public pmr j;
    public int k;
    public List l;
    public zkr m;

    public static wmr h() {
        wmr wmrVar = new wmr();
        pmr pmrVar = pmr.v;
        wmrVar.h = pmrVar;
        wmrVar.j = pmrVar;
        wmrVar.l = Collections.EMPTY_LIST;
        wmrVar.m = zkr.q;
        return wmrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        xmr xmrVarI = i();
        if (xmrVarI.a()) {
            return xmrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        wmr wmrVar = new wmr();
        pmr pmrVar = pmr.v;
        wmrVar.h = pmrVar;
        wmrVar.j = pmrVar;
        wmrVar.l = Collections.EMPTY_LIST;
        wmrVar.m = zkr.q;
        wmrVar.j(i());
        return wmrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        xmr xmrVar = null;
        try {
            try {
                xmr.p.getClass();
                j(new xmr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                xmr xmrVar2 = (xmr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    xmrVar = xmrVar2;
                    if (xmrVar != null) {
                        j(xmrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (xmrVar != null) {
                j(xmrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        j((xmr) yheVar);
        return this;
    }

    public final xmr i() {
        xmr xmrVar = new xmr(this);
        int i = this.e;
        int i2 = (i & 1) != 1 ? 0 : 1;
        xmrVar.e = this.f;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        xmrVar.f = this.g;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        xmrVar.g = this.h;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        xmrVar.h = this.i;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        xmrVar.i = this.j;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        xmrVar.j = this.k;
        if ((i & 64) == 64) {
            this.l = Collections.unmodifiableList(this.l);
            this.e &= -65;
        }
        xmrVar.k = this.l;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        xmrVar.l = this.m;
        xmrVar.d = i2;
        return xmrVar;
    }

    public final void j(xmr xmrVar) {
        zkr zkrVar;
        pmr pmrVar;
        pmr pmrVar2;
        if (xmrVar == xmr.o) {
            return;
        }
        int i = xmrVar.d;
        if ((i & 1) == 1) {
            int i2 = xmrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = xmrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if ((i & 4) == 4) {
            pmr pmrVar3 = xmrVar.g;
            if ((this.e & 4) != 4 || (pmrVar2 = this.h) == pmr.v) {
                this.h = pmrVar3;
            } else {
                omr omrVarR = pmr.r(pmrVar2);
                omrVarR.k(pmrVar3);
                this.h = omrVarR.j();
            }
            this.e |= 4;
        }
        int i4 = xmrVar.d;
        if ((i4 & 8) == 8) {
            int i5 = xmrVar.h;
            this.e = 8 | this.e;
            this.i = i5;
        }
        if ((i4 & 16) == 16) {
            pmr pmrVar4 = xmrVar.i;
            if ((this.e & 16) != 16 || (pmrVar = this.j) == pmr.v) {
                this.j = pmrVar4;
            } else {
                omr omrVarR2 = pmr.r(pmrVar);
                omrVarR2.k(pmrVar4);
                this.j = omrVarR2.j();
            }
            this.e |= 16;
        }
        if ((xmrVar.d & 32) == 32) {
            int i6 = xmrVar.j;
            this.e = 32 | this.e;
            this.k = i6;
        }
        if (!xmrVar.k.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = xmrVar.k;
                this.e &= -65;
            } else {
                if ((this.e & 64) != 64) {
                    this.l = new ArrayList(this.l);
                    this.e |= 64;
                }
                this.l.addAll(xmrVar.k);
            }
        }
        if ((xmrVar.d & 64) == 64) {
            zkr zkrVar2 = xmrVar.l;
            if ((this.e & 128) != 128 || (zkrVar = this.m) == zkr.q) {
                this.m = zkrVar2;
            } else {
                xkr xkrVarF = xkr.f();
                xkrVarF.h(zkrVar);
                xkrVarF.h(zkrVar2);
                this.m = xkrVarF.g();
            }
            this.e |= 128;
        }
        g(xmrVar);
        this.b = this.b.f(xmrVar.c);
    }
}
