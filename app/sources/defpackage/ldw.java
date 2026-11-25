package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ldw implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SingleCommunityFeedPostFragment c;

    public /* synthetic */ ldw(SingleCommunityFeedPostFragment singleCommunityFeedPostFragment, byte b) {
        this.b = b;
        this.c = singleCommunityFeedPostFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 1;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.c;
        switch (b) {
            case 0:
                usu usuVar = SingleCommunityFeedPostFragment.D;
                return ((pew) singleCommunityFeedPostFragment.g0().k.b.getValue()).a;
            case 1:
                usu usuVar2 = SingleCommunityFeedPostFragment.D;
                return Boolean.valueOf(!((f45) singleCommunityFeedPostFragment.d0().c.d.b.getValue()).d);
            case 2:
                usu usuVar3 = SingleCommunityFeedPostFragment.D;
                b350 b350Var = singleCommunityFeedPostFragment.j;
                if (b350Var == null) {
                    Intrinsics.l("feedParsingResourcesProvider");
                    throw null;
                }
                x93 x93Var = (x93) b350Var.p;
                x93Var.getClass();
                return cn1.i(new nhn(x93Var, (byte) 1).w(tvu.e));
            case 3:
                usu usuVar4 = SingleCommunityFeedPostFragment.D;
                wvh wvhVar = singleCommunityFeedPostFragment.i;
                if (wvhVar == null) {
                    Intrinsics.l("feedResourcesProvider");
                    throw null;
                }
                Object obj = wvhVar.get();
                obj.getClass();
                mnc mncVar = (mnc) obj;
                Resources resources = singleCommunityFeedPostFragment.getResources();
                resources.getClass();
                a4n a4nVar = new a4n();
                io6 io6Var = singleCommunityFeedPostFragment.o;
                if (io6Var == null) {
                    Intrinsics.l("ioDispatcher");
                    throw null;
                }
                eyv eyvVar = singleCommunityFeedPostFragment.v;
                if (eyvVar != null) {
                    return new flc(mncVar, resources, a4nVar, io6Var, eyvVar);
                }
                Intrinsics.l("shareAnimationShownUsecase");
                throw null;
            case 4:
                nnc nncVar = singleCommunityFeedPostFragment.r;
                if (nncVar == null) {
                    Intrinsics.l("feedResponseToUiModelFactory");
                    throw null;
                }
                flc flcVar = (flc) singleCommunityFeedPostFragment.x.getValue();
                xr10 xr10Var = xr10.c;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                o920 o920Var = new o920(false, xr10Var, aaaVar);
                Context contextRequireContext = singleCommunityFeedPostFragment.requireContext();
                contextRequireContext.getClass();
                a64 a64Var = singleCommunityFeedPostFragment.s;
                if (a64Var == null) {
                    Intrinsics.l("canShareActivityUsecase");
                    throw null;
                }
                ene eneVar = singleCommunityFeedPostFragment.t;
                if (eneVar != null) {
                    return new lew(nncVar, flcVar, o920Var, contextRequireContext, a64Var, eneVar);
                }
                Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
                throw null;
            default:
                usu usuVar5 = SingleCommunityFeedPostFragment.D;
                ylj yljVar = new ylj();
                Context context = singleCommunityFeedPostFragment.getContext();
                jlj.f(context, R.raw.denali_spinner_loading, jlj.l(R.raw.denali_spinner_loading, context)).b(new o23(yljVar, b2));
                return yljVar;
        }
    }
}
