package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cno {
    public final u7s a;
    public final tfg b;

    public cno(u7s u7sVar, tfg tfgVar) {
        this.a = u7sVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cno)) {
            return false;
        }
        cno cnoVar = (cno) obj;
        return Intrinsics.f(this.a, cnoVar.a) && this.b.equals(cnoVar.b);
    }

    public final int hashCode() {
        u7s u7sVar = this.a;
        return this.b.b.hashCode() + ((u7sVar == null ? 0 : u7sVar.hashCode()) * 31);
    }

    public final String toString() {
        return "RecorderSessionWithMapWrapper(session=" + this.a + ", elevationPoints=" + this.b + ")";
    }
}
