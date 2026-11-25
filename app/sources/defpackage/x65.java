package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x65 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ CommunityFeedPagesFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x65(byte b, CommunityFeedPagesFragment communityFeedPagesFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = communityFeedPagesFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.j;
        switch (b) {
            case 0:
                x65 x65Var = new x65((byte) 0, communityFeedPagesFragment, continuation);
                x65Var.i = obj;
                return x65Var;
            case 1:
                x65 x65Var2 = new x65((byte) 1, communityFeedPagesFragment, continuation);
                x65Var2.i = obj;
                return x65Var2;
            default:
                x65 x65Var3 = new x65(communityFeedPagesFragment, continuation);
                x65Var3.i = obj;
                return x65Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((x65) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((x65) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((x65) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((y85) obj2).getClass();
                y85.a(communityFeedPagesFragment);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool.booleanValue();
                s2l s2lVar = CommunityFeedPagesFragment.B;
                Object value2 = communityFeedPagesFragment.b0().b.getValue();
                value2.getClass();
                ((AppBarLayout) value2).setElevation(zBooleanValue ? 0.0f : communityFeedPagesFragment.requireContext().getResources().getDimension(R.dimen.space_4));
                e6x e6xVar = communityFeedPagesFragment.c0().r;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, bool));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                s2l s2lVar2 = CommunityFeedPagesFragment.B;
                communityFeedPagesFragment.c0().B6((to6) obj2);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x65(CommunityFeedPagesFragment communityFeedPagesFragment, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = communityFeedPagesFragment;
    }
}
