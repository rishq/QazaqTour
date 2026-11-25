package defpackage;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k9x {
    public final int a;
    public final long b;
    public final Uri c;
    public final sfg d;
    public final sfg e;

    public k9x(int i, long j, Uri uri, cqs cqsVar, cqs cqsVar2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = sfg.u(cqsVar);
        this.e = sfg.u(cqsVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9x)) {
            return false;
        }
        k9x k9xVar = (k9x) obj;
        return this.a == k9xVar.a && this.b == k9xVar.b && Objects.equals(this.c, k9xVar.c) && Objects.equals(this.d, k9xVar.d) && Objects.equals(this.e, k9xVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e);
    }
}
