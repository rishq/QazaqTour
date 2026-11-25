package defpackage;

import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a75 implements q4y {
    public final /* synthetic */ CommunityFeedPagesFragment a;
    public final /* synthetic */ List b;

    public a75(CommunityFeedPagesFragment communityFeedPagesFragment, List list) {
        this.a = communityFeedPagesFragment;
        this.b = list;
    }

    @Override // defpackage.p4y
    public final void a(t4y t4yVar) {
        Object value;
        if (t4yVar != null) {
            CommunityFeedPagesFragment communityFeedPagesFragment = this.a;
            a5j a5jVar = communityFeedPagesFragment.u;
            if (a5jVar == null) {
                Intrinsics.l("localFeedSearchPropertiesProvider");
                throw null;
            }
            CommunityTab communityTab = (CommunityTab) this.b.get(t4yVar.b);
            communityTab.getClass();
            a5jVar.b = communityTab instanceof CommunityTab.CommunityFeed;
            i75 i75VarC0 = communityFeedPagesFragment.c0();
            boolean z = t4yVar.b == 0;
            e6x e6xVar = i75VarC0.q;
            do {
                value = e6xVar.getValue();
                ((Boolean) value).getClass();
            } while (!e6xVar.k(value, Boolean.valueOf(z)));
            Object value2 = communityFeedPagesFragment.b0().b.getValue();
            value2.getClass();
            ((AppBarLayout) value2).setExpanded(true);
        }
    }

    @Override // defpackage.p4y
    public final void b() {
        s2l s2lVar = CommunityFeedPagesFragment.B;
        ((c55) this.a.t.getValue()).c.b(t45.a);
    }
}
