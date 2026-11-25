package defpackage;

import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ek5 extends gk5 {
    public final Spanned a;

    public ek5(Spanned spanned) {
        spanned.getClass();
        this.a = spanned;
    }

    @Override // defpackage.gk5
    public final CharSequence a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ek5) && Intrinsics.f(this.a, ((ek5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
