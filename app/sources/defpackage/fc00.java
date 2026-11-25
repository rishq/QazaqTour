package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fc00 implements ki00 {
    public final m7j a;
    public final jft b;

    public fc00(m7j m7jVar, jft jftVar) {
        m7jVar.getClass();
        jftVar.getClass();
        this.a = m7jVar;
        this.b = jftVar;
    }

    @Override // defpackage.ki00
    public final Object a(b80 b80Var, oi00 oi00Var) {
        List reviews = ((jc00) b80Var).a.getReviews();
        if (reviews != null) {
            List<bmt> list = reviews;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (bmt bmtVar : list) {
                this.b.getClass();
                arrayList.add(jft.b(bmtVar));
            }
            Object objI = this.a.i(arrayList, oi00Var);
            if (objI == vo6.COROUTINE_SUSPENDED) {
                return objI;
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ki00
    public final String getName() {
        return "TrailPageApiModelReviewsComponentWriter";
    }
}
