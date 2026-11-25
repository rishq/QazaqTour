package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import io.ktor.utils.io.ByteChannelKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h63 implements Cloneable {
    public int b;
    public int e;
    public int f;
    public boolean k;
    public boolean o;
    public boolean p;
    public boolean r;
    public kh9 c = kh9.e;
    public o5r d = o5r.NORMAL;
    public boolean g = true;
    public int h = -1;
    public int i = -1;
    public wgh j = kaa.b;
    public bbo l = new bbo();
    public uu3 m = new uu3(0);
    public Class n = Object.class;
    public boolean q = true;

    public static boolean f(int i, int i2) {
        return (i & i2) != 0;
    }

    public h63 a(h63 h63Var) {
        if (this.p) {
            return clone().a(h63Var);
        }
        int i = h63Var.b;
        if (f(h63Var.b, ByteChannelKt.CHANNEL_MAX_SIZE)) {
            this.r = h63Var.r;
        }
        if (f(h63Var.b, 4)) {
            this.c = h63Var.c;
        }
        if (f(h63Var.b, 8)) {
            this.d = h63Var.d;
        }
        if (f(h63Var.b, 16)) {
            this.e = 0;
            this.b &= -33;
        }
        if (f(h63Var.b, 32)) {
            this.e = h63Var.e;
            this.b &= -17;
        }
        if (f(h63Var.b, 64)) {
            this.f = 0;
            this.b &= -129;
        }
        if (f(h63Var.b, 128)) {
            this.f = h63Var.f;
            this.b &= -65;
        }
        if (f(h63Var.b, 256)) {
            this.g = h63Var.g;
        }
        if (f(h63Var.b, 512)) {
            this.i = h63Var.i;
            this.h = h63Var.h;
        }
        if (f(h63Var.b, 1024)) {
            this.j = h63Var.j;
        }
        if (f(h63Var.b, 4096)) {
            this.n = h63Var.n;
        }
        if (f(h63Var.b, 8192)) {
            this.b &= -16385;
        }
        if (f(h63Var.b, 16384)) {
            this.b &= -8193;
        }
        if (f(h63Var.b, 131072)) {
            this.k = h63Var.k;
        }
        if (f(h63Var.b, 2048)) {
            this.m.putAll(h63Var.m);
            this.q = h63Var.q;
        }
        this.b |= h63Var.b;
        this.l.b.i(h63Var.l.b);
        l();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h63 clone() {
        try {
            h63 h63Var = (h63) super.clone();
            bbo bboVar = new bbo();
            h63Var.l = bboVar;
            bboVar.b.i(this.l.b);
            uu3 uu3Var = new uu3(0);
            h63Var.m = uu3Var;
            uu3Var.putAll(this.m);
            h63Var.o = false;
            h63Var.p = false;
            return h63Var;
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public final h63 c(Class cls) {
        if (this.p) {
            return clone().c(cls);
        }
        this.n = cls;
        this.b |= 4096;
        l();
        return this;
    }

    public final h63 d(kh9 kh9Var) {
        if (this.p) {
            return clone().d(kh9Var);
        }
        this.c = kh9Var;
        this.b |= 4;
        l();
        return this;
    }

    public final h63 e(int i) {
        if (this.p) {
            return clone().e(i);
        }
        this.e = i;
        this.b = (this.b | 32) & (-17);
        l();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h63)) {
            return false;
        }
        h63 h63Var = (h63) obj;
        return Float.compare(1.0f, 1.0f) == 0 && this.e == h63Var.e && this.f == h63Var.f && this.g == h63Var.g && this.h == h63Var.h && this.i == h63Var.i && this.k == h63Var.k && this.c.equals(h63Var.c) && this.d == h63Var.d && this.l.equals(h63Var.l) && this.m.equals(h63Var.m) && this.n.equals(h63Var.n) && this.j.equals(h63Var.j);
    }

    public final h63 g(ap9 ap9Var, zc3 zc3Var) {
        if (this.p) {
            return clone().g(ap9Var, zc3Var);
        }
        m(ap9.g, ap9Var);
        return q(zc3Var, false);
    }

    public final h63 h(int i, int i2) {
        if (this.p) {
            return clone().h(i, i2);
        }
        this.i = i;
        this.h = i2;
        this.b |= 512;
        l();
        return this;
    }

    public int hashCode() {
        return ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(ta20.P(ta20.O(0, ta20.O(0, ta20.O(1, ta20.O(this.k ? 1 : 0, ta20.O(this.i, ta20.O(this.h, ta20.O(this.g ? 1 : 0, ta20.P(ta20.O(0, ta20.P(ta20.O(this.f, ta20.P(ta20.O(this.e, ta20.O(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.c), this.d), this.l), this.m), this.n), this.j), null);
    }

    public final h63 i(int i) {
        if (this.p) {
            return clone().i(i);
        }
        this.f = i;
        this.b = (this.b | 128) & (-65);
        l();
        return this;
    }

    public final h63 j(o5r o5rVar) {
        if (this.p) {
            return clone().j(o5rVar);
        }
        mcj.I(o5rVar, "Argument must not be null");
        this.d = o5rVar;
        this.b |= 8;
        l();
        return this;
    }

    public final h63 k(ap9 ap9Var, zc3 zc3Var, boolean z) {
        h63 h63VarP = z ? p(ap9Var, zc3Var) : g(ap9Var, zc3Var);
        h63VarP.q = true;
        return h63VarP;
    }

    public final void l() {
        if (this.o) {
            k530.f("You cannot modify locked T, consider clone()");
        }
    }

    public final h63 m(xao xaoVar, Object obj) {
        if (this.p) {
            return clone().m(xaoVar, obj);
        }
        mcj.H(xaoVar);
        this.l.b.put(xaoVar, obj);
        l();
        return this;
    }

    public final h63 n(jgn jgnVar) {
        if (this.p) {
            return clone().n(jgnVar);
        }
        this.j = jgnVar;
        this.b |= 1024;
        l();
        return this;
    }

    public final h63 o(boolean z) {
        if (this.p) {
            return clone().o(true);
        }
        this.g = !z;
        this.b |= 256;
        l();
        return this;
    }

    public final h63 p(ap9 ap9Var, zc3 zc3Var) {
        if (this.p) {
            return clone().p(ap9Var, zc3Var);
        }
        m(ap9.g, ap9Var);
        return q(zc3Var, true);
    }

    public final h63 q(po00 po00Var, boolean z) {
        if (this.p) {
            return clone().q(po00Var, z);
        }
        ks9 ks9Var = new ks9(po00Var, z);
        r(Bitmap.class, po00Var, z);
        r(Drawable.class, ks9Var, z);
        r(BitmapDrawable.class, ks9Var, z);
        r(oze.class, new qze(po00Var), z);
        l();
        return this;
    }

    public final h63 r(Class cls, po00 po00Var, boolean z) {
        if (this.p) {
            return clone().r(cls, po00Var, z);
        }
        mcj.H(po00Var);
        this.m.put(cls, po00Var);
        int i = this.b;
        this.b = 67584 | i;
        this.q = false;
        if (z) {
            this.b = i | 198656;
            this.k = true;
        }
        l();
        return this;
    }

    public final h63 s() {
        if (this.p) {
            return clone().s();
        }
        this.r = true;
        this.b |= ByteChannelKt.CHANNEL_MAX_SIZE;
        l();
        return this;
    }
}
