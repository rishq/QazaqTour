package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iyn implements kyn {
    public final tck a;

    public iyn(tck tckVar) {
        this.a = tckVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iyn) && this.a == ((iyn) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() + 402688088;
    }

    public final String toString() {
        return "ShowDialog(title=Delete All Observations, message=Are you sure you want to delete all observations? This action cannot be undone., onConfirm=" + this.a + ")";
    }
}
