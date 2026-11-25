package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lcv {
    public final Function0 a;
    public final Function1 b;
    public final Function1 c;
    public final Function2 d;
    public final Function1 e;
    public final Function1 f;

    public lcv(Function0 function0, Function1 function1, Function1 function2, Function2 function3, Function1 function4, Function1 function5) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
        this.d = function3;
        this.e = function4;
        this.f = function5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lcv)) {
            return false;
        }
        lcv lcvVar = (lcv) obj;
        return Intrinsics.f(this.a, lcvVar.a) && Intrinsics.f(this.b, lcvVar.b) && Intrinsics.f(this.c, lcvVar.c) && Intrinsics.f(this.d, lcvVar.d) && Intrinsics.f(this.e, lcvVar.e) && Intrinsics.f(this.f, lcvVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SegmentListEditCallbacks(onAddSegmentClick=" + this.a + ", onEditClick=" + this.b + ", onDeleteClick=" + this.c + ", onSegmentMove=" + this.d + ", onDisconnectClick=" + this.e + ", onReconnectClick=" + this.f + ")";
    }
}
