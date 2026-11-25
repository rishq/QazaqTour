package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bd extends cd {
    public final String a;
    public final String b;
    public final bhv c;

    public bd(String str, String str2, bhv bhvVar) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = bhvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return Intrinsics.f(this.a, bdVar.a) && this.b.equals(bdVar.b) && this.c.equals(bdVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TrailMapItem(name=", this.a, ", description=", this.b, ", identifier=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
