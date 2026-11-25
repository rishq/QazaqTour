package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ip00 implements w5x {
    public final o210 b;
    public final uhl c;
    public final uhl d;
    public final uhl e;
    public zav f;
    public aey g;
    public final uhl h;
    public final fqw i;
    public boolean j;
    public final uhl k;
    public af1 l;
    public final jqw m;
    public boolean n;
    public final qzw o;
    public final /* synthetic */ pp00 p;

    public ip00(pp00 pp00Var, Object obj, af1 af1Var, o210 o210Var) {
        this.p = pp00Var;
        this.b = o210Var;
        vlf vlfVar = vlf.t;
        kqw kqwVarD = b.d(obj, vlfVar);
        this.c = kqwVarD;
        Object objInvoke = null;
        kqw kqwVarD2 = b.d(uq50.b0(0.0f, 7, null), vlfVar);
        this.d = kqwVarD2;
        this.e = b.d(new aey((u2d) ((nqw) kqwVarD2).getValue(), o210Var, obj, ((nqw) kqwVarD).getValue(), af1Var), vlfVar);
        this.h = b.d(Boolean.TRUE, vlfVar);
        this.i = b.a(-1.0f);
        this.k = b.d(obj, vlfVar);
        this.l = af1Var;
        this.m = b.c(c().e());
        Float f = (Float) hp20.a.get(o210Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            af1 af1Var2 = (af1) o210Var.a.invoke(obj);
            int iB = af1Var2.b();
            for (int i = 0; i < iB; i++) {
                af1Var2.e(i, fFloatValue);
            }
            objInvoke = this.b.b.invoke(af1Var2);
        }
        this.o = uq50.b0(0.0f, 3, objInvoke);
    }

    public final aey c() {
        return (aey) ((nqw) this.e).getValue();
    }

    public final float d() {
        return this.i.g();
    }

    public final void e(long j) {
        if (d() == -1.0f) {
            this.n = true;
            if (Intrinsics.f(c().c, c().d)) {
                f(c().c);
            } else {
                f(c().g(j));
                this.l = c().c(j);
            }
        }
    }

    public final void f(Object obj) {
        ((nqw) this.k).setValue(obj);
    }

    public final void g(Object obj, boolean z) {
        aey aeyVar = this.g;
        Object obj2 = aeyVar != null ? aeyVar.c : null;
        nqw nqwVar = (nqw) this.c;
        boolean zF = Intrinsics.f(obj2, nqwVar.getValue());
        jqw jqwVar = this.m;
        uhl uhlVar = this.e;
        u2d u2dVar = this.o;
        if (zF) {
            ((nqw) uhlVar).setValue(new aey(u2dVar, this.b, obj, obj, this.l.c()));
            this.j = true;
            jqwVar.h(c().e());
            return;
        }
        uhl uhlVar2 = this.d;
        if (!z || this.n || (((u2d) ((nqw) uhlVar2).getValue()) instanceof qzw)) {
            u2dVar = (u2d) ((nqw) uhlVar2).getValue();
        }
        pp00 pp00Var = this.p;
        long jE = pp00Var.e();
        uhl uhlVar3 = pp00Var.h;
        ((nqw) uhlVar).setValue(new aey(jE <= 0 ? u2dVar : new p3x(u2dVar, pp00Var.e()), this.b, obj, nqwVar.getValue(), this.l));
        jqwVar.h(c().e());
        this.j = false;
        ((nqw) uhlVar3).setValue(Boolean.TRUE);
        if (pp00Var.i()) {
            SnapshotStateList snapshotStateList = pp00Var.i;
            int size = snapshotStateList.size();
            for (int i = 0; i < size; i++) {
                ip00 ip00Var = (ip00) snapshotStateList.get(i);
                ip00Var.m.g();
                ip00Var.e(0L);
            }
            ((nqw) uhlVar3).setValue(Boolean.FALSE);
        }
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return ((nqw) this.k).getValue();
    }

    public final void h(Object obj, Object obj2, u2d u2dVar) {
        ((nqw) this.c).setValue(obj2);
        ((nqw) this.d).setValue(u2dVar);
        if (Intrinsics.f(c().d, obj) && Intrinsics.f(c().c, obj2)) {
            return;
        }
        g(obj, false);
    }

    public final void i(Object obj, u2d u2dVar) {
        if (this.j) {
            aey aeyVar = this.g;
            if (Intrinsics.f(obj, aeyVar != null ? aeyVar.c : null)) {
                return;
            }
        }
        uhl uhlVar = this.c;
        if (Intrinsics.f(((nqw) uhlVar).getValue(), obj) && d() == -1.0f) {
            return;
        }
        ((nqw) uhlVar).setValue(obj);
        ((nqw) this.d).setValue(u2dVar);
        Object value = d() == -3.0f ? obj : ((nqw) this.k).getValue();
        uhl uhlVar2 = this.h;
        g(value, !((Boolean) ((nqw) uhlVar2).getValue()).booleanValue());
        ((nqw) uhlVar2).setValue(Boolean.valueOf(d() == -3.0f));
        if (d() >= 0.0f) {
            f(c().g((long) (d() * c().e())));
        } else if (d() == -3.0f) {
            f(obj);
        }
        this.j = false;
        this.i.h(-1.0f);
    }

    public final String toString() {
        return "current value: " + ((nqw) this.k).getValue() + ", target: " + ((nqw) this.c).getValue() + ", spec: " + ((u2d) ((nqw) this.d).getValue());
    }
}
