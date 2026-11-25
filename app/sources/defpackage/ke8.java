package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ke8 implements le8 {
    public final tfg a;
    public final int b;

    public ke8(int i, tfg tfgVar) {
        this.a = tfgVar;
        this.b = i;
    }

    public static ke8 a(ke8 ke8Var, tfg tfgVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            tfgVar = ke8Var.a;
        }
        if ((i2 & 2) != 0) {
            i = ke8Var.b;
        }
        ke8Var.getClass();
        return new ke8(i, tfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke8)) {
            return false;
        }
        ke8 ke8Var = (ke8) obj;
        return this.a.equals(ke8Var.a) && this.b == ke8Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(days=" + this.a + ", selectedDayIndex=" + this.b + ")";
    }
}
