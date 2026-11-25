package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class of1 implements qf1 {
    public final String a;
    public final List b;

    public of1(String str) {
        str.getClass();
        this.a = str;
        this.b = a.c(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof of1) && Intrinsics.f(this.a, ((of1) obj).a);
    }

    @Override // defpackage.qf1
    public final List getArguments() {
        return this.b;
    }

    @Override // defpackage.qf1
    public final gf1 getLabel() {
        return null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("NoLabel(content=", this.a, ")");
    }
}
