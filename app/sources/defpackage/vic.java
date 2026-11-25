package defpackage;

import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vic extends lwx implements Function2 {
    public /* synthetic */ double h;
    public final /* synthetic */ wic i;
    public final /* synthetic */ af0 j;
    public final /* synthetic */ CommunityFeedConfiguration k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vic(wic wicVar, af0 af0Var, CommunityFeedConfiguration communityFeedConfiguration, Continuation continuation) {
        super(2, continuation);
        this.i = wicVar;
        this.j = af0Var;
        this.k = communityFeedConfiguration;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        vic vicVar = new vic(this.i, this.j, this.k, continuation);
        vicVar.h = ((ixa) obj).a;
        return vicVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        double d = ((ixa) obj).a;
        af0 af0Var = this.j;
        CommunityFeedConfiguration communityFeedConfiguration = this.k;
        vic vicVar = new vic(this.i, af0Var, communityFeedConfiguration, (Continuation) obj2);
        vicVar.h = d;
        return vicVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        wic wicVar = this.i;
        vlc.a.C0099a c0099aA = wicVar.f.a();
        hz0 hz0Var = wicVar.a;
        String name = c0099aA != null ? c0099aA.getName() : null;
        String id = c0099aA != null ? c0099aA.getId() : null;
        String type = c0099aA != null ? c0099aA.getType() : null;
        CommunityFeedConfiguration communityFeedConfiguration = this.k;
        CommunityFeedConfiguration.ProfileFeed profileFeed = communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed ? (CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration : null;
        hz0Var.b(new i65(d, this.j, name, id, type, String.valueOf(profileFeed != null ? new Long(profileFeed.b) : null)));
        return Unit.a;
    }
}
