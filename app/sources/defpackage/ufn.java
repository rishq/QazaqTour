package defpackage;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ufn {
    public final URL a;

    static {
        new URL("https://opensource.org/licenses/MIT");
    }

    public ufn(URL url) {
        this.a = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ufn) && this.a.equals(((ufn) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + 2366664;
    }

    public final String toString() {
        return "License(name=MIT, url=" + this.a + ")";
    }
}
