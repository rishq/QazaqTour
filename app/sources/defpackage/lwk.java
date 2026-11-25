package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lwk implements owk {
    public final tfg a;
    public final vok b;
    public final Set c;

    public lwk(tfg tfgVar, vok vokVar, Set set) {
        vokVar.getClass();
        set.getClass();
        this.a = tfgVar;
        this.b = vokVar;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwk)) {
            return false;
        }
        lwk lwkVar = (lwk) obj;
        return this.a.equals(lwkVar.a) && this.b == lwkVar.b && Intrinsics.f(this.c, lwkVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Content(sections=" + this.a + ", measurementSystem=" + this.b + ", savedTrailIds=" + this.c + ")";
    }
}
