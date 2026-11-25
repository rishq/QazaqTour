package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class hmh extends emh implements jfh {
    public final xvh d;
    public final xvh e;

    public hmh() {
        f2i f2iVar = f2i.PUBLICATION;
        this.d = myh.a(f2iVar, new gmh(this, (byte) 0));
        this.e = myh.a(f2iVar, new gmh(this, (byte) 1));
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return CollectionsKt.t0(H().a(), this.d.getValue());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hmh) && Intrinsics.f(H(), ((hmh) obj).H());
    }

    @Override // defpackage.aeh
    public final String getName() {
        return u.o(new StringBuilder("<set-"), H().g.b, '>');
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return CollectionsKt.t0(H().getParameters(), this.d.getValue());
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return h2x.e;
    }

    public final int hashCode() {
        return H().hashCode();
    }

    public final String toString() {
        return "setter of " + H();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.e.getValue();
    }
}
