package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class e1v extends i3 implements vij {
    public static final Logger d = Logger.getLogger(e1v.class.getName());
    public final g1v c;

    public e1v(st2 st2Var, g1v g1vVar) {
        super(st2Var);
        new euw(d);
        this.c = g1vVar;
    }

    @Override // defpackage.vij
    public final void a(long j, pb2 pb2Var) {
        this.c.a(1L, pb2Var, ri6.current());
    }

    @Override // defpackage.vij
    public final void g() {
        a(1L, o42.e);
    }
}
