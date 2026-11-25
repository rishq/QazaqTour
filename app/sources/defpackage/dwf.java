package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dwf {
    public final a a;
    public final String b;
    public final String c;

    public dwf(a aVar, String str, String str2) {
        nud nudVarA = aVar.a();
        nudVarA.a = null;
        nudVarA.l = null;
        this.a = new a(nudVarA);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dwf)) {
            return false;
        }
        dwf dwfVar = (dwf) obj;
        return this.a.equals(dwfVar.a) && Objects.equals(this.b, dwfVar.b) && Objects.equals(this.c, dwfVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
