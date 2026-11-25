package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ged implements ycd {
    public final /* synthetic */ ycd b;
    public final /* synthetic */ int c;

    public ged(ycd ycdVar, int i) {
        this.b = ycdVar;
        this.c = i;
    }

    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        Object objCollect = this.b.collect(new ied(new cls(), this.c, addVar), continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }
}
