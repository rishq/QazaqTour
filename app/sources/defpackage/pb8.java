package defpackage;

import android.database.SQLException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dc8 c;
    public final /* synthetic */ List d;

    public /* synthetic */ pb8(dc8 dc8Var, List list, byte b) {
        this.b = b;
        this.c = dc8Var;
        this.d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        List list = this.d;
        dc8 dc8Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                tb60 tb60Var = dc8Var.U;
                List list2 = list;
                tb60Var.getClass();
                if (list2 != null) {
                    for (Object obj2 : list2) {
                        try {
                            ((u84) tb60Var.c).E(ofuVar, obj2);
                        } catch (SQLException e) {
                            tb60.B(e);
                            ((zi3) tb60Var.d).F(ofuVar, obj2);
                        }
                    }
                }
                break;
            default:
                ofuVar.getClass();
                dc8Var.m.D(ofuVar, list);
                break;
        }
        return Unit.a;
    }
}
