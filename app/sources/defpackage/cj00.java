package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cj00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jj00 c;

    public /* synthetic */ cj00(jj00 jj00Var, byte b) {
        this.b = b;
        this.c = jj00Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        jj00 jj00Var = this.c;
        switch (b) {
            case 0:
                fet fetVar = (fet) obj;
                fetVar.getClass();
                ast astVar = jj00Var.i;
                astVar.getClass();
                return new de5(new qoi(fetVar, astVar, (byte) 20), (byte) 1);
            case 1:
                y.b("TrailReviewFlowViewModel", "Unable to retrieve review by local Id", (Throwable) obj);
                jj00Var.r.k(Boolean.TRUE);
                return Unit.a;
            case 2:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                Float f = (Float) jj00Var.c.e.d();
                b40Var.setRating(f != null ? (int) f.floatValue() : 0);
                b40Var.setActivity(jj00Var.e.B6());
                b40Var.setObstacles(new ArrayList(jj00Var.f.B6()));
                String str = (String) jj00Var.d.g.d();
                if (str == null) {
                    str = "";
                }
                b40Var.setReviewComment(str);
                b40Var.setMarkedForSync(true);
                i2l i2lVar = new i2l(null, null, null, null, null, 31, null);
                i2lVar.setUpdatedAt(hyg.a());
                b40Var.setMetadata(i2lVar);
                return jj00Var.j.n0(b40Var);
            case 3:
                jj00Var.p.k(Boolean.TRUE);
                return Unit.a;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                jj00Var.t.k(dj00.a);
                y.b("TrailAddReviewFragment", "Error being handled by logging handler", th);
                return Unit.a;
        }
    }
}
