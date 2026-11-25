package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.reviews.ThirdPartyReviewsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hqy implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ThirdPartyReviewsFragment c;

    public /* synthetic */ hqy(ThirdPartyReviewsFragment thirdPartyReviewsFragment, byte b) {
        this.b = b;
        this.c = thirdPartyReviewsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 1;
        ThirdPartyReviewsFragment thirdPartyReviewsFragment = this.c;
        switch (b) {
            case 0:
                wvh wvhVar = thirdPartyReviewsFragment.h;
                if (wvhVar != null) {
                    return (z85) wvhVar.get();
                }
                Intrinsics.l("lazyNullStateAnalyticsLogger");
                throw null;
            case 1:
                w5u w5uVar = ThirdPartyReviewsFragment.t;
                ((fgt) thirdPartyReviewsFragment.j.getValue()).C6();
                return Unit.a;
            case 2:
                w5u w5uVar2 = ThirdPartyReviewsFragment.t;
                ((fgt) thirdPartyReviewsFragment.j.getValue()).C6();
                return Unit.a;
            case 3:
                w5u w5uVar3 = ThirdPartyReviewsFragment.t;
                el20 el20Var = thirdPartyReviewsFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                w5u w5uVar4 = ThirdPartyReviewsFragment.t;
                el20 el20Var2 = thirdPartyReviewsFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 5:
                w5u w5uVar5 = ThirdPartyReviewsFragment.t;
                Bundle arguments = thirdPartyReviewsFragment.getArguments();
                if (arguments != null) {
                    return Long.valueOf(arguments.getLong("user remote id key"));
                }
                k530.f("user remote id key is required");
                return null;
            case 6:
                w5u w5uVar6 = ThirdPartyReviewsFragment.t;
                l8i viewLifecycleOwner = thirdPartyReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Context contextRequireContext = thirdPartyReviewsFragment.requireContext();
                contextRequireContext.getClass();
                z85 z85Var = (z85) thirdPartyReviewsFragment.i.getValue();
                float fFloatValue = ((Number) thirdPartyReviewsFragment.s.getValue()).floatValue();
                new qst(viewLifecycleOwner, contextRequireContext, z85Var, false, fFloatValue);
                String string = contextRequireContext.getString(R.string.no_reviews_yet);
                pen penVar = new pen(R.drawable.illustration_denali_dandelion, string, sh5.p(contextRequireContext, R.string.reviews_third_party_null_state_message, string), (String) null, fFloatValue, 0.0f, 88);
                z85Var.a(if0.ThirdPartyProfileReviews, kf0.NoContent);
                return new oen(viewLifecycleOwner, penVar, nen.c, qst.f);
            case 7:
                w5u w5uVar7 = ThirdPartyReviewsFragment.t;
                l8i viewLifecycleOwner2 = thirdPartyReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                Context contextRequireContext2 = thirdPartyReviewsFragment.requireContext();
                contextRequireContext2.getClass();
                return new qst(viewLifecycleOwner2, contextRequireContext2, (z85) thirdPartyReviewsFragment.i.getValue(), false, ((Number) thirdPartyReviewsFragment.s.getValue()).floatValue()).c(new hqy(thirdPartyReviewsFragment, b2));
            case 8:
                w5u w5uVar8 = ThirdPartyReviewsFragment.t;
                l8i viewLifecycleOwner3 = thirdPartyReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                Context contextRequireContext3 = thirdPartyReviewsFragment.requireContext();
                contextRequireContext3.getClass();
                return new qst(viewLifecycleOwner3, contextRequireContext3, (z85) thirdPartyReviewsFragment.i.getValue(), false, ((Number) thirdPartyReviewsFragment.s.getValue()).floatValue()).a(new hqy(thirdPartyReviewsFragment, b3));
            case 9:
                w5u w5uVar9 = ThirdPartyReviewsFragment.t;
                return Float.valueOf(thirdPartyReviewsFragment.getResources().getDimension(R.dimen.space_56));
            default:
                ThirdPartyReviewsFragment thirdPartyReviewsFragment2 = this.c;
                zn2 zn2Var = thirdPartyReviewsFragment2.o;
                g7 g7Var = thirdPartyReviewsFragment2.k;
                w5u w5uVar10 = ThirdPartyReviewsFragment.t;
                w7f w7fVar = new w7f();
                zn2 zn2Var2 = thirdPartyReviewsFragment2.m;
                dgh[] dghVarArr = ThirdPartyReviewsFragment.u;
                dgh dghVar = dghVarArr[1];
                zn2Var2.getClass();
                dghVar.getClass();
                zn2Var2.d = w7fVar;
                ((kst) thirdPartyReviewsFragment2.l.getValue(thirdPartyReviewsFragment2, dghVarArr[0])).b.setAdapter((w7f) zn2Var2.getValue(thirdPartyReviewsFragment2, dghVarArr[1]));
                b8v b8vVar = new b8v();
                zn2 zn2Var3 = thirdPartyReviewsFragment2.n;
                dgh dghVar2 = dghVarArr[2];
                zn2Var3.getClass();
                dghVar2.getClass();
                zn2Var3.d = b8vVar;
                ((w7f) zn2Var2.getValue(thirdPartyReviewsFragment2, dghVarArr[1])).a(thirdPartyReviewsFragment2.a0());
                tnt tntVar = thirdPartyReviewsFragment2.g;
                if (tntVar == null) {
                    Intrinsics.l("reviewPagingFactory");
                    throw null;
                }
                tmt tmtVar = (tmt) g7Var.getValue();
                ThirdPartyReviewsFragment thirdPartyReviewsFragment3 = ((mqy) tntVar.b).b;
                l8i viewLifecycleOwner4 = thirdPartyReviewsFragment3.getViewLifecycleOwner();
                viewLifecycleOwner4.getClass();
                pjt pjtVar = pjt.EditViaProfile;
                pjtVar.getClass();
                umt umtVar = new umt(pjtVar, viewLifecycleOwner4, tmtVar);
                lus lusVar = new lus((byte) 6);
                m7i lifecycle = thirdPartyReviewsFragment3.getViewLifecycleOwner().getLifecycle();
                Context context = ((mqy) tntVar.c).b.getContext();
                context.getClass();
                Integer numValueOf = Integer.valueOf(R.dimen.space_16);
                l75 l75Var = (l75) tntVar.d;
                l8i viewLifecycleOwner5 = thirdPartyReviewsFragment3.getViewLifecycleOwner();
                viewLifecycleOwner5.getClass();
                lyo lyoVar = new lyo(lifecycle, vmt.a, umtVar, lusVar, context, new skd(vbh.B(viewLifecycleOwner5.getLifecycle()), l75Var.a, l75Var.b, "ReviewsTabFragment"), numValueOf, numValueOf, 256);
                dgh dghVar3 = dghVarArr[3];
                zn2Var.getClass();
                dghVar3.getClass();
                zn2Var.d = lyoVar;
                l8i viewLifecycleOwner6 = thirdPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner6.getClass();
                ((w7f) zn2Var2.getValue(thirdPartyReviewsFragment2, dghVarArr[1])).a(new oyo(viewLifecycleOwner6, (a5) zn2Var.getValue(thirdPartyReviewsFragment2, dghVarArr[3]), new cn40(5, new fmy((byte) 5)), new lqw((Object) thirdPartyReviewsFragment2, (byte) 14), null));
                l8i viewLifecycleOwner7 = thirdPartyReviewsFragment2.getViewLifecycleOwner();
                viewLifecycleOwner7.getClass();
                un8 un8Var = new un8(viewLifecycleOwner7);
                g1s g1sVar = ((fgt) thirdPartyReviewsFragment2.j.getValue()).c.d;
                k7i k7iVar = k7i.STARTED;
                Continuation continuation = null;
                ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new djq(un8Var, k7iVar, (ycd) g1sVar, continuation, (Object) thirdPartyReviewsFragment2, (byte) 26), 3);
                ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new kqy(un8Var, k7iVar, ((tmt) g7Var.getValue()).u, continuation, thirdPartyReviewsFragment2, (byte) 0), 3);
                ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new kqy(un8Var, k7iVar, ((tmt) g7Var.getValue()).d.e, continuation, thirdPartyReviewsFragment2, (byte) 1), 3);
                return Unit.a;
        }
    }
}
