package defpackage;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yk7 extends gl7 {
    public final x8g f;
    public final cpy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk7(x8g x8gVar, cpy cpyVar) {
        super(d6e.i(UUID.randomUUID().getLeastSignificantBits(), "error_"), x8gVar, null, cpyVar, true, 0);
        cpyVar.getClass();
        this.f = x8gVar;
        this.g = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk7)) {
            return false;
        }
        yk7 yk7Var = (yk7) obj;
        return this.f.equals(yk7Var.f) && Intrinsics.f(this.g, yk7Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + (this.f.hashCode() * 31);
    }

    public final String toString() {
        return "Error(icon=" + this.f + ", message=" + this.g + ")";
    }
}
