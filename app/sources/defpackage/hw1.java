package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hw1 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fc3 c;

    public /* synthetic */ hw1(fc3 fc3Var, byte b) {
        this.b = b;
        this.c = fc3Var;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        fc3 fc3Var = this.c;
        switch (b) {
            case 0:
                ((nqw) fc3Var.c).setValue(Boolean.TRUE);
                break;
            default:
                ((nqw) fc3Var.c).setValue(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
