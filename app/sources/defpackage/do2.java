package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class do2 implements fgn {
    public static final do2 a = new do2();
    public static final evc b = evc.a(Action.KEY_ATTRIBUTE);
    public static final evc c = evc.a("value");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        gq6 gq6Var = (gq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((mr2) gq6Var).a);
        ggnVar.a(c, ((mr2) gq6Var).b);
    }
}
