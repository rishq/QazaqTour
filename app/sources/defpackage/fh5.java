package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fh5 extends xp implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fh5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object value;
        xr10 xr10Var;
        uz5 connection;
        switch (this.b) {
            case 0:
                ((gh5) this.receiver).a((rk5) obj, ((Number) obj2).intValue());
                break;
            default:
                f36 f36Var = (f36) obj;
                tr10 tr10Var = (tr10) this.receiver;
                if (!(f36Var instanceof f36.c)) {
                    tr10Var.getClass();
                } else if (((Boolean) tr10Var.f.b.getValue()).booleanValue()) {
                    y.e("UserConnectionsCache", "Updating a patch for user " + f36Var.getUserRemoteId() + " to connections cache");
                    e6x e6xVar = tr10Var.c;
                    do {
                        value = e6xVar.getValue();
                        xr10Var = (xr10) value;
                        connection = ((f36.c) f36Var).getConnection();
                        xr10Var.getClass();
                        connection.getClass();
                    } while (!e6xVar.k(value, new xr10(sjk.i(xr10Var.b, new Pair(Long.valueOf(connection.getUser().getRemoteId()), connection)))));
                }
                break;
        }
        return Unit.a;
    }
}
