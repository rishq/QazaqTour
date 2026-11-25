package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t4n extends unh implements Function2 {
    public final /* synthetic */ w4n h;
    public final /* synthetic */ dni i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4n(w4n w4nVar, dni dniVar) {
        super(2);
        this.h = w4nVar;
        this.i = dniVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        k74 k74Var = (k74) obj;
        m4f m4fVar = (m4f) obj2;
        w4n w4nVar = this.h;
        bvh bvhVar = w4nVar.p;
        if (bvhVar.J()) {
            w4nVar.I = k74Var;
            w4nVar.H = m4fVar;
            cro snapshotObserver = ((a41) evh.a(bvhVar)).getSnapshotObserver();
            rdt rdtVar = w4n.O;
            snapshotObserver.a.d(w4nVar, ja1.D, this.i);
            w4nVar.L = false;
        } else {
            w4nVar.L = true;
        }
        return Unit.a;
    }
}
