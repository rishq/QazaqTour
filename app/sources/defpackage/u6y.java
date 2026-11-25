package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u6y extends w6y {
    public final boolean d;
    public final Function0 e;
    public final cpy f;
    public final cpy g;
    public final cpy h;
    public final cpy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6y(boolean z, Function0 function0, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, cpy cpyVar4) {
        super(cpyVar2, cpyVar3, function0);
        function0.getClass();
        cpyVar.getClass();
        cpyVar2.getClass();
        cpyVar3.getClass();
        cpyVar4.getClass();
        this.d = z;
        this.e = function0;
        this.f = cpyVar;
        this.g = cpyVar2;
        this.h = cpyVar3;
        this.i = cpyVar4;
    }

    @Override // defpackage.w6y
    public final Function0 a() {
        return this.e;
    }

    @Override // defpackage.w6y
    public final boolean b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6y)) {
            return false;
        }
        u6y u6yVar = (u6y) obj;
        return this.d == u6yVar.d && Intrinsics.f(this.e, u6yVar.e) && Intrinsics.f(this.f, u6yVar.f) && Intrinsics.f(this.g, u6yVar.g) && Intrinsics.f(this.h, u6yVar.h) && Intrinsics.f(this.i, u6yVar.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + rr4.b(this.h, rr4.b(this.g, rr4.b(this.f, (this.e.hashCode() + (Boolean.hashCode(this.d) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfirmDialog(isVisible=");
        sb.append(this.d);
        sb.append(", onConfirmEvent=");
        sb.append(this.e);
        sb.append(", title=");
        sh5.w(sb, this.f, ", description=", this.g, ", primaryBtnText=");
        sb.append(this.h);
        sb.append(", secondaryBtnText=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    public u6y(Function0 function0, cpy cpyVar, bpy bpyVar, bpy bpyVar2) {
        this(true, function0, cpyVar, bpyVar, bpyVar2, new bpy(R.string.tagalong_confirm_remove_tagalong_decline));
    }
}
