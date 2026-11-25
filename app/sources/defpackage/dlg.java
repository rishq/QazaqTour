package defpackage;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dlg {
    public final ViewGroup.MarginLayoutParams a;

    public final boolean equals(Object obj) {
        if (obj instanceof dlg) {
            return Intrinsics.f(this.a, ((dlg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InitialMargin(initialMargin=" + this.a + ")";
    }
}
