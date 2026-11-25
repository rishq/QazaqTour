package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hol implements add {
    public static final hol c = new hol(0);
    public static final hol d = new hol(1);
    public final /* synthetic */ byte b;

    public /* synthetic */ hol(byte b) {
        this.b = b;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                if (obj == null) {
                    return Unit.a;
                }
                rbc.f();
                return null;
            default:
                if (obj == null) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new ClassCastException();
        }
    }
}
