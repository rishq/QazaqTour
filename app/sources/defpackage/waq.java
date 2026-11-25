package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class waq implements yaq {
    public final String a;
    public final ArrayList b;
    public final haq c;

    public waq(String str, ArrayList arrayList, haq haqVar) {
        this.a = str;
        this.b = arrayList;
        this.c = haqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof waq)) {
            return false;
        }
        waq waqVar = (waq) obj;
        return this.a.equals(waqVar.a) && this.b.equals(waqVar.b) && this.c.equals(waqVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Success(title=" + this.a + ", frames=" + this.b + ", eventProperties=" + this.c + ")";
    }
}
