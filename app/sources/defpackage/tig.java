package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tig {
    public static final bx9 a = new bx9(new bk((byte) 23), (byte) 0);

    public static final o7l a(o7l o7lVar, lgl lglVar, sig sigVar) {
        if (sigVar == null) {
            return o7lVar;
        }
        return sigVar instanceof xig ? o7lVar.d(new vig(lglVar, (xig) sigVar)) : e78.p(o7lVar, new km3(sigVar, lglVar));
    }
}
