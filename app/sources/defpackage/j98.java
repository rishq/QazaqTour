package defpackage;

import android.net.Uri;
import io.ktor.sse.ServerSentEventKt;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j98 {
    public final Uri a;
    public final long b;
    public final byte c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final int i;

    static {
        iqk.a("media3.datasource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j98(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2) {
        ln1.w(j + j2 >= 0);
        ln1.w(j2 >= 0);
        ln1.w(j3 > 0 || j3 == -1);
        uri.getClass();
        this.a = uri;
        this.b = j;
        this.c = i;
        this.d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = i2;
    }

    public static String b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        ea20.q();
        return null;
    }

    public final i98 a() {
        i98 i98Var = new i98();
        i98Var.a = this.a;
        i98Var.b = this.b;
        i98Var.c = this.c;
        i98Var.d = this.d;
        i98Var.e = this.e;
        i98Var.f = this.f;
        i98Var.g = this.g;
        i98Var.h = this.h;
        i98Var.i = this.i;
        return i98Var;
    }

    public final j98 c(long j, long j2) {
        if (j == 0 && this.g == j2) {
            return this;
        }
        return new j98(this.a, this.b, this.c, this.d, this.e, this.f + j, j2, this.h, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(b(this.c));
        sb.append(ServerSentEventKt.SPACE);
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return d6e.q(sb, "]", this.i);
    }
}
