package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zxh {
    public final vmh a;
    public final List b;
    public final ArrayList c;
    public final List d;

    public zxh(vmh vmhVar, List list, ArrayList arrayList, List list2) {
        vmhVar.getClass();
        list.getClass();
        list2.getClass();
        this.a = vmhVar;
        this.b = list;
        this.c = arrayList;
        this.d = list2;
    }

    public final List a() {
        return this.d;
    }

    public final vmh b() {
        return this.a;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zxh)) {
            return false;
        }
        zxh zxhVar = (zxh) obj;
        return Intrinsics.f(this.a, zxhVar.a) && Intrinsics.f(this.b, zxhVar.b) && this.c.equals(zxhVar.c) && Intrinsics.f(this.d, zxhVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(jwo.c(this.c, fbu.b(this.a.hashCode() * 961, 31, this.b), 31), 31, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MethodSignatureData(returnType=");
        sb.append(this.a);
        sb.append(", receiverType=null, valueParameters=");
        sb.append(this.b);
        sb.append(", typeParameters=");
        sb.append(this.c);
        sb.append(", hasStableParameterNames=false, errors=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.d, sb);
    }
}
