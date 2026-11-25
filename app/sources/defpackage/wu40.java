package defpackage;

import com.google.android.gms.internal.ads.zzcf;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wu40 implements ku40 {
    public jt40 b;
    public jt40 c;
    public jt40 d;
    public jt40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public wu40() {
        ByteBuffer byteBuffer = ku40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        jt40 jt40Var = jt40.e;
        this.d = jt40Var;
        this.e = jt40Var;
        this.b = jt40Var;
        this.c = jt40Var;
    }

    @Override // defpackage.ku40
    public final jt40 b(jt40 jt40Var) {
        this.d = jt40Var;
        this.e = c(jt40Var);
        return f() ? this.e : jt40.e;
    }

    public jt40 c(jt40 jt40Var) throws zzcf {
        int i = jt40Var.c;
        if (i != 3) {
            if (i == 2) {
                return jt40.e;
            }
            if (i != 268435456 && i != 21 && i != 1342177280 && i != 22 && i != 1610612736 && i != 4) {
                throw new zzcf(jt40Var);
            }
        }
        return new jt40(jt40Var.a, jt40Var.b, 2);
    }

    @Override // defpackage.ku40
    public final void d() {
        i();
        this.f = ku40.a;
        jt40 jt40Var = jt40.e;
        this.d = jt40Var;
        this.e = jt40Var;
        this.b = jt40Var;
        this.c = jt40Var;
        m();
    }

    public final ByteBuffer e(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.ku40
    public boolean f() {
        return this.e != jt40.e;
    }

    @Override // defpackage.ku40
    public ByteBuffer g() {
        ByteBuffer byteBuffer = this.g;
        this.g = ku40.a;
        return byteBuffer;
    }

    @Override // defpackage.ku40
    public boolean h() {
        return this.h && this.g == ku40.a;
    }

    @Override // defpackage.ku40
    public final void i() {
        this.g = ku40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        j();
    }

    @Override // defpackage.ku40
    public final void k() {
        this.h = true;
        l();
    }

    public void j() {
    }

    public void l() {
    }

    public void m() {
    }
}
