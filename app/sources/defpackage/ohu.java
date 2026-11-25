package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ohu extends phu {
    public final int a;
    public final jjt b;

    public ohu(int i, jjt jjtVar) {
        jjtVar.getClass();
        this.a = i;
        this.b = jjtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ohu)) {
            return false;
        }
        ohu ohuVar = (ohu) obj;
        return this.a == ohuVar.a && Intrinsics.f(this.b, ohuVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FlowComplete(stepIndex=" + this.a + ", step=" + this.b + ")";
    }
}
