package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nco implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OtherUserReviewsFragment c;

    public /* synthetic */ nco(OtherUserReviewsFragment otherUserReviewsFragment, byte b) {
        this.b = b;
        this.c = otherUserReviewsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = this.b;
        Object[] objArr = 0;
        OtherUserReviewsFragment otherUserReviewsFragment = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = OtherUserReviewsFragment.u;
                otherUserReviewsFragment.b0().B();
                tmt tmtVar = (tmt) otherUserReviewsFragment.l.getValue();
                b6x b6xVar = tmtVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((jnt) b6xVar.U4()).getClass();
                    tmtVar.e.getClass();
                } while (!e6xVar.k(value, new jnt(new LinkedHashMap())));
                e6x e6xVar2 = tmtVar.q;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                e6xVar2.getClass();
                e6xVar2.m(null, aaaVar);
                ((fgt) otherUserReviewsFragment.k.getValue()).C6();
                return ln1.f0(nn1.H(otherUserReviewsFragment), null, null, new wdj((Object) otherUserReviewsFragment, (Continuation) (objArr == true ? 1 : 0), (byte) 27), 3);
            case 1:
                dgh[] dghVarArr2 = OtherUserReviewsFragment.u;
                ((fgt) otherUserReviewsFragment.k.getValue()).C6();
                return Unit.a;
            case 2:
                dgh[] dghVarArr3 = OtherUserReviewsFragment.u;
                el20 el20Var = otherUserReviewsFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                dgh[] dghVarArr4 = OtherUserReviewsFragment.u;
                el20 el20Var2 = otherUserReviewsFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                dgh[] dghVarArr5 = OtherUserReviewsFragment.u;
                Bundle arguments = otherUserReviewsFragment.getArguments();
                if (arguments != null) {
                    return Long.valueOf(arguments.getLong("user remote id key"));
                }
                k530.f("user remote id key is required");
                return null;
            case 5:
                dgh[] dghVarArr6 = OtherUserReviewsFragment.u;
                l8i viewLifecycleOwner = otherUserReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Context contextRequireContext = otherUserReviewsFragment.requireContext();
                contextRequireContext.getClass();
                z85 z85Var = otherUserReviewsFragment.i;
                if (z85Var != null) {
                    return new qst(viewLifecycleOwner, contextRequireContext, z85Var, false, 0.0f).b(new nco(otherUserReviewsFragment, (byte) 8));
                }
                Intrinsics.l("nullStateAnalyticsLogger");
                throw null;
            case 6:
                dgh[] dghVarArr7 = OtherUserReviewsFragment.u;
                l8i viewLifecycleOwner2 = otherUserReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                Context contextRequireContext2 = otherUserReviewsFragment.requireContext();
                contextRequireContext2.getClass();
                z85 z85Var2 = otherUserReviewsFragment.i;
                if (z85Var2 != null) {
                    return new qst(viewLifecycleOwner2, contextRequireContext2, z85Var2, false, 0.0f).c(new nco(otherUserReviewsFragment, (byte) 9));
                }
                Intrinsics.l("nullStateAnalyticsLogger");
                throw null;
            case 7:
                dgh[] dghVarArr8 = OtherUserReviewsFragment.u;
                l8i viewLifecycleOwner3 = otherUserReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                Context contextRequireContext3 = otherUserReviewsFragment.requireContext();
                contextRequireContext3.getClass();
                z85 z85Var3 = otherUserReviewsFragment.i;
                if (z85Var3 != null) {
                    return new qst(viewLifecycleOwner3, contextRequireContext3, z85Var3, false, 0.0f).a(new nco(otherUserReviewsFragment, (byte) 1));
                }
                Intrinsics.l("nullStateAnalyticsLogger");
                throw null;
            case 8:
                dgh[] dghVarArr9 = OtherUserReviewsFragment.u;
                q activity = otherUserReviewsFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.w();
                }
                return Unit.a;
            default:
                dgh[] dghVarArr10 = OtherUserReviewsFragment.u;
                ((fgt) otherUserReviewsFragment.k.getValue()).C6();
                return Unit.a;
        }
    }
}
