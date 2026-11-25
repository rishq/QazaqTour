package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r72 extends ie9 {
    public final /* synthetic */ s72 a;

    public r72(s72 s72Var) {
        this.a = s72Var;
    }

    @Override // defpackage.ie9
    public final boolean areContentsTheSame(int i, int i2) {
        s72 s72Var = this.a;
        Object obj = ((List) s72Var.d).get(i);
        Object obj2 = ((ArrayList) s72Var.e).get(i2);
        if (obj != null && obj2 != null) {
            return ((zvz) ((t72) s72Var.f).b.d).x(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // defpackage.ie9
    public final boolean areItemsTheSame(int i, int i2) {
        s72 s72Var = this.a;
        Object obj = ((List) s72Var.d).get(i);
        Object obj2 = ((ArrayList) s72Var.e).get(i2);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((zvz) ((t72) s72Var.f).b.d).y(obj, obj2);
    }

    @Override // defpackage.ie9
    public final Object getChangePayload(int i, int i2) {
        s72 s72Var = this.a;
        Object obj = ((List) s72Var.d).get(i);
        Object obj2 = ((ArrayList) s72Var.e).get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        i550 i550Var = ((t72) s72Var.f).b;
        return null;
    }

    @Override // defpackage.ie9
    public final int getNewListSize() {
        return ((ArrayList) this.a.e).size();
    }

    @Override // defpackage.ie9
    public final int getOldListSize() {
        return ((List) this.a.d).size();
    }
}
