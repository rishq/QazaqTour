package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b6h extends i6h implements kfh, jfh {
    public final xvh d;
    public final xvh e;
    public final c6h f;

    public b6h(c6h c6hVar) {
        f2i f2iVar = f2i.PUBLICATION;
        this.d = myh.a(f2iVar, new j6h(this, (byte) 0));
        this.e = myh.a(f2iVar, new j6h(this, (byte) 1));
        this.f = c6hVar;
    }

    @Override // defpackage.i6h
    public final l6h E() {
        return this.f;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return CollectionsKt.t0(this.f.a(), this.d.getValue());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b6h) {
            return Intrinsics.f(this.f, ((b6h) obj).f);
        }
        return false;
    }

    @Override // defpackage.aeh
    public final String getName() {
        return "<set-" + this.f.getName() + '>';
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return CollectionsKt.t0(this.f.getParameters(), this.d.getValue());
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return h2x.e;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalCallableAccessException {
        ((b6h) this.f.k.getValue()).call(obj);
        return Unit.a;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.f;
    }

    public final String toString() {
        return "setter of " + this.f;
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.e.getValue();
    }
}
