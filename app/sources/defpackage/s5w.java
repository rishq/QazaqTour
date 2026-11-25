package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s5w {
    public final r5w a;
    public final float b;
    public final float c;
    public final float d;
    public final Map e;
    public final f7w f;

    public s5w(r5w r5wVar, float f, float f2, float f3, Map map, f7w f7wVar) {
        map.getClass();
        f7wVar.getClass();
        this.a = r5wVar;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = map;
        this.f = f7wVar;
    }

    public final f7w a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5w)) {
            return false;
        }
        s5w s5wVar = (s5w) obj;
        return this.a.equals(s5wVar.a) && Float.compare(this.b, s5wVar.b) == 0 && Float.compare(this.c, s5wVar.c) == 0 && Float.compare(this.d, s5wVar.d) == 0 && Intrinsics.f(this.e, s5wVar.e) && this.f == s5wVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + yjx.a(h18.b(h18.b(h18.b(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e);
    }

    public final String toString() {
        return "SheetBehaviorState(directionalState=" + this.a + ", progress=" + this.b + ", deviceScreenHeightPx=" + this.c + ", sheetOffset=" + this.d + ", configs=" + this.e + ", settledState=" + this.f + ")";
    }
}
