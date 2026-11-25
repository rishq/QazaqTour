package defpackage;

import io.opentelemetry.api.incubator.trace.ExtendedSpanBuilder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class o5c extends m1v implements ExtendedSpanBuilder {
    @Override // defpackage.m1v, defpackage.ztw
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ExtendedSpanBuilder c() {
        super.c();
        return this;
    }

    @Override // defpackage.m1v, defpackage.ztw
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ExtendedSpanBuilder t(ri6 ri6Var) {
        this.f = ri6Var;
        return this;
    }

    @Override // defpackage.m1v, defpackage.ztw
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ExtendedSpanBuilder m(tuw tuwVar) {
        if (tuwVar == null) {
            return this;
        }
        this.g = tuwVar;
        return this;
    }

    @Override // defpackage.m1v, defpackage.ztw
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ExtendedSpanBuilder h(long j) {
        super.h(j);
        return this;
    }
}
