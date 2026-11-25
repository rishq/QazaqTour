package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class edh extends mhe implements r1l {
    public int c;
    public int d;
    public int e;

    @Override // defpackage.mhe
    public final s4 c() {
        fdh fdhVarF = f();
        if (fdhVarF.a()) {
            return fdhVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        edh edhVar = new edh();
        edhVar.g(f());
        return edhVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        fdh fdhVar = null;
        try {
            try {
                fdh.i.getClass();
                g(new fdh(hs4Var));
                return this;
            } catch (InvalidProtocolBufferException e) {
                fdh fdhVar2 = (fdh) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    fdhVar = fdhVar2;
                    if (fdhVar != null) {
                        g(fdhVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (fdhVar != null) {
                g(fdhVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        g((fdh) yheVar);
        return this;
    }

    public final fdh f() {
        fdh fdhVar = new fdh(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        fdhVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        fdhVar.e = this.e;
        fdhVar.c = i2;
        return fdhVar;
    }

    public final void g(fdh fdhVar) {
        if (fdhVar == fdh.h) {
            return;
        }
        int i = fdhVar.c;
        if ((i & 1) == 1) {
            int i2 = fdhVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = fdhVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        this.b = this.b.f(fdhVar.b);
    }
}
