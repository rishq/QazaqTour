package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f6z extends j6z implements h6z {
    public final String c;

    public f6z(String str) {
        super(R.string.trail_detail_top_content_parking_facilities, b6z.Facilities);
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f6z) && Intrinsics.f(this.c, ((f6z) obj).c);
    }

    @Override // defpackage.h6z
    public final String getContent() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("Facilities(content=", this.c, ")");
    }
}
