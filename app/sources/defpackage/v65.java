package defpackage;

import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v65 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ CommunityFeedPagesFragment c;
    public final /* synthetic */ w5x d;

    public /* synthetic */ v65(uhl uhlVar, CommunityFeedPagesFragment communityFeedPagesFragment) {
        this.d = uhlVar;
        this.c = communityFeedPagesFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        w5x w5xVar = this.d;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new xi4((byte) 15);
                        wceVar.R0(objO0);
                    }
                    ipa ipaVarA = bpa.p(1, (Function1) objO0).a(bpa.e(null, null, 15));
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new xi4((byte) 15);
                        wceVar.R0(objO1);
                    }
                    j740.g(zBooleanValue, null, ipaVarA, bpa.t(1, (Function1) objO1).a(bpa.l(null, null, 15)), null, szr.K(-1207245935, wceVar, new uu1(this.c, (byte) 7)), wceVar, 200064, 18);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                s2l s2lVar2 = CommunityFeedPagesFragment.B;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ncr ncrVar = (ncr) w5xVar.getValue();
                    CommunityFeedPagesFragment communityFeedPagesFragment = this.c;
                    boolean zJ = wceVar2.j(communityFeedPagesFragment);
                    Object objO2 = wceVar2.o0();
                    if (zJ || objO2 == pk5Var) {
                        jg2 jg2Var = new jg2(0, communityFeedPagesFragment, CommunityFeedPagesFragment.class, "onProfileAvatarClicked", "onProfileAvatarClicked()V", 0, (byte) 15);
                        wceVar2.R0(jg2Var);
                        objO2 = jg2Var;
                    }
                    Function0 function0 = (Function0) ((dfh) objO2);
                    boolean zBooleanValue2 = ((Boolean) wceVar2.n(jog.a)).booleanValue();
                    o7l o7lVarC = l7l.b;
                    if (!zBooleanValue2) {
                        o7lVarC = c4z.c(o7lVarC, a.c(Tooltip.Activity.ProfileMoved.INSTANCE), new f4z(), null, false, 12);
                    }
                    szi.j(ncrVar, function0, o7lVarC, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v65(CommunityFeedPagesFragment communityFeedPagesFragment, w5x w5xVar) {
        this.c = communityFeedPagesFragment;
        this.d = w5xVar;
    }
}
