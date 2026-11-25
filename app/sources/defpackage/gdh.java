package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gdh extends mhe implements r1l {
    public int c;
    public ddh d;
    public fdh e;
    public fdh f;
    public fdh g;
    public fdh h;

    public static gdh g() {
        gdh gdhVar = new gdh();
        gdhVar.d = ddh.h;
        fdh fdhVar = fdh.h;
        gdhVar.e = fdhVar;
        gdhVar.f = fdhVar;
        gdhVar.g = fdhVar;
        gdhVar.h = fdhVar;
        return gdhVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        hdh hdhVarF = f();
        if (hdhVarF.a()) {
            return hdhVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        gdh gdhVarG = g();
        gdhVarG.h(f());
        return gdhVarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        hdh hdhVar = null;
        try {
            try {
                hdh.l.getClass();
                h(new hdh(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                hdh hdhVar2 = (hdh) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    hdhVar = hdhVar2;
                    if (hdhVar != null) {
                        h(hdhVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (hdhVar != null) {
                h(hdhVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((hdh) yheVar);
        return this;
    }

    public final hdh f() {
        hdh hdhVar = new hdh(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        hdhVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        hdhVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        hdhVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        hdhVar.g = this.g;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        hdhVar.h = this.h;
        hdhVar.c = i2;
        return hdhVar;
    }

    public final void h(hdh hdhVar) {
        fdh fdhVar;
        fdh fdhVar2;
        fdh fdhVar3;
        fdh fdhVar4;
        ddh ddhVar;
        if (hdhVar == hdh.k) {
            return;
        }
        if ((hdhVar.c & 1) == 1) {
            ddh ddhVar2 = hdhVar.d;
            if ((this.c & 1) != 1 || (ddhVar = this.d) == ddh.h) {
                this.d = ddhVar2;
            } else {
                cdh cdhVarF = cdh.f();
                cdhVarF.h(ddhVar);
                cdhVarF.h(ddhVar2);
                this.d = cdhVarF.g();
            }
            this.c |= 1;
        }
        if ((hdhVar.c & 2) == 2) {
            fdh fdhVar5 = hdhVar.e;
            if ((this.c & 2) != 2 || (fdhVar4 = this.e) == fdh.h) {
                this.e = fdhVar5;
            } else {
                edh edhVarI = fdh.i(fdhVar4);
                edhVarI.g(fdhVar5);
                this.e = edhVarI.f();
            }
            this.c |= 2;
        }
        if (hdhVar.i()) {
            fdh fdhVar6 = hdhVar.f;
            if ((this.c & 4) != 4 || (fdhVar3 = this.f) == fdh.h) {
                this.f = fdhVar6;
            } else {
                edh edhVarI2 = fdh.i(fdhVar3);
                edhVarI2.g(fdhVar6);
                this.f = edhVarI2.f();
            }
            this.c |= 4;
        }
        if ((hdhVar.c & 8) == 8) {
            fdh fdhVar7 = hdhVar.g;
            if ((this.c & 8) != 8 || (fdhVar2 = this.g) == fdh.h) {
                this.g = fdhVar7;
            } else {
                edh edhVarI3 = fdh.i(fdhVar2);
                edhVarI3.g(fdhVar7);
                this.g = edhVarI3.f();
            }
            this.c |= 8;
        }
        if ((hdhVar.c & 16) == 16) {
            fdh fdhVar8 = hdhVar.h;
            if ((this.c & 16) != 16 || (fdhVar = this.h) == fdh.h) {
                this.h = fdhVar8;
            } else {
                edh edhVarI4 = fdh.i(fdhVar);
                edhVarI4.g(fdhVar8);
                this.h = edhVarI4.f();
            }
            this.c |= 16;
        }
        this.b = this.b.f(hdhVar.b);
    }
}
