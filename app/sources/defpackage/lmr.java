package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lmr extends mhe implements r1l {
    public int c;
    public mmr d;
    public pmr e;
    public int f;

    public static lmr f() {
        lmr lmrVar = new lmr();
        lmrVar.d = mmr.INV;
        lmrVar.e = pmr.v;
        return lmrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        nmr nmrVarG = g();
        if (nmrVarG.a()) {
            return nmrVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        lmr lmrVar = new lmr();
        lmrVar.d = mmr.INV;
        lmrVar.e = pmr.v;
        lmrVar.h(g());
        return lmrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        nmr nmrVar = null;
        try {
            try {
                nmr.j.getClass();
                h(new nmr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                nmr nmrVar2 = (nmr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    nmrVar = nmrVar2;
                    if (nmrVar != null) {
                        h(nmrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (nmrVar != null) {
                h(nmrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((nmr) yheVar);
        return this;
    }

    public final nmr g() {
        nmr nmrVar = new nmr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        nmrVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        nmrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        nmrVar.f = this.f;
        nmrVar.c = i2;
        return nmrVar;
    }

    public final void h(nmr nmrVar) {
        pmr pmrVar;
        if (nmrVar == nmr.i) {
            return;
        }
        if ((nmrVar.c & 1) == 1) {
            mmr mmrVar = nmrVar.d;
            mmrVar.getClass();
            this.c = 1 | this.c;
            this.d = mmrVar;
        }
        if ((nmrVar.c & 2) == 2) {
            pmr pmrVar2 = nmrVar.e;
            if ((this.c & 2) != 2 || (pmrVar = this.e) == pmr.v) {
                this.e = pmrVar2;
            } else {
                omr omrVarR = pmr.r(pmrVar);
                omrVarR.k(pmrVar2);
                this.e = omrVarR.j();
            }
            this.c |= 2;
        }
        if ((nmrVar.c & 4) == 4) {
            int i = nmrVar.f;
            this.c = 4 | this.c;
            this.f = i;
        }
        this.b = this.b.f(nmrVar.b);
    }
}
