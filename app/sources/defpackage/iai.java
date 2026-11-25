package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iai {
    public final jci a;
    public final float b;
    public final tai c;
    public final rai d;

    public iai(jci jciVar, float f, tai taiVar, rai raiVar) {
        jciVar.getClass();
        taiVar.getClass();
        raiVar.getClass();
        this.a = jciVar;
        this.b = f;
        this.c = taiVar;
        this.d = raiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iai)) {
            return false;
        }
        iai iaiVar = (iai) obj;
        return Intrinsics.f(this.a, iaiVar.a) && fp9.b(this.b, iaiVar.b) && Intrinsics.f(this.c, iaiVar.c) && Intrinsics.f(this.d, iaiVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + h18.b(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "Line(lineStyle=" + this.a + ", lineWidth=" + fp9.c(this.b) + ", markerSize=" + this.c + ", markerColors=" + this.d + ")";
    }
}
