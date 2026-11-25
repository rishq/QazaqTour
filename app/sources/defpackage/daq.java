package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class daq {
    public final String a;
    public final ArrayList b;
    public final haq c;

    public daq(String str, ArrayList arrayList, haq haqVar) {
        this.a = str;
        this.b = arrayList;
        this.c = haqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof daq)) {
            return false;
        }
        daq daqVar = (daq) obj;
        return this.a.equals(daqVar.a) && this.b.equals(daqVar.b) && this.c.equals(daqVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PhotoStory(title=" + this.a + ", frames=" + this.b + ", eventProperties=" + this.c + ")";
    }
}
