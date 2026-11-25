package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fh10 implements add {
    public final /* synthetic */ e6x b;
    public final /* synthetic */ dls c;
    public final /* synthetic */ dls d;
    public final /* synthetic */ long e;

    public fh10(e6x e6xVar, dls dlsVar, dls dlsVar2, long j) {
        this.b = e6xVar;
        this.c = dlsVar;
        this.d = dlsVar2;
        this.e = j;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        qil qilVar = (qil) obj;
        this.b.m(null, new wh10(new qil(qilVar.a + this.c.b, this.d.b, this.e, qilVar.d)));
        return Unit.a;
    }
}
