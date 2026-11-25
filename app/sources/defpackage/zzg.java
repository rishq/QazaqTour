package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lzzg;", "Lw7l;", "La0h;", "infra-ui-compose-util"}, k = 1, mv = {2, 4, 0}, xi = 48)
final /* data */ class zzg extends w7l {
    public final boolean c;
    public final te1 d;

    public zzg(boolean z, te1 te1Var) {
        this.c = z;
        this.d = te1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzg)) {
            return false;
        }
        zzg zzgVar = (zzg) obj;
        return this.c == zzgVar.c && this.d.equals(zzgVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (Boolean.hashCode(this.c) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new a0h(this.c);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        a0h a0hVar = (a0h) n7lVar;
        a0hVar.getClass();
        boolean z = a0hVar.p;
        boolean z2 = this.c;
        if (z == z2) {
            return;
        }
        a0hVar.p = z2;
        ln1.f0(a0hVar.Q0(), null, null, new q93((Object) a0hVar, z2, (Object) this.d, (Continuation) null, (byte) 4), 3);
    }

    public final String toString() {
        return "InvisibleElement(isInvisible=" + this.c + ", animationSpec=" + this.d + ")";
    }
}
