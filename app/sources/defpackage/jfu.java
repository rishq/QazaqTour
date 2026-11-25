package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jfu implements mfu {
    public static final jfu b = new jfu(0);
    public static final jfu c = new jfu(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ jfu(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.mfu
    public final String a() {
        switch (this.a) {
            case 0:
                return "AUTOINCREMENT";
            default:
                return ActionConst.NULL;
        }
    }
}
