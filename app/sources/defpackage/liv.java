package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class liv {
    public final String a;
    public final Function2 b;
    public final boolean c;

    public liv(String str, Function2 function2) {
        this.a = str;
        this.b = function2;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ liv(String str) {
        this(str, wa1.I);
    }

    public liv(String str, int i) {
        this(str);
        this.c = true;
    }

    public liv(String str, boolean z, Function2 function2) {
        this(str, function2);
        this.c = z;
    }
}
