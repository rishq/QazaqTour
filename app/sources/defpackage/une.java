package defpackage;

import com.qazaqtour.infra.db.database.user.UserDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class une extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ vge i;
    public final /* synthetic */ long j;
    public final /* synthetic */ double k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ double n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public une(vge vgeVar, long j, double d, double d2, double d3, double d4, Continuation continuation) {
        super(2, continuation);
        this.i = vgeVar;
        this.j = j;
        this.k = d;
        this.l = d2;
        this.m = d3;
        this.n = d4;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new une(this.i, this.j, this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((une) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            vge vgeVar = this.i;
            bvt bvtVar = ((UserDatabase) vgeVar.c).C().a;
            final long j = this.j;
            final double d = this.k;
            final double d2 = this.l;
            final double d3 = this.m;
            final double d4 = this.n;
            List list = (List) khg.x0(bvtVar, true, false, new Function1() { // from class: or7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) throws Exception {
                    long j2 = j;
                    double d5 = d;
                    double d6 = d2;
                    double d7 = d3;
                    double d8 = d4;
                    ofu ofuVar = (ofu) obj2;
                    ofuVar.getClass();
                    ufu ufuVarI1 = ofuVar.i1("\n        SELECT m._id\n        FROM maps m\n        INNER JOIN locations l ON m.location_id = l._id\n        WHERE m.type = \"map\"\n            AND m.trail_id <= 0\n            AND m.user_id = ?\n            AND m.is_marked_for_deletion <> 1\n            AND l.lat >= ?\n            AND l.lat <= ?\n            AND l.lng >= ?\n            AND l.lng <= ?\n        ");
                    try {
                        ufuVarI1.p(1, j2);
                        ufuVarI1.s(d5, 2);
                        ufuVarI1.s(d6, 3);
                        ufuVarI1.s(d7, 4);
                        ufuVarI1.s(d8, 5);
                        ArrayList arrayList = new ArrayList();
                        while (ufuVarI1.g1()) {
                            arrayList.add(Long.valueOf(ufuVarI1.getLong(0)));
                        }
                        ufuVarI1.close();
                        return arrayList;
                    } catch (Throwable th) {
                        ufuVarI1.close();
                        throw th;
                    }
                }
            });
            if (list.isEmpty()) {
                return y9a.b;
            }
            sfk sfkVar = (sfk) vgeVar.d;
            sfkVar.getClass();
            rew rewVar = new rew(new qbc(list, sfkVar, true), (byte) 0);
            this.h = true;
            obj = p45.n(rewVar, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        obj.getClass();
        return obj;
    }
}
