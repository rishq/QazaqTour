package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rlr extends rhe {
    public int e;
    public int f;
    public List g;

    public static rlr h() {
        rlr rlrVar = new rlr();
        rlrVar.g = Collections.EMPTY_LIST;
        return rlrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        slr slrVarI = i();
        if (slrVarI.a()) {
            return slrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        rlr rlrVar = new rlr();
        rlrVar.g = Collections.EMPTY_LIST;
        rlrVar.j(i());
        return rlrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        slr slrVar = null;
        try {
            try {
                slr.j.getClass();
                j(new slr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                slr slrVar2 = (slr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    slrVar = slrVar2;
                    if (slrVar != null) {
                        j(slrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (slrVar != null) {
                j(slrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        j((slr) yheVar);
        return this;
    }

    public final slr i() {
        slr slrVar = new slr(this);
        int i = this.e;
        int i2 = (i & 1) != 1 ? 0 : 1;
        slrVar.e = this.f;
        if ((i & 2) == 2) {
            this.g = Collections.unmodifiableList(this.g);
            this.e &= -3;
        }
        slrVar.f = this.g;
        slrVar.d = i2;
        return slrVar;
    }

    public final void j(slr slrVar) {
        if (slrVar == slr.i) {
            return;
        }
        if ((slrVar.d & 1) == 1) {
            int i = slrVar.e;
            this.e = 1 | this.e;
            this.f = i;
        }
        if (!slrVar.f.isEmpty()) {
            if (this.g.isEmpty()) {
                this.g = slrVar.f;
                this.e &= -3;
            } else {
                if ((this.e & 2) != 2) {
                    this.g = new ArrayList(this.g);
                    this.e |= 2;
                }
                this.g.addAll(slrVar.f);
            }
        }
        g(slrVar);
        this.b = this.b.f(slrVar.c);
    }
}
