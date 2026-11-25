package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tnh {
    public static final tnh d = new tnh(uiy.Size100, viy.Size100, 0.0f);
    public static final tnh e;
    public final yiy a;
    public final yiy b;
    public final float c;

    static {
        uiy uiyVar = uiy.Size50;
        viy viyVar = viy.Size50;
        zfx.b.getClass();
        e = new tnh(uiyVar, viyVar, y29.C);
    }

    public tnh(uiy uiyVar, viy viyVar, float f) {
        uiyVar.getClass();
        viyVar.getClass();
        this.a = uiyVar;
        this.b = viyVar;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tnh)) {
            return false;
        }
        tnh tnhVar = (tnh) obj;
        return Intrinsics.f(this.a, tnhVar.a) && Intrinsics.f(this.b, tnhVar.b) && fp9.b(this.c, tnhVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strC = fp9.c(this.c);
        StringBuilder sb = new StringBuilder("LabelStyle(neutral=");
        sb.append(this.a);
        sb.append(", bold=");
        sb.append(this.b);
        sb.append(", labelTopPadding=");
        return u.p(sb, strC, ")");
    }
}
