package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f6s {
    public g6s a;
    public int b;
    public rce c;
    public Function2 d;
    public int e;
    public ugl f;
    public nhl g;

    public f6s(g6s g6sVar) {
        this.a = g6sVar;
    }

    public final boolean a() {
        if (this.a != null) {
            rce rceVar = this.c;
            if (rceVar != null ? rceVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final uzg b(Object obj) {
        uzg uzgVarB;
        g6s g6sVar = this.a;
        return (g6sVar == null || (uzgVarB = g6sVar.b(this, obj)) == null) ? uzg.IGNORED : uzgVarB;
    }

    public final void c() {
        g6s g6sVar = this.a;
        if (g6sVar != null) {
            g6sVar.a();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void e(Function2 function2) {
        this.d = function2;
    }
}
