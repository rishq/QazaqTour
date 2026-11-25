package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ojq {
    public final String a;
    public final d9k b;

    public ojq(String str, d9k d9kVar) {
        this.a = str;
        this.b = d9kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass().equals(obj.getClass()) && Intrinsics.f(((ojq) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("pluginId = ");
        sb.append(this.a);
        sb.append(", pluginInstance = ");
        d9k d9kVar = this.b;
        sb.append(d9kVar != null ? d9kVar.getClass() : null);
        return sb.toString();
    }
}
