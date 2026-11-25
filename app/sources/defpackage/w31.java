package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lw31;", "Lw7l;", "Lm31;", "La41;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w31 extends w7l {
    public final /* synthetic */ a41 c;

    public w31(a41 a41Var) {
        this.c = a41Var;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new m31(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "rootModifier";
    }
}
