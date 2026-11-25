package defpackage;

import android.net.Uri;
import java.time.ZonedDateTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yyr {
    public final Uri a;
    public final ZonedDateTime b;

    public yyr(Uri uri, ZonedDateTime zonedDateTime) {
        uri.getClass();
        zonedDateTime.getClass();
        this.a = uri;
        this.b = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyr)) {
            return false;
        }
        yyr yyrVar = (yyr) obj;
        return Intrinsics.f(this.a, yyrVar.a) && Intrinsics.f(this.b, yyrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LastRecording(uri=" + this.a + ", timestamp=" + this.b + ")";
    }
}
