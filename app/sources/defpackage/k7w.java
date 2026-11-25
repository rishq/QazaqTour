package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k7w implements p73 {
    public static final k7w i;
    public final f7w b;
    public final f7w c;
    public final Map d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;

    static {
        f7w f7wVar = f7w.Expanded;
        i = new k7w(f7wVar, f7wVar, j7w.a, 0, 0, 0, false);
    }

    public k7w(f7w f7wVar, f7w f7wVar2, Map map, int i2, int i3, int i4, boolean z) {
        map.getClass();
        this.b = f7wVar;
        this.c = f7wVar2;
        this.d = map;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = z;
    }

    public static k7w c(k7w k7wVar, f7w f7wVar, Map map, int i2, int i3, int i4, boolean z, int i5) {
        if ((i5 & 1) != 0) {
            f7wVar = k7wVar.b;
        }
        f7w f7wVar2 = f7wVar;
        f7w f7wVar3 = k7wVar.c;
        if ((i5 & 4) != 0) {
            map = k7wVar.d;
        }
        Map map2 = map;
        if ((i5 & 8) != 0) {
            i2 = k7wVar.e;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = k7wVar.f;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = k7wVar.g;
        }
        int i8 = i4;
        if ((i5 & 64) != 0) {
            z = k7wVar.h;
        }
        map2.getClass();
        return new k7w(f7wVar2, f7wVar3, map2, i6, i7, i8, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7w)) {
            return false;
        }
        k7w k7wVar = (k7w) obj;
        return this.b == k7wVar.b && this.c == k7wVar.c && Intrinsics.f(this.d, k7wVar.d) && this.e == k7wVar.e && this.f == k7wVar.f && this.g == k7wVar.g && this.h == k7wVar.h;
    }

    public final int hashCode() {
        f7w f7wVar = this.b;
        int iHashCode = (f7wVar == null ? 0 : f7wVar.hashCode()) * 31;
        f7w f7wVar2 = this.c;
        return Boolean.hashCode(this.h) + d6e.a(this.g, d6e.a(this.f, d6e.a(this.e, yjx.a((iHashCode + (f7wVar2 != null ? f7wVar2.hashCode() : 0)) * 31, 31, this.d), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SheetViewState(requestedSheetState=");
        sb.append(this.b);
        sb.append(", currentSheetState=");
        sb.append(this.c);
        sb.append(", sheetStates=");
        sb.append(this.d);
        sb.append(", bottomControlsBottomPaddingPx=");
        sb.append(this.e);
        sb.append(", parkMiniCardContainerBottomPadding=");
        h18.o(this.f, this.g, ", topControlsTopPaddingPx=", ", isSearchSuggestionContentVisible=", sb);
        return u.m(")", sb, this.h);
    }
}
