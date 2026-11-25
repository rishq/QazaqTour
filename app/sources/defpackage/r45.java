package defpackage;

import com.alltrails.alltrails.community.page.CommunityActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r45 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CommunityActivity c;

    public /* synthetic */ r45(CommunityActivity communityActivity, byte b) {
        this.b = b;
        this.c = communityActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CommunityActivity communityActivity = this.c;
        switch (b) {
            case 0:
                int i = CommunityActivity.N;
                m4w m4wVar = ((c55) communityActivity.M.getValue()).f;
                Unit unit = Unit.a;
                m4wVar.a(unit);
                return unit;
            case 1:
                int i2 = CommunityActivity.N;
                el20 el20Var = communityActivity.K;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                int i3 = CommunityActivity.N;
                el20 el20Var2 = communityActivity.K;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
