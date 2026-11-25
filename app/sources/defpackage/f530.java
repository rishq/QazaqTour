package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class f530 {
    public static final i530 b;
    public final i530 a;

    static {
        w430 q430Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            q430Var = new v430();
        } else if (i >= 35) {
            q430Var = new u430();
        } else if (i >= 34) {
            q430Var = new t430();
        } else if (i >= 31) {
            q430Var = new s430();
        } else if (i >= 30) {
            q430Var = new r430();
        } else {
            q430Var = i >= 29 ? new q430() : new p430();
        }
        b = q430Var.b().a.a().a.b().a.c();
    }

    public f530(i530 i530Var) {
        this.a = i530Var;
    }

    public i530 a() {
        return this.a;
    }

    public i530 b() {
        return this.a;
    }

    public i530 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f530)) {
            return false;
        }
        f530 f530Var = (f530) obj;
        return t() == f530Var.t() && s() == f530Var.s() && Objects.equals(n(), f530Var.n()) && Objects.equals(l(), f530Var.l()) && Objects.equals(h(), f530Var.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public ui9 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public zng i(int i) {
        return zng.e;
    }

    public zng j(int i) {
        if ((i & 8) == 0) {
            return zng.e;
        }
        k530.l("Unable to query the maximum insets for IME");
        return null;
    }

    public zng k() {
        return n();
    }

    public zng l() {
        return zng.e;
    }

    public zng m() {
        return n();
    }

    public zng n() {
        return zng.e;
    }

    public zng o() {
        return n();
    }

    public i530 r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(int i) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void C(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(i530 i530Var) {
    }

    public void p(View view) {
    }

    public void v(zi9 zi9Var) {
    }

    public void w(zng[] zngVarArr) {
    }

    public void x(zng zngVar) {
    }

    public void y(i530 i530Var) {
    }

    public void z(zng zngVar) {
    }
}
