package bo.p000app;

import android.net.Uri;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.URL;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lbo/app/r4;", "", "", "toString", "Landroid/net/Uri;", "uri", "Landroid/net/Uri;", "a", "()Landroid/net/Uri;", "Ljava/net/URL;", RtspHeaders.Values.URL, "Ljava/net/URL;", "b", "()Ljava/net/URL;", "<init>", "(Landroid/net/Uri;)V", "urlString", "(Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class r4 {
    private final String a;
    private final Uri b;
    private final URL c;

    public r4(Uri uri) {
        uri.getClass();
        this.b = uri;
        String string = uri.toString();
        string.getClass();
        this.a = string;
        this.c = new URL(string);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Uri getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final URL getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getA() {
        return this.a;
    }

    public r4(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        uri.getClass();
        this.b = uri;
        this.a = str;
        this.c = new URL(str);
    }
}
