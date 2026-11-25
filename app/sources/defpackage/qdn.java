package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qdn {
    public static final ldn toDomainCursorLinkType(o47 o47Var) {
        o47Var.getClass();
        int i = pdn.$EnumSwitchMapping$0[o47Var.ordinal()];
        if (i == 1) {
            return ldn.START;
        }
        if (i == 2) {
            return ldn.NEXT;
        }
        if (i == 3) {
            return ldn.PREVIOUS;
        }
        k530.a();
        return null;
    }
}
