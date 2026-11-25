package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bef {
    public final long a;
    public final ArrayList b;
    public final String c;
    public final String d;

    public bef(long j, ArrayList arrayList, String str, String str2) {
        this.a = j;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bef) {
            bef befVar = (bef) obj;
            if (this.a == befVar.a && this.b.equals(befVar.b) && this.c.equals(befVar.c) && this.d.equals(befVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(jwo.c(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        String strA = aef.a(this.a);
        StringBuilder sb = new StringBuilder("LocationAttributes(mainCountryId=");
        sb.append(strA);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", type=");
        return rr4.r(sb, this.c, ", attribute=", this.d, ")");
    }
}
