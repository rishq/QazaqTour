package defpackage;

import androidx.compose.runtime.b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zyh {
    public final to6 a;
    public final l4f b;
    public final rog c;
    public u2d d;
    public u2d e;
    public u2d f;
    public boolean g;
    public final uhl h;
    public final uhl i;
    public final uhl j;
    public final uhl k;
    public long l;
    public long m;
    public m4f n;
    public final hb1 o;
    public final hb1 p;
    public final uhl q;
    public long r;

    public zyh(to6 to6Var, l4f l4fVar, rog rogVar) {
        this.a = to6Var;
        this.b = l4fVar;
        this.c = rogVar;
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.h = b.d(bool, vlfVar);
        this.i = b.d(bool, vlfVar);
        this.j = b.d(bool, vlfVar);
        this.k = b.d(bool, vlfVar);
        this.l = 9223372034707292159L;
        this.m = 0L;
        Object obj = null;
        this.n = l4fVar != null ? l4fVar.b() : null;
        int i = 12;
        this.o = new hb1(new mug(0L), szr.k, obj, i);
        this.p = new hb1(Float.valueOf(1.0f), szr.e, obj, i);
        this.q = b.d(new mug(0L), vlfVar);
        this.r = 9223372034707292159L;
    }

    public final void a() {
        m4f m4fVar = this.n;
        u2d u2dVar = this.d;
        uhl uhlVar = this.i;
        boolean zBooleanValue = ((Boolean) ((nqw) uhlVar).getValue()).booleanValue();
        to6 to6Var = this.a;
        Continuation continuation = null;
        if (zBooleanValue || u2dVar == null || m4fVar == null) {
            if (g()) {
                if (m4fVar != null) {
                    m4fVar.f(1.0f);
                }
                ln1.f0(to6Var, null, null, new xyh(this, continuation, (byte) 0), 3);
                return;
            }
            return;
        }
        ((nqw) uhlVar).setValue(Boolean.TRUE);
        boolean zG = g();
        boolean z = !zG;
        if (!zG) {
            m4fVar.f(0.0f);
        }
        ln1.f0(to6Var, null, null, new a47(z, this, u2dVar, m4fVar, null, (byte) 5), 3);
    }

    public final void b() {
        if (((Boolean) ((nqw) this.h).getValue()).booleanValue()) {
            ln1.f0(this.a, null, null, new xyh(this, null, (byte) 1), 3);
        }
    }

    public final m4f c() {
        return this.n;
    }

    public final long d() {
        return this.r;
    }

    public final long e() {
        return ((mug) ((nqw) this.q).getValue()).a;
    }

    public final long f() {
        return this.l;
    }

    public final boolean g() {
        return ((Boolean) ((nqw) this.j).getValue()).booleanValue();
    }

    public final void h() {
        l4f l4fVar;
        uhl uhlVar = this.h;
        boolean zBooleanValue = ((Boolean) ((nqw) uhlVar).getValue()).booleanValue();
        byte b = 3;
        to6 to6Var = this.a;
        Continuation continuation = null;
        if (zBooleanValue) {
            ((nqw) uhlVar).setValue(Boolean.FALSE);
            ln1.f0(to6Var, null, null, new xyh(this, continuation, (byte) 2), 3);
        }
        uhl uhlVar2 = this.i;
        if (((Boolean) ((nqw) uhlVar2).getValue()).booleanValue()) {
            ((nqw) uhlVar2).setValue(Boolean.FALSE);
            ln1.f0(to6Var, null, null, new xyh(this, continuation, b), 3);
        }
        if (g()) {
            ((nqw) this.j).setValue(Boolean.FALSE);
            ln1.f0(to6Var, null, null, new xyh(this, continuation, (byte) 4), 3);
        }
        this.g = false;
        k(0L);
        this.l = 9223372034707292159L;
        m4f m4fVar = this.n;
        if (m4fVar != null && (l4fVar = this.b) != null) {
            l4fVar.a(m4fVar);
        }
        this.n = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public final void i(long j) {
        this.m = j;
    }

    public final void j(long j) {
        this.r = j;
    }

    public final void k(long j) {
        ((nqw) this.q).setValue(new mug(j));
    }

    public final void l(long j) {
        this.l = j;
    }
}
