package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yg10 {
    public final File a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final int g;
    public final long h;

    public yg10(File file, String str, int i, int i2, boolean z, long j, int i3, long j2) {
        file.getClass();
        str.getClass();
        this.a = file;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = j;
        this.g = i3;
        this.h = j2;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Action.FILE_ATTRIBUTE, this.a.getAbsolutePath());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(RtspHeaders.Values.URL, this.b);
        jSONObject2.put("chunk_size", this.c);
        jSONObject2.put("retries_per_chunk", this.d);
        jSONObject2.put("opt_out", this.e);
        jSONObject2.put("saved_at_local_ms", this.f);
        jSONObject2.put("state", this.g);
        jSONObject2.put("bytes_sent", this.h);
        Unit unit = Unit.a;
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg10)) {
            return false;
        }
        yg10 yg10Var = (yg10) obj;
        return Intrinsics.f(this.a, yg10Var.a) && Intrinsics.f(this.b, yg10Var.b) && this.c == yg10Var.c && this.d == yg10Var.d && this.e == yg10Var.e && this.f == yg10Var.f && this.g == yg10Var.g && this.h == yg10Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + d6e.a(this.g, u.b(jg3.b(d6e.a(this.d, d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31), 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UploadEntry(file=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", chunkSize=");
        sb.append(this.c);
        sb.append(", retriesPerChunk=");
        sb.append(this.d);
        sb.append(", optOut=");
        sb.append(this.e);
        sb.append(", savedAtLocalMs=");
        sb.append(this.f);
        sb.append(", state=");
        sb.append(this.g);
        sb.append(", bytesSent=");
        return u.n(sb, this.h, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
