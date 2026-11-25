package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.ui.user.profile.feed.UserProfileFeedFragment;
import com.alltrails.infra.ui.utilities.recyclerView.PreloadLinearLayoutManager;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h420 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserProfileFeedFragment c;

    public /* synthetic */ h420(UserProfileFeedFragment userProfileFeedFragment, byte b) {
        this.b = b;
        this.c = userProfileFeedFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                i420 i420Var = UserProfileFeedFragment.o;
                UserProfileFeedFragment userProfileFeedFragment = this.c;
                zxo zxoVar = new zxo(userProfileFeedFragment.b0(), (byte) 1);
                RecyclerView recyclerView = userProfileFeedFragment.a0().s;
                PreloadLinearLayoutManager preloadLinearLayoutManager = new PreloadLinearLayoutManager(userProfileFeedFragment.requireContext());
                preloadLinearLayoutManager.G = 19;
                recyclerView.setLayoutManager(preloadLinearLayoutManager);
                RecyclerView recyclerView2 = userProfileFeedFragment.a0().s;
                recyclerView2.getClass();
                w7f w7fVar = new w7f();
                w7fVar.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
                recyclerView2.setAdapter(w7fVar);
                byte b = 5;
                recyclerView2.setItemViewCacheSize(5);
                h65 h65Var = userProfileFeedFragment.h;
                if (h65Var == null) {
                    Intrinsics.l("pagingFactory");
                    throw null;
                }
                g65 g65VarA = h65Var.a(zxoVar, s2l.p, "UserCommunityFeedFragment");
                kyo kyoVar = g65VarA.a;
                zn2 zn2Var = userProfileFeedFragment.n;
                dgh dghVar = UserProfileFeedFragment.p[1];
                zn2Var.getClass();
                dghVar.getClass();
                zn2Var.d = kyoVar;
                oyo oyoVar = g65VarA.b;
                w7fVar.k(a.c(oyoVar), true);
                r65 r65Var = userProfileFeedFragment.i;
                if (r65Var == null) {
                    Intrinsics.l("pagedViewStateSource");
                    throw null;
                }
                g1s g1sVar = userProfileFeedFragment.b0().u;
                g1sVar.getClass();
                x93 x93Var = (x93) r65Var.a.p;
                x93Var.getClass();
                vnh vnhVarD0 = ln1.D0(cn1.j(new o65(new nfd(g1sVar, cn1.i(new nhn(x93Var, (byte) 1).w(tvu.e)), p65.b), false, r65Var), h.b), "UserCommunityFeedFragment", null, null, new i46(oyoVar, b), 6);
                l8i viewLifecycleOwner = userProfileFeedFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ut3.l0(vnhVarD0, viewLifecycleOwner);
                l85 l85VarB0 = userProfileFeedFragment.b0();
                Bundle arguments = userProfileFeedFragment.getArguments();
                CommunityFeedConfiguration.ProfileFeed profileFeed = arguments != null ? (CommunityFeedConfiguration.ProfileFeed) arguments.getParcelable("UserCommunityFeedFragment.Key.Config") : null;
                if (profileFeed == null) {
                    profileFeed = null;
                }
                if (profileFeed == null) {
                    k530.f("Expected configuration not provided");
                    return null;
                }
                l85VarB0.B6(profileFeed);
                ihm ihmVar = userProfileFeedFragment.j;
                if (ihmVar == null) {
                    Intrinsics.l("preloadFeedImages");
                    throw null;
                }
                Context context = userProfileFeedFragment.getContext();
                l8i viewLifecycleOwner2 = userProfileFeedFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                un8 un8Var = new un8(viewLifecycleOwner2);
                m7t m7tVarD = com.bumptech.glide.a.d(userProfileFeedFragment);
                m7tVarD.getClass();
                ihmVar.b(context, un8Var, m7tVarD, userProfileFeedFragment.b0().v);
                l8i viewLifecycleOwner3 = userProfileFeedFragment.getViewLifecycleOwner();
                un8 un8VarC = u.c(viewLifecycleOwner3, viewLifecycleOwner3);
                e1s e1sVar = ((mcr) userProfileFeedFragment.k.getValue()).c.e;
                k7i k7iVar = k7i.RESUMED;
                Continuation continuation = null;
                ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new l420(un8VarC, k7iVar, e1sVar, continuation, userProfileFeedFragment, (byte) 0), 3);
                ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new l420(un8VarC, k7iVar, userProfileFeedFragment.b0().c.e, continuation, userProfileFeedFragment, (byte) 1), 3);
                return Unit.a;
            default:
                el20 el20Var = this.c.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
