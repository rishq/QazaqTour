package defpackage;

import android.content.Context;
import android.view.TextureView;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class fq40 extends TextureView {
    public final k210 b;
    public final nr40 c;

    public fq40(Context context) {
        super(context);
        k210 k210Var = new k210();
        k210Var.a = TimeUnit.MILLISECONDS.toNanos(((Long) qb40.d.c.a(xa40.H)).longValue());
        k210Var.c = true;
        this.b = k210Var;
        this.c = new nr40(context, this);
    }

    public void h(String str, String[] strArr, Integer num) {
        w(str);
    }

    public int i() {
        return 0;
    }

    public abstract int j();

    public abstract int k();

    public int l() {
        return 0;
    }

    public int m() {
        return 0;
    }

    public long n() {
        return 0L;
    }

    public long o() {
        return 0L;
    }

    public long p() {
        return 0L;
    }

    public String q() {
        return "ImmersivePlayer";
    }

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public void u(int i) {
        zvz.N("AdImmersivePlayerView seek " + i);
    }

    public abstract void v(iq40 iq40Var);

    public abstract void w(String str);

    public abstract void x();

    public Integer z() {
        return null;
    }

    public void A(int i) {
    }

    public void B(int i) {
    }

    public void C(int i) {
    }

    public void a(int i) {
    }

    public void b(int i) {
    }

    public void y(float f, float f2) {
    }
}
