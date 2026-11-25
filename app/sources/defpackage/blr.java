package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class blr extends mhe implements r1l {
    public int c;
    public int d;
    public List e;

    @Override // defpackage.mhe
    public final s4 c() {
        clr clrVarF = f();
        if (clrVarF.a()) {
            return clrVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        blr blrVar = new blr();
        blrVar.e = Collections.EMPTY_LIST;
        blrVar.g(f());
        return blrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        clr clrVar = null;
        try {
            try {
                clr.i.getClass();
                g(new clr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                clr clrVar2 = (clr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    clrVar = clrVar2;
                    if (clrVar != null) {
                        g(clrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (clrVar != null) {
                g(clrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        g((clr) yheVar);
        return this;
    }

    public final clr f() {
        clr clrVar = new clr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        clrVar.d = this.d;
        if ((i & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        clrVar.e = this.e;
        clrVar.c = i2;
        return clrVar;
    }

    public final void g(clr clrVar) {
        if (clrVar == clr.h) {
            return;
        }
        if ((clrVar.c & 1) == 1) {
            int i = clrVar.d;
            this.c = 1 | this.c;
            this.d = i;
        }
        if (!clrVar.e.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = clrVar.e;
                this.c &= -3;
            } else {
                if ((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(clrVar.e);
            }
        }
        this.b = this.b.f(clrVar.b);
    }
}
