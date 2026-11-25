package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d020 implements f020 {
    public final sji a;
    public final y0k b;
    public final boolean c;

    public d020(sji sjiVar, y0k y0kVar, boolean z) {
        this.a = sjiVar;
        this.b = y0kVar;
        this.c = z;
    }

    @Override // defpackage.f020
    public final y0k a() {
        return this.b;
    }

    @Override // defpackage.f020
    public final sji b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d020)) {
            return false;
        }
        d020 d020Var = (d020) obj;
        return Intrinsics.f(this.a, d020Var.a) && Intrinsics.f(this.b, d020Var.b) && this.c == d020Var.c;
    }

    public final int hashCode() {
        sji sjiVar = this.a;
        int iHashCode = (sjiVar == null ? 0 : sjiVar.hashCode()) * 31;
        y0k y0kVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (y0kVar != null ? y0kVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Loading(listLoadInfo=");
        sb.append(this.a);
        sb.append(", mapDownloadDialogState=");
        sb.append(this.b);
        sb.append(", canEditOrDeleteList=");
        return u.m(")", sb, this.c);
    }
}
