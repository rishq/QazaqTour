package defpackage;

import android.content.Context;
import android.content.Intent;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.ui.referral.ReferralActivity;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o36 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vhi c;

    public /* synthetic */ o36(vhi vhiVar, byte b) {
        this.b = b;
        this.c = vhiVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        vhi vhiVar = this.c;
        switch (b) {
            case 0:
                b66 b66Var = (b66) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                b66Var.getClass();
                return b66Var.g ? a.c(new u3n(if0.Connect, (oy5) vhiVar.j, (l8i) vhiVar.e, false, (z85) vhiVar.k)) : y9a.b;
            case 1:
                ((Long) obj).getClass();
                ((w56) vhiVar.d).m.b(y56.a);
                return Unit.a;
            case 2:
                ((Long) obj).getClass();
                ((w56) vhiVar.d).m.b(x56.a);
                return Unit.a;
            default:
                ((Long) obj).getClass();
                ((hz0) vhiVar.h).b(new q0h(wj0.Connect));
                hn hnVar = (hn) vhiVar.l;
                Context context = (Context) vhiVar.c;
                ((in) hnVar).getClass();
                v2y v2yVar = gn.a;
                int i = ReferralActivity.r;
                context.startActivity(new Intent(context, (Class<?>) ReferralActivity.class));
                return Unit.a;
        }
    }
}
