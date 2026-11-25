package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yxo implements d7o, i4e {
    public final /* synthetic */ l85 b;

    public yxo(l85 l85Var) {
        this.b = l85Var;
    }

    @Override // defpackage.d7o
    public final void a(lr10 lr10Var, dy10 dy10Var) {
        l85 l85Var = this.b;
        l85Var.getClass();
        hr10 hr10VarW = a3j.w(lr10Var);
        if (dy10Var == dy10.Loading || hr10VarW == null) {
            return;
        }
        ln1.f0(a930.G(l85Var), null, null, new b85(lr10Var, l85Var, hr10VarW, (Continuation) null), 3);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d7o) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(2, this.b, l85.class, "onSocialActionClicked", "onSocialActionClicked(Lcom/alltrails/connections/domain/model/UserConnection$Connection;Lcom/alltrails/alltrails/community/feedmodels/user/UserInfoSuffixUiModel$SocialAction;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
