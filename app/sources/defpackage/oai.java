package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oai implements pai {
    public final int a;
    public final rai b;

    public oai(int i, rai raiVar) {
        this.a = i;
        this.b = raiVar;
    }

    @Override // defpackage.pai
    public final rai a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oai)) {
            return false;
        }
        oai oaiVar = (oai) obj;
        return this.a == oaiVar.a && Intrinsics.f(this.b, oaiVar.b);
    }

    @Override // defpackage.pai
    public final cpy getLabel() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        rai raiVar = this.b;
        return iHashCode + (raiVar == null ? 0 : raiVar.hashCode());
    }

    public final String toString() {
        return "Point(label=null, pointIndex=" + this.a + ", markerColors=" + this.b + ")";
    }
}
