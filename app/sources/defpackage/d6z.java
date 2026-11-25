package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d6z extends j6z implements h6z {
    public final String c;

    public d6z(String str) {
        super(R.string.trail_detail_top_content_accessibility, b6z.Accessibility);
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d6z) && Intrinsics.f(this.c, ((d6z) obj).c);
    }

    @Override // defpackage.h6z
    public final String getContent() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("Accessibility(content=", this.c, ")");
    }
}
