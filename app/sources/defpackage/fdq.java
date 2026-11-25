package defpackage;

import android.content.Context;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fdq extends vb3 {
    public final qig e;
    public final tcn f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdq(qig qigVar, tcn tcnVar) {
        super(qigVar.a);
        qigVar.getClass();
        this.e = qigVar;
        this.f = tcnVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        List<String> listQ;
        String title;
        nan nanVar = (nan) dj20Var;
        nanVar.getClass();
        Context context = nanVar.d.getContext();
        context.getClass();
        qig qigVar = this.e;
        qigVar.getClass();
        t7n t7nVar = qigVar.b;
        if (!(t7nVar instanceof r7n)) {
            listQ = y9a.b;
        } else if (t7nVar instanceof o7n) {
            listQ = b3j.q(context, ((o7n) t7nVar).j);
        } else if (t7nVar instanceof l7n) {
            listQ = b3j.q(context, a.c(((l7n) t7nVar).g()));
        } else if (t7nVar instanceof n7n) {
            listQ = b3j.q(context, a.c(((n7n) t7nVar).g()));
        } else if (t7nVar instanceof k7n) {
            listQ = b3j.q(context, a.c(Long.valueOf(((k7n) t7nVar).i.getRemoteId())));
        } else if (t7nVar instanceof h7n) {
            listQ = b3j.q(context, a.c(Long.valueOf(((h7n) t7nVar).c)));
        } else {
            listQ = t7nVar instanceof g7n ? b3j.q(context, a.c(Long.valueOf(((g7n) t7nVar).d))) : y9a.b;
        }
        r7n r7nVar = t7nVar instanceof r7n ? (r7n) t7nVar : null;
        if (r7nVar == null || (title = r7nVar.getTitle()) == null) {
            title = "";
        }
        o7n o7nVar = t7nVar instanceof o7n ? (o7n) t7nVar : null;
        String str = o7nVar != null ? o7nVar.f : "";
        int i2 = !qigVar.e ? 0 : 4;
        nanVar.w.setUserProfileImages(listQ);
        nanVar.t.setText(title);
        nanVar.v.setText(str);
        nanVar.u.setVisibility(i2);
        nanVar.s.setOnClickListener(new edq(this, (byte) 0));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_row_pinned_follow_request;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        fdq fdqVar = ub3Var instanceof fdq ? (fdq) ub3Var : null;
        return Intrinsics.f(fdqVar != null ? fdqVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = nan.x;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        nan nanVar = (nan) ek20.c(null, view, R.layout.notification_row_pinned_follow_request);
        s7j.U(nanVar, this.f.a());
        return nanVar;
    }
}
