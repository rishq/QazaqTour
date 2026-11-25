package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class moc extends vb3 {
    public final tpc e;
    public final ooc f;
    public final ulc g;
    public final l8i h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public moc(long j, tpc tpcVar, ooc oocVar, ulc ulcVar, l8i l8iVar) {
        super(j);
        l8iVar.getClass();
        this.e = tpcVar;
        this.f = oocVar;
        this.g = ulcVar;
        this.h = l8iVar;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [loc] */
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        koc kocVar = (koc) dj20Var;
        kocVar.getClass();
        tpc tpcVar = this.e;
        if (!(tpcVar instanceof opc)) {
            if (!(tpcVar instanceof apc)) {
                k530.a();
                return;
            }
            apc apcVar = (apc) tpcVar;
            kocVar.v(apcVar.c);
            kocVar.u(apcVar.d);
            return;
        }
        opc opcVar = (opc) tpcVar;
        List list = opcVar.d;
        Context context = kocVar.d.getContext();
        context.getClass();
        final byte b = 0;
        final byte b2 = 1;
        SpannableString spannableStringT = ofj.t(list, context, new Function1(this) { // from class: loc
            public final /* synthetic */ moc c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b;
                moc mocVar = this.c;
                switch (b3) {
                    case 0:
                        mocVar.f.z(new y60(0L, ((v30) obj).a, new x60(null, null), 0L), null, false);
                        break;
                    default:
                        prj.f(mocVar.g, new yrj(((Long) obj).longValue(), 0L), false, 6);
                        break;
                }
                return Unit.a;
            }
        }, new Function1(this) { // from class: loc
            public final /* synthetic */ moc c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                moc mocVar = this.c;
                switch (b3) {
                    case 0:
                        mocVar.f.z(new y60(0L, ((v30) obj).a, new x60(null, null), 0L), null, false);
                        break;
                    default:
                        prj.f(mocVar.g, new yrj(((Long) obj).longValue(), 0L), false, 6);
                        break;
                }
                return Unit.a;
            }
        }, new lox(Integer.valueOf(R.string.list_item_type_separator), Integer.valueOf(R.style.DenaliText_Text100_Secondary)));
        kocVar.v(opcVar.c);
        kocVar.u(spannableStringT);
        kocVar.s.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_title_and_subtitle;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        moc mocVar = ub3Var instanceof moc ? (moc) ub3Var : null;
        return Intrinsics.f(mocVar != null ? mocVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = koc.x;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        koc kocVar = (koc) ek20.c(null, view, R.layout.feed_title_and_subtitle);
        s7j.U(kocVar, this.h);
        return kocVar;
    }
}
