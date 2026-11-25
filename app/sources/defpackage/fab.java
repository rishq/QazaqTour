package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fab implements kab {
    public final String a;
    public final bpy b;
    public final ArrayList c;
    public final Integer d;

    public fab(String str, bpy bpyVar, ArrayList arrayList, Integer num) {
        this.a = str;
        this.b = bpyVar;
        this.c = arrayList;
        this.d = num;
    }

    @Override // defpackage.kab
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fab)) {
            return false;
        }
        fab fabVar = (fab) obj;
        return this.a.equals(fabVar.a) && this.b.equals(fabVar.b) && this.c.equals(fabVar.c) && Intrinsics.f(this.d, fabVar.d);
    }

    @Override // defpackage.kab
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iC = jwo.c(this.c, d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ChipGroup(sectionId=" + this.a + ", title=" + this.b + ", chips=" + this.c + ", collapsedCount=" + this.d + ")";
    }
}
