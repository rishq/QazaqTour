package defpackage;

import android.content.ComponentName;
import com.alltrails.alltrails.R;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ok00 extends bl20 implements azv {
    public final long c;
    public final dl d;
    public final lbd e;
    public final tfj f;
    public final long g;
    public final zj00 h;
    public final e6x i;
    public final g1s j;
    public final m4w k;
    public final m4w l;

    public ok00(long j, boolean z, dl dlVar, lbd lbdVar, tfj tfjVar) {
        tfjVar.getClass();
        this.c = j;
        this.d = dlVar;
        this.e = lbdVar;
        this.f = tfjVar;
        this.g = j;
        Continuation continuation = null;
        zj00 zj00Var = z ? new zj00(new bpy(R.string.share_trail_screenshot_title), new bpy(R.string.share_trail_screenshot_subtitle), new bpy(R.string.share_trail_screenshot_subtitle)) : new zj00(new bpy(R.string.share_this_trail_title), new bpy(R.string.share_trail_send_link_subtitle), null);
        this.h = zj00Var;
        e6x e6xVarO = al6.O(new pk00(zj00Var));
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.k = m4wVarC;
        this.l = m4wVarC;
        ln1.f0(a930.G(this), null, null, new ea(this, continuation, (byte) 27), 3);
    }

    @Override // defpackage.azv
    public final void A2() {
        e6x e6xVar;
        Object value;
        rk00 rk00Var;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
            rk00Var = (rk00) value;
            rk00Var.getClass();
        } while (!e6xVar.k(value, qk00.a((qk00) rk00Var, null, null, false, null, null, 111)));
    }

    @Override // defpackage.azv
    public final void B(uh4 uh4Var) {
        String packageName;
        ComponentName componentName = uh4Var.a;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            packageName = uh4Var.b;
        }
        ys0 ys0Var = uh4Var.c;
        ws0 ws0Var = uh4Var.d;
        hz0 hz0Var = this.e.a;
        if (packageName == null) {
            packageName = "Unknown";
        }
        hz0Var.b(new lyv(packageName, ys0Var, null, ws0Var, ys0.Trail, 146));
    }

    @Override // defpackage.azv
    public final void E() {
        e6x e6xVar;
        Object value;
        rk00 rk00Var;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
            rk00Var = (rk00) value;
            rk00Var.getClass();
        } while (!e6xVar.k(value, qk00.a((qk00) rk00Var, null, null, false, lk00.AssetCopied, null, 79)));
    }

    @Override // defpackage.azv
    public final void W3() {
        e6x e6xVar;
        Object value;
        rk00 rk00Var;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
            rk00Var = (rk00) value;
            rk00Var.getClass();
        } while (!e6xVar.k(value, qk00.a((qk00) rk00Var, null, null, false, lk00.ShareError, null, 79)));
    }

    @Override // defpackage.azv
    public final void W4() {
        this.e.a.b(new iyv(null, 3));
    }

    @Override // defpackage.azv
    public final void W5() {
        e6x e6xVar;
        Object value;
        rk00 rk00Var;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
            rk00Var = (rk00) value;
            rk00Var.getClass();
        } while (!e6xVar.k(value, qk00.a((qk00) rk00Var, null, null, false, lk00.Copied, null, 95)));
    }

    @Override // defpackage.azv
    public final void b2() {
        e6x e6xVar;
        Object value;
        rk00 rk00Var;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
            rk00Var = (rk00) value;
            rk00Var.getClass();
        } while (!e6xVar.k(value, qk00.a((qk00) rk00Var, null, null, false, lk00.Saved, null, 79)));
    }
}
