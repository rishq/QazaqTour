package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eng extends gng {
    public final tfg a;
    public final String b;

    public eng(tfg tfgVar, String str) {
        tfgVar.getClass();
        this.a = tfgVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eng)) {
            return false;
        }
        eng engVar = (eng) obj;
        return Intrinsics.f(this.a, engVar.a) && this.b.equals(engVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "MultiIcon(iconSourceList=" + this.a + ", contentDescription=" + this.b + ")";
    }
}
