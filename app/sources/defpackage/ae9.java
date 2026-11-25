package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ae9 {
    public final bpy a;
    public final cpy b;
    public final bpy c;
    public final cpy d;
    public final ud9 e;

    public ae9(int i, int i2, int i3, Integer num, ud9 ud9Var) {
        this(new bpy(i), new bpy(i2), new bpy(i3), num != null ? new bpy(num.intValue()) : null, ud9Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae9)) {
            return false;
        }
        ae9 ae9Var = (ae9) obj;
        return Intrinsics.f(this.a, ae9Var.a) && Intrinsics.f(this.b, ae9Var.b) && Intrinsics.f(this.c, ae9Var.c) && Intrinsics.f(this.d, ae9Var.d) && Intrinsics.f(this.e, ae9Var.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c.a, rr4.b(this.b, Integer.hashCode(this.a.a) * 31, 31), 31);
        cpy cpyVar = this.d;
        return this.e.hashCode() + ((iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        return "DialogState(title=" + this.a + ", message=" + this.b + ", primaryCta=" + this.c + ", secondaryCta=" + this.d + ", primaryAction=" + this.e + ")";
    }

    public ae9(bpy bpyVar, cpy cpyVar, bpy bpyVar2, bpy bpyVar3, ud9 ud9Var) {
        this.a = bpyVar;
        this.b = cpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
        this.e = ud9Var;
    }

    public /* synthetic */ ae9(bpy bpyVar, bpy bpyVar2, cpy cpyVar) {
        this(bpyVar, cpyVar, bpyVar2, (bpy) null, rd9.a);
    }

    public /* synthetic */ ae9(int i, int i2) {
        this(i, i2, R.string.manage_subscription_success_dialog_cta, (Integer) null, rd9.a);
    }
}
