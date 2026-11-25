package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dnd extends du8 implements ozn, fm5 {
    public final gnd r;
    public uzh s;

    public dnd() {
        gnd gndVar = new gnd(0, new jv1(2, this, dnd.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 23), 9);
        c1(gndVar);
        this.r = gndVar;
    }

    @Override // defpackage.ozn
    public final void M() {
        els elsVar = new els();
        isg.N(this, new ge(elsVar, this, HttpConstants.CR));
        uzh uzhVar = (uzh) elsVar.b;
        if (this.r.h1().isFocused()) {
            uzh uzhVar2 = this.s;
            if (uzhVar2 != null) {
                uzhVar2.b();
            }
            if (uzhVar != null) {
                uzhVar.a();
            } else {
                uzhVar = null;
            }
            this.s = uzhVar;
        }
    }
}
