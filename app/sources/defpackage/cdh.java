package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cdh extends mhe implements r1l {
    public int c;
    public int d;
    public int e;

    public static cdh f() {
        return new cdh();
    }

    @Override // defpackage.mhe
    public final s4 c() {
        ddh ddhVarG = g();
        if (ddhVarG.a()) {
            return ddhVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        cdh cdhVar = new cdh();
        cdhVar.h(g());
        return cdhVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        ddh ddhVar = null;
        try {
            try {
                ddh.i.getClass();
                h(new ddh(hs4Var));
                return this;
            } catch (InvalidProtocolBufferException e) {
                ddh ddhVar2 = (ddh) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    ddhVar = ddhVar2;
                    if (ddhVar != null) {
                        h(ddhVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (ddhVar != null) {
                h(ddhVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((ddh) yheVar);
        return this;
    }

    public final ddh g() {
        ddh ddhVar = new ddh(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ddhVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ddhVar.e = this.e;
        ddhVar.c = i2;
        return ddhVar;
    }

    public final void h(ddh ddhVar) {
        if (ddhVar == ddh.h) {
            return;
        }
        int i = ddhVar.c;
        if ((i & 1) == 1) {
            int i2 = ddhVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ddhVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        this.b = this.b.f(ddhVar.b);
    }
}
