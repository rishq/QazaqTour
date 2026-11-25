package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k6h extends i6h implements yfh, xfh {
    public final xvh d = myh.a(f2i.PUBLICATION, new a6h(this, 1));
    public final l6h e;

    public k6h(l6h l6hVar) {
        this.e = l6hVar;
    }

    @Override // defpackage.i6h
    public final l6h E() {
        return this.e;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return this.e.a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k6h) {
            return Intrinsics.f(this.e, ((k6h) obj).e);
        }
        return false;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<get-" + this.e.getName() + '>';
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return this.e.getParameters();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return this.e.getReturnType();
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.e.get();
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.e;
    }

    public final String toString() {
        return "getter of " + this.e;
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.d.getValue();
    }
}
