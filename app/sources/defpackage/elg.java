package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class elg {
    public final Rect a;

    public final boolean equals(Object obj) {
        if (obj instanceof elg) {
            return this.a.equals(((elg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InitialPadding(initialPadding=" + this.a + ")";
    }
}
