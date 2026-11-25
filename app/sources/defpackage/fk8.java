package defpackage;

import java.net.URI;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fk8 implements hk8 {
    public final URI a;

    public /* synthetic */ fk8(URI uri) {
        this.a = uri;
    }

    @Override // defpackage.hk8
    public final String a() {
        String string = this.a.toString();
        string.getClass();
        return string;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fk8) {
            return this.a.equals(((fk8) obj).a);
        }
        return false;
    }

    @Override // defpackage.hk8
    public final Map getParams() {
        return ta20.H(this.a);
    }

    @Override // defpackage.hk8
    public final String getPath() {
        URI uri = this.a;
        return d6e.m(uri.getHost(), uri.getPath());
    }

    @Override // defpackage.hk8
    public final String getScheme() {
        String scheme = this.a.getScheme();
        scheme.getClass();
        return scheme;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Native(uri=" + this.a + ")";
    }
}
