package defpackage;

import java.net.URL;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vfn {
    public static final List c = ua20.l(new vfn(new URL("https://github.com/phosphor-icons/figma"), new ufn(new URL("https://raw.githubusercontent.com/phosphor-icons/figma/master/LICENSE"))));
    public final URL a;
    public final ufn b;

    public vfn(URL url, ufn ufnVar) {
        this.a = url;
        this.b = ufnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vfn)) {
            return false;
        }
        vfn vfnVar = (vfn) obj;
        return this.a.equals(vfnVar.a) && this.b.equals(vfnVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() - 292167853) * 31);
    }

    public final String toString() {
        return "OSSLibraryList(name=phosphor-icons/figma, url=" + this.a + ", license=" + this.b + ")";
    }
}
