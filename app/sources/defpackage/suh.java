package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface suh extends wt8 {
    default int A0(ckj ckjVar, znk znkVar, int i) {
        return c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, a5n.Min, b5n.Height, (byte) 2), e96.b(0, i, 0, 0, 13)).d();
    }

    default int G(ckj ckjVar, znk znkVar, int i) {
        return new ymg((Object) this, (byte) 1).p(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, a5n.Max, b5n.Height, (byte) 2), e96.b(0, i, 0, 0, 13)).d();
    }

    default int O(ckj ckjVar, znk znkVar, int i) {
        return new ecf((Object) this, (byte) 5).k(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, a5n.Min, b5n.Width, (byte) 2), e96.b(0, 0, 0, i, 7)).getWidth();
    }

    nok c(ook ookVar, znk znkVar, long j);

    default int g(ckj ckjVar, znk znkVar, int i) {
        return c(new qzg(ckjVar, ckjVar.getLayoutDirection()), new xn8(znkVar, a5n.Max, b5n.Width, (byte) 2), e96.b(0, 0, 0, i, 7)).getWidth();
    }
}
