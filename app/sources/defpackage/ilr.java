package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ilr extends rhe {
    public int e;
    public int f;
    public List g;
    public List h;
    public List i;
    public List j;

    public static ilr h() {
        ilr ilrVar = new ilr();
        ilrVar.f = 6;
        List list = Collections.EMPTY_LIST;
        ilrVar.g = list;
        ilrVar.h = list;
        ilrVar.i = list;
        ilrVar.j = list;
        return ilrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        jlr jlrVarI = i();
        if (jlrVarI.a()) {
            return jlrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        ilr ilrVar = new ilr();
        ilrVar.f = 6;
        List list = Collections.EMPTY_LIST;
        ilrVar.g = list;
        ilrVar.h = list;
        ilrVar.i = list;
        ilrVar.j = list;
        ilrVar.j(i());
        return ilrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        jlr jlrVar = null;
        try {
            try {
                jlr.m.getClass();
                j(new jlr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                jlr jlrVar2 = (jlr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    jlrVar = jlrVar2;
                    if (jlrVar != null) {
                        j(jlrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (jlrVar != null) {
                j(jlrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        j((jlr) yheVar);
        return this;
    }

    public final jlr i() {
        jlr jlrVar = new jlr(this);
        int i = this.e;
        int i2 = (i & 1) != 1 ? 0 : 1;
        jlrVar.e = this.f;
        if ((i & 2) == 2) {
            this.g = Collections.unmodifiableList(this.g);
            i = this.e & (-3);
            this.e = i;
        }
        jlrVar.f = this.g;
        if ((i & 4) == 4) {
            this.h = Collections.unmodifiableList(this.h);
            i = this.e & (-5);
            this.e = i;
        }
        jlrVar.g = this.h;
        if ((i & 8) == 8) {
            this.i = Collections.unmodifiableList(this.i);
            i = this.e & (-9);
            this.e = i;
        }
        jlrVar.h = this.i;
        if ((i & 16) == 16) {
            this.j = Collections.unmodifiableList(this.j);
            this.e &= -17;
        }
        jlrVar.i = this.j;
        jlrVar.d = i2;
        return jlrVar;
    }

    public final void j(jlr jlrVar) {
        if (jlrVar == jlr.l) {
            return;
        }
        if ((jlrVar.d & 1) == 1) {
            int i = jlrVar.e;
            this.e = 1 | this.e;
            this.f = i;
        }
        if (!jlrVar.f.isEmpty()) {
            if (this.g.isEmpty()) {
                this.g = jlrVar.f;
                this.e &= -3;
            } else {
                if ((this.e & 2) != 2) {
                    this.g = new ArrayList(this.g);
                    this.e |= 2;
                }
                this.g.addAll(jlrVar.f);
            }
        }
        if (!jlrVar.g.isEmpty()) {
            if (this.h.isEmpty()) {
                this.h = jlrVar.g;
                this.e &= -5;
            } else {
                if ((this.e & 4) != 4) {
                    this.h = new ArrayList(this.h);
                    this.e |= 4;
                }
                this.h.addAll(jlrVar.g);
            }
        }
        if (!jlrVar.h.isEmpty()) {
            if (this.i.isEmpty()) {
                this.i = jlrVar.h;
                this.e &= -9;
            } else {
                if ((this.e & 8) != 8) {
                    this.i = new ArrayList(this.i);
                    this.e |= 8;
                }
                this.i.addAll(jlrVar.h);
            }
        }
        if (!jlrVar.i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = jlrVar.i;
                this.e &= -17;
            } else {
                if ((this.e & 16) != 16) {
                    this.j = new ArrayList(this.j);
                    this.e |= 16;
                }
                this.j.addAll(jlrVar.i);
            }
        }
        g(jlrVar);
        this.b = this.b.f(jlrVar.c);
    }
}
