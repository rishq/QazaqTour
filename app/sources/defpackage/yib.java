package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yib {
    public final bpy a;
    public final bpy b;
    public final bpy c;
    public final Function0 d;

    public yib(bpy bpyVar, bpy bpyVar2, bpy bpyVar3, Function0 function0) {
        function0.getClass();
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
        this.d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yib)) {
            return false;
        }
        yib yibVar = (yib) obj;
        return this.a.equals(yibVar.a) && this.b.equals(yibVar.b) && this.c.equals(yibVar.c) && Intrinsics.f(this.d, yibVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(R.drawable.illustration_denali_tent, d6e.a(this.c.a, d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ExploreNullStateData(titleText=" + this.a + ", bodyText=" + this.b + ", ctaText=" + this.c + ", imageResourceId=" + R.drawable.illustration_denali_tent + ", onButtonClick=" + this.d + ")";
    }
}
