package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s2e implements p73 {
    public final b6j b;
    public final String c;
    public final Function0 d;
    public final boolean e;
    public final Function0 f;

    public s2e(b6j b6jVar, String str, Function0 function0, boolean z, Function0 function1) {
        this.b = b6jVar;
        this.c = str;
        this.d = function0;
        this.e = z;
        this.f = function1;
    }

    public static s2e c(s2e s2eVar, b6j b6jVar, String str, q2e q2eVar, boolean z, q2e q2eVar2, int i) {
        if ((i & 1) != 0) {
            b6jVar = s2eVar.b;
        }
        b6j b6jVar2 = b6jVar;
        if ((i & 2) != 0) {
            str = s2eVar.c;
        }
        String str2 = str;
        Function0 function0 = q2eVar;
        if ((i & 4) != 0) {
            function0 = s2eVar.d;
        }
        Function0 function1 = function0;
        if ((i & 8) != 0) {
            z = s2eVar.e;
        }
        boolean z2 = z;
        Function0 function2 = q2eVar2;
        if ((i & 16) != 0) {
            function2 = s2eVar.f;
        }
        return new s2e(b6jVar2, str2, function1, z2, function2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2e)) {
            return false;
        }
        s2e s2eVar = (s2e) obj;
        return this.b.equals(s2eVar.b) && this.c.equals(s2eVar.c) && this.d.equals(s2eVar.d) && this.e == s2eVar.e && this.f.equals(s2eVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b((this.d.hashCode() + fbu.a(this.b.hashCode() * 31, 31, this.c)) * 31, 31, this.e);
    }

    public final String toString() {
        return "FullProfilePhotoViewState(profilePhotoSource=" + this.b + ", userDisplayName=" + this.c + ", closeProfilePhoto=" + this.d + ", overflowMenuVisibility=" + this.e + ", showOverflowMenuHandler=" + this.f + ")";
    }
}
