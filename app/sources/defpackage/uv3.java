package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uv3 {
    public final LinkedHashSet a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final hcx f;
    public final iq10 g;
    public final HashMap h;
    public final jcx i;
    public final jcx j;

    public uv3(LinkedHashSet linkedHashSet, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, hcx hcxVar, iq10 iq10Var, HashMap map, jcx jcxVar, jcx jcxVar2) {
        jcxVar.getClass();
        this.a = linkedHashSet;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
        this.f = hcxVar;
        this.g = iq10Var;
        this.h = map;
        this.i = jcxVar;
        this.j = jcxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv3)) {
            return false;
        }
        uv3 uv3Var = (uv3) obj;
        return this.a.equals(uv3Var.a) && this.b.equals(uv3Var.b) && this.c.equals(uv3Var.c) && this.d.equals(uv3Var.d) && this.e.equals(uv3Var.e) && Intrinsics.f(this.f, uv3Var.f) && Intrinsics.f(this.g, uv3Var.g) && this.h.equals(uv3Var.h) && Intrinsics.f(this.i, uv3Var.i) && Intrinsics.f(this.j, uv3Var.j);
    }

    public final int hashCode() {
        int iC = jwo.c(this.e, jwo.c(this.d, jwo.c(this.c, jwo.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        hcx hcxVar = this.f;
        int iHashCode = (iC + (hcxVar == null ? 0 : hcxVar.hashCode())) * 31;
        iq10 iq10Var = this.g;
        int iHashCode2 = (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode + (iq10Var == null ? 0 : iq10Var.hashCode())) * 31)) * 31)) * 31;
        jcx jcxVar = this.j;
        return iHashCode2 + (jcxVar != null ? jcxVar.hashCode() : 0);
    }

    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.a + ", cameraUseCases=" + this.b + ", cameraUseCasesToAttach=" + this.c + ", cameraUseCasesToKeep=" + this.d + ", cameraUseCasesToDetach=" + this.e + ", streamSharing=" + this.f + ", placeholderForExtensions=" + this.g + ", useCaseConfigs=" + this.h + ", primaryStreamSpecResult=" + this.i + ", secondaryStreamSpecResult=" + this.j + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
