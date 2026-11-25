package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q0f implements wgh {
    public final xkf b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public q0f(String str) {
        dxh dxhVar = xkf.a;
        this.c = null;
        if (TextUtils.isEmpty(str)) {
            k530.l("Must not be null or empty");
            throw null;
        }
        this.d = str;
        mcj.I(dxhVar, "Argument must not be null");
        this.b = dxhVar;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(wgh.a);
        }
        messageDigest.update(this.g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        mcj.I(url, "Argument must not be null");
        return url.toString();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.c;
                mcj.I(url, "Argument must not be null");
                string = url.toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (!(obj instanceof q0f)) {
            return false;
        }
        q0f q0fVar = (q0f) obj;
        return c().equals(q0fVar.c()) && this.b.equals(q0fVar.b);
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        int i = this.h;
        if (i != 0) {
            return i;
        }
        int iHashCode = c().hashCode();
        this.h = iHashCode;
        int iHashCode2 = this.b.hashCode() + (iHashCode * 31);
        this.h = iHashCode2;
        return iHashCode2;
    }

    public final String toString() {
        return c();
    }

    public q0f(URL url) {
        dxh dxhVar = xkf.a;
        mcj.I(url, "Argument must not be null");
        this.c = url;
        this.d = null;
        mcj.I(dxhVar, "Argument must not be null");
        this.b = dxhVar;
    }
}
