package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class is10 extends yk6 {
    public qzi h;
    public Function0 i;
    public /* synthetic */ Object j;
    public final /* synthetic */ UserContentListActivity k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is10(UserContentListActivity userContentListActivity, yk6 yk6Var) {
        super(yk6Var);
        this.k = userContentListActivity;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        int i = UserContentListActivity.Q;
        return this.k.L(null, null, this);
    }
}
