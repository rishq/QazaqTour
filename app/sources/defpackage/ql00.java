package defpackage;

import java.time.DayOfWeek;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ql00 {
    public final DayOfWeek a;
    public final ArrayList b;

    public ql00(DayOfWeek dayOfWeek, ArrayList arrayList) {
        this.a = dayOfWeek;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ql00)) {
            return false;
        }
        ql00 ql00Var = (ql00) obj;
        return this.a == ql00Var.a && this.b.equals(ql00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DayVisitations(day=" + this.a + ", hours=" + this.b + ")";
    }
}
