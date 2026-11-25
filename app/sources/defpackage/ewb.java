package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ewb {
    public final String a;
    public final String b;
    public final ArrayList c;

    public ewb(String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
    }

    public final List a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewb)) {
            return false;
        }
        ewb ewbVar = (ewb) obj;
        return Intrinsics.f(this.a, ewbVar.a) && Intrinsics.f(this.b, ewbVar.b) && this.c.equals(ewbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return jwo.k(")", rr4.w("ExploreSuggestionFilter(id=", d6e.B("Id(value=", this.a, ")"), ", title=", d6e.B("Title(value=", this.b, ")"), ", recordTypes="), this.c);
    }
}
