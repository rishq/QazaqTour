package defpackage;

import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bs10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserContentListActivity c;

    public /* synthetic */ bs10(UserContentListActivity userContentListActivity, byte b) {
        this.b = b;
        this.c = userContentListActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        byte b = this.b;
        Continuation continuation = null;
        UserContentListActivity userContentListActivity = this.c;
        switch (b) {
            case 0:
                int i = UserContentListActivity.Q;
                b020 b020VarK = userContentListActivity.K();
                e020 e020VarE6 = b020.E6((f020) b020VarK.s.b.getValue());
                if (e020VarE6 != null) {
                    ry10 ry10Var = b020VarK.o;
                    ry10Var.getClass();
                    ofy ofyVar = ry10Var.b;
                    caz cazVar = ry10.c;
                    ofyVar.f(cazVar);
                    try {
                        laz lazVar = new laz(ofyVar, cazVar);
                        gk0 gk0Var = gk0.ListDetailOverflow;
                        List list = e020VarE6.e;
                        sji sjiVar = e020VarE6.a;
                        lazVar.a(new tz0(new cz9(gk0Var, Long.valueOf(list.size()), ry10.a(sjiVar), ry10.c(sjiVar), Boolean.valueOf(ry10Var.d(sjiVar)), ry10Var.e(sjiVar))));
                        ofyVar.c(cazVar);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                    break;
                }
                sji sjiVarI = userContentListActivity.I();
                if (sjiVarI != null) {
                    ln1.f0(vbh.B(userContentListActivity.getLifecycle()), null, null, new qh10(userContentListActivity, sjiVarI, continuation, (byte) 4), 3);
                }
                return Unit.a;
            case 1:
                int i2 = UserContentListActivity.Q;
                ofy ofyVar2 = userContentListActivity.K().o.b;
                caz cazVar2 = ry10.c;
                ofyVar2.f(cazVar2);
                try {
                    new laz(ofyVar2, cazVar2).a(new tz0(new fen(wn0.ExploreTrails, yn0.List, ao0.NoContent, null, 17)));
                    ofyVar2.c(cazVar2);
                    gn.d(userContentListActivity);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar2.e(cazVar2);
                    throw e2;
                }
            case 2:
                int i3 = UserContentListActivity.Q;
                el20 el20Var = userContentListActivity.s;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                int i4 = UserContentListActivity.Q;
                el20 el20Var2 = userContentListActivity.s;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                int i5 = UserContentListActivity.Q;
                return new jdb(userContentListActivity, (byte) 2);
        }
    }
}
