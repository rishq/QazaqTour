package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ydx extends zdx {
    public final /* synthetic */ byte b;

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        d0a d0aVar3;
        d0a d0aVarH;
        switch (this.b) {
            case 0:
                return (d0aVar == d0aVar2 || (d0aVar3 = (d0a) d0aVar2.b) == null || !this.a.a(d0aVar, d0aVar3)) ? false : true;
            case 1:
                return (d0aVar == d0aVar2 || (d0aVarH = d0aVar2.H()) == null || !this.a.a(d0aVar, d0aVarH)) ? false : true;
            case 2:
                return !this.a.a(d0aVar, d0aVar2);
            case 3:
                if (d0aVar == d0aVar2) {
                    return false;
                }
                for (d0a d0aVar4 = (d0a) d0aVar2.b; d0aVar4 != null; d0aVar4 = (d0a) d0aVar4.b) {
                    if (this.a.a(d0aVar, d0aVar4)) {
                        return true;
                    }
                    if (d0aVar4 == d0aVar) {
                        return false;
                    }
                }
                return false;
            default:
                if (d0aVar == d0aVar2) {
                    return false;
                }
                for (d0a d0aVarH2 = d0aVar2.H(); d0aVarH2 != null; d0aVarH2 = d0aVarH2.H()) {
                    if (this.a.a(d0aVar, d0aVarH2)) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return String.format("%s > ", this.a);
            case 1:
                return String.format("%s + ", this.a);
            case 2:
                return String.format(":not(%s)", this.a);
            case 3:
                return String.format("%s ", this.a);
            default:
                return String.format("%s ~ ", this.a);
        }
    }
}
