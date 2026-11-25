package defpackage;

import com.alltrails.alltrails.R;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lls extends bl20 implements a6x {
    public final /* synthetic */ b6x c;

    public lls(hm2 hm2Var, vo5 vo5Var) {
        hm2Var.getClass();
        this.c = new b6x(new mls(true, R.layout.referral_banner, R.layout.referral_banner_shimmer));
        uq50.O(new ced(j740.v(new a90((e1s) hm2Var.c.d, (byte) 19)), new riq((Object) this, (Object) vo5Var, (Continuation) null, (byte) 23), (byte) 2), a930.G(this));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (mls) this.c.U4();
    }
}
