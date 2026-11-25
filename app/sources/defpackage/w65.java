package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.q;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w65 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CommunityFeedPagesFragment c;

    public /* synthetic */ w65(CommunityFeedPagesFragment communityFeedPagesFragment, byte b) {
        this.b = b;
        this.c = communityFeedPagesFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.c;
        switch (b) {
            case 0:
                s2l s2lVar = CommunityFeedPagesFragment.B;
                return Boolean.valueOf(((c55) communityFeedPagesFragment.t.getValue()).e.a());
            case 1:
                s2l s2lVar2 = CommunityFeedPagesFragment.B;
                i75 i75VarC0 = communityFeedPagesFragment.c0();
                vi viVar = i75VarC0.e;
                Integer num = i75VarC0.t;
                viVar.a.b(new tjl(num != null ? Long.valueOf(num.intValue()) : null));
                if (communityFeedPagesFragment.y == null) {
                    Intrinsics.l("activityUtilWrapper");
                    throw null;
                }
                q activity = communityFeedPagesFragment.getActivity();
                if (activity != null) {
                    int i = ActivityMapActivity.w;
                    activity.startActivity(new Intent(activity, (Class<?>) ActivityMapActivity.class));
                }
                return Unit.a;
            case 2:
                e6x e6xVar = communityFeedPagesFragment.x;
                Boolean bool = Boolean.FALSE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                return Unit.a;
            case 3:
                wvh wvhVar = communityFeedPagesFragment.h;
                if (wvhVar != null) {
                    return (lnc) wvhVar.get();
                }
                Intrinsics.l("lazyCommunityActivityNavigator");
                throw null;
            case 4:
                wvh wvhVar2 = communityFeedPagesFragment.j;
                if (wvhVar2 != null) {
                    return (rcn) wvhVar2.get();
                }
                Intrinsics.l("lazyNotificationsAnalyticsLogger");
                throw null;
            case 5:
                wvh wvhVar3 = communityFeedPagesFragment.l;
                if (wvhVar3 != null) {
                    return (nhf) wvhVar3.get();
                }
                Intrinsics.l("lazyHandleNotificationPermissions");
                throw null;
            case 6:
                s2l s2lVar3 = CommunityFeedPagesFragment.B;
                Bundle arguments = communityFeedPagesFragment.getArguments();
                if (arguments != null) {
                    return (CommunityTab) arguments.getParcelable("tab_selected");
                }
                return null;
            case 7:
                s2l s2lVar4 = CommunityFeedPagesFragment.B;
                el20 el20Var = communityFeedPagesFragment.r;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                s2l s2lVar5 = CommunityFeedPagesFragment.B;
                el20 el20Var2 = communityFeedPagesFragment.r;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
