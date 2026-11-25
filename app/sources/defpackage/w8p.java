package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w8p implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x8p c;

    public /* synthetic */ w8p(x8p x8pVar, byte b) {
        this.b = b;
        this.c = x8pVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        y8p y8pVar;
        boolean z;
        byte b = this.b;
        x8p x8pVar = this.c;
        switch (b) {
            case 0:
                List list = (List) obj;
                b6x b6xVar = x8pVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((y8p) b6xVar.U4()).getClass();
                    ga6 ga6Var = x8pVar.g;
                    y8pVar = (y8p) b6xVar.U4();
                    z = !list.isEmpty();
                    ga6Var.getClass();
                } while (!e6xVar.k(value, ga6.m(y8pVar, list, z)));
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    Continuation continuation2 = null;
                    tfj.i(x8pVar.m, "ParkDetailsViewModel", "User does not have access to downloads, closing park details", null, 12);
                    dl20 dl20Var = x8pVar.d;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    o8p o8pVar = o8p.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(o8pVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) o8pVar, continuation2, (byte) 29), 3);
                }
                break;
        }
        return Unit.a;
    }
}
