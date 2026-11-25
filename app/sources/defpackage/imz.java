package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"Limz;", "Lbl20;", "La6x;", "Ljlz;", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class imz extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final lmz d;
    public int e;

    public imz(cl00 cl00Var, lmz lmzVar) {
        cl00Var.getClass();
        lmzVar.getClass();
        this.c = new b6x(new jlz());
        this.d = lmzVar;
        uq50.O(new ced(new m7x(new vpn(new jnu(cl00Var.g, HttpConstants.CR), (byte) 21), (byte) 2), new y61(2, this, imz.class, "processSuccessResult", "processSuccessResult(Ljava/util/List;)V", 4, (byte) 22), (byte) 2), a930.G(this));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final jlz U4() {
        return (jlz) this.c.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
