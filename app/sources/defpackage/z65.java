package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z65 extends yk6 {
    public /* synthetic */ Object h;
    public final /* synthetic */ CommunityFeedPagesFragment i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z65(CommunityFeedPagesFragment communityFeedPagesFragment, yk6 yk6Var) {
        super(yk6Var);
        this.i = communityFeedPagesFragment;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Level.ALL_INT;
        s2l s2lVar = CommunityFeedPagesFragment.B;
        return this.i.d0(this);
    }
}
