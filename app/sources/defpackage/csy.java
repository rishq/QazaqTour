package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class csy implements add {
    public final Throwable b;

    public csy(Throwable th) {
        this.b = th;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        throw this.b;
    }
}
