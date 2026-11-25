package defpackage;

import android.content.ComponentName;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lhd30;", "Lbl20;", "Lazv;", "k38", "feature-year-in-review-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class hd30 extends bl20 implements azv {
    public final gj c;
    public final tnt d;
    public final e6x e;
    public final g1s f;
    public final e1s g;

    public hd30(e89 e89Var, gj gjVar, int i, int i2) {
        e89Var.getClass();
        this.c = gjVar;
        this.d = new tnt(a930.G(this));
        tjf tjfVar = gd30.d;
        tfg tfgVarB = e89.b(e89Var, false, true, true, false, 20);
        List list = gd30.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (tfgVarB.b.contains((vyv) obj)) {
                arrayList.add(obj);
            }
        }
        e6x e6xVarO = al6.O(new k3w(tjfVar, isg.c0(arrayList), i2, i, gd30.b, SyslogConstants.LOG_ALERT));
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        this.g = (e1s) this.d.d;
        ((hz0) this.c.c).b(new wyv(null, null, null, null, null, null, null, Long.valueOf(i2), null, null, null, null, null, null, ys0.YearInReview, 196351));
    }

    @Override // defpackage.azv
    public final void A2() {
        B6(null);
    }

    @Override // defpackage.azv
    public final void B(uh4 uh4Var) {
        String packageName;
        gj gjVar = this.c;
        gjVar.getClass();
        hz0 hz0Var = (hz0) gjVar.c;
        ComponentName componentName = uh4Var.a;
        if ((componentName == null || (packageName = componentName.getPackageName()) == null) && (packageName = uh4Var.b) == null) {
            packageName = "Unknown";
        }
        hz0Var.b(new lyv(packageName, uh4Var.c, ss0.Carousel, uh4Var.d, ys0.YearInReview, 18));
    }

    public final void B6(w2w w2wVar) {
        e6x e6xVar;
        Object value;
        k3w k3wVar;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
            k3wVar = (k3w) value;
        } while (!e6xVar.k(value, k3w.b(k3wVar, false, null, w2wVar == null ? k3wVar.g : w2wVar, 175)));
    }

    @Override // defpackage.azv
    public final void E() {
        B6(w2w.AssetCopied);
    }

    @Override // defpackage.azv
    public final void W3() {
        B6(w2w.ShareError);
    }

    @Override // defpackage.azv
    public final void W5() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, k3w.b((k3w) value, false, null, w2w.Copied, 191)));
    }

    @Override // defpackage.azv
    public final void b2() {
        B6(w2w.Saved);
    }

    @Override // defpackage.azv
    public final void W4() {
    }
}
