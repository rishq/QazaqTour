package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.content.ListId;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zt6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ du6 c;

    public /* synthetic */ zt6(du6 du6Var, byte b) {
        this.b = b;
        this.c = du6Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        du6 du6Var = this.c;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("CreateListFragmentViewModel", "Error while updating list", th);
                hpr hprVar = du6Var.n;
                du6Var.g.getClass();
                hprVar.g(new u6o(R.string.failure_unknown_error));
                break;
            case 1:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                y.b("CreateListFragmentViewModel", "Error while creating list", th2);
                hpr hprVar2 = du6Var.n;
                du6Var.g.getClass();
                hprVar2.g(new u6o(R.string.failure_unknown_error));
                break;
            default:
                fy10 fy10Var = (fy10) obj;
                hpr hprVar3 = du6Var.n;
                xt6 xt6Var = du6Var.g;
                ListId listId = new ListId(fy10Var.getRemoteId(), fy10Var.getLocalId());
                xt6Var.getClass();
                hprVar3.g(new ifi(listId));
                du6Var.i.s(p2y.ListCreated);
                break;
        }
        return Unit.a;
    }
}
