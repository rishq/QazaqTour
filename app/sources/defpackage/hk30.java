package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hk30 {
    public final Date a = new Date();
    public final String b;

    public hk30(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hk30)) {
            return false;
        }
        hk30 hk30Var = (hk30) obj;
        return this.a.equals(hk30Var.a) && this.b.equals(hk30Var.b);
    }

    public final int hashCode() {
        return fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss '+'SSSS", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return fbu.j(simpleDateFormat.format(this.a), " UTC ", this.b, ServerSentEventKt.SPACE);
    }
}
