package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dih {
    public static final dih e = new dih(null, null, null, null, 63);
    public final Function1 a;
    public final Function1 b;
    public final Function1 c;
    public final Function1 d;

    public dih(Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i) {
        function1 = (i & 1) != 0 ? null : function1;
        function2 = (i & 2) != 0 ? null : function2;
        function3 = (i & 4) != 0 ? null : function3;
        function4 = (i & 16) != 0 ? null : function4;
        this.a = function1;
        this.b = function2;
        this.c = function3;
        this.d = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dih)) {
            return false;
        }
        dih dihVar = (dih) obj;
        return this.a == dihVar.a && this.b == dihVar.b && this.c == dihVar.c && this.d == dihVar.d;
    }

    public final int hashCode() {
        Function1 function1 = this.a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.b;
        int iHashCode2 = (iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31;
        Function1 function3 = this.c;
        int iHashCode3 = (iHashCode2 + (function3 != null ? function3.hashCode() : 0)) * 961;
        Function1 function4 = this.d;
        return (iHashCode3 + (function4 != null ? function4.hashCode() : 0)) * 31;
    }
}
