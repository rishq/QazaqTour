package defpackage;

import kotlin.Unit;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tlh extends hmh implements kfh {
    public final ulh f;

    public tlh(ulh ulhVar) {
        this.f = ulhVar;
    }

    @Override // defpackage.emh
    public final omh H() {
        return this.f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalCallableAccessException {
        ((tlh) this.f.p.getValue()).call(obj);
        return Unit.a;
    }

    @Override // defpackage.wfh
    public final dgh s() {
        return this.f;
    }
}
