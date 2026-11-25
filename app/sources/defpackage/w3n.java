package defpackage;

import android.content.Context;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w3n extends vb3 {
    public final mnc e;
    public final fpc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3n(long j, mnc mncVar, fpc fpcVar) {
        super(j);
        mncVar.getClass();
        this.e = mncVar;
        this.f = fpcVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        jen jenVar = (jen) dj20Var;
        jenVar.getClass();
        Context context = jenVar.d.getContext();
        String string = context.getString(R.string.feed_null_state_title);
        String strP = sh5.p(context, R.string.feed_null_state_message, string);
        String string2 = context.getString(R.string.connect_with_friends);
        string2.getClass();
        float dimension = context.getResources().getDimension(R.dimen.space_64);
        float dimension2 = context.getResources().getDimension(R.dimen.feed_null_state_bottom_margin);
        String string3 = this.f.c ? context.getString(R.string.connect_later) : "";
        string3.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_shroom, string, strP, string2, string3, dimension, dimension2);
        final byte b = 0;
        final byte b2 = 1;
        nen nenVar = new nen(new zqi(new Function0(this) { // from class: v3n
            public final /* synthetic */ w3n c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                w3n w3nVar = this.c;
                switch (b3) {
                    case 0:
                        mnc mncVar = w3nVar.e;
                        hz0 hz0Var = mncVar.j;
                        kf0 kf0Var = kf0.NoContent;
                        gf0 gf0Var = gf0.ConnectWithFriends;
                        if0 if0Var = mncVar.o;
                        uo1 uo1VarA = mncVar.v.a();
                        hz0Var.b(new a95(gf0Var, if0Var, kf0Var, uo1VarA != null ? uo1VarA.getAnalyticsId() : null));
                        ((b55) mncVar.c.a).e();
                        break;
                    default:
                        b95 b95Var = w3nVar.e.e;
                        g0r g0rVar = b95Var.a;
                        long jP = b95Var.b.k.p();
                        g0rVar.getClass();
                        g0rVar.h("FEED_CONNECT_HEADER_SHOWN" + jP, true);
                        b95Var.c.g(Boolean.FALSE);
                        break;
                }
                return Unit.a;
            }
        }), new zqi(new Function0(this) { // from class: v3n
            public final /* synthetic */ w3n c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                w3n w3nVar = this.c;
                switch (b3) {
                    case 0:
                        mnc mncVar = w3nVar.e;
                        hz0 hz0Var = mncVar.j;
                        kf0 kf0Var = kf0.NoContent;
                        gf0 gf0Var = gf0.ConnectWithFriends;
                        if0 if0Var = mncVar.o;
                        uo1 uo1VarA = mncVar.v.a();
                        hz0Var.b(new a95(gf0Var, if0Var, kf0Var, uo1VarA != null ? uo1VarA.getAnalyticsId() : null));
                        ((b55) mncVar.c.a).e();
                        break;
                    default:
                        b95 b95Var = w3nVar.e.e;
                        g0r g0rVar = b95Var.a;
                        long jP = b95Var.b.k.p();
                        g0rVar.getClass();
                        g0rVar.h("FEED_CONNECT_HEADER_SHOWN" + jP, true);
                        b95Var.c.g(Boolean.FALSE);
                        break;
                }
                return Unit.a;
            }
        }));
        mnc mncVar = this.e;
        wic wicVar = mncVar.i;
        if0 if0Var = mncVar.o;
        uo1 uo1VarA = mncVar.v.a();
        wd0 analyticsId = uo1VarA != null ? uo1VarA.getAnalyticsId() : null;
        wicVar.getClass();
        if0Var.getClass();
        wicVar.a.b(new c95(if0Var, kf0.NoContent, analyticsId));
        ken kenVar = (ken) jenVar;
        kenVar.w = penVar;
        synchronized (kenVar) {
            kenVar.D |= 1;
        }
        kenVar.m(21);
        kenVar.p();
        kenVar.x = nenVar;
        synchronized (kenVar) {
            kenVar.D |= 2;
        }
        kenVar.m(16);
        kenVar.p();
        jenVar.t.setContent(u84.g);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state_community_activity;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        w3n w3nVar = ub3Var instanceof w3n ? (w3n) ub3Var : null;
        return Intrinsics.f(w3nVar != null ? w3nVar.f : null, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = jen.y;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        jen jenVar = (jen) ek20.c(null, view, R.layout.null_state_community_activity);
        s7j.U(jenVar, this.e.a());
        return jenVar;
    }
}
