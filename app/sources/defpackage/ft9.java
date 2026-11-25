package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ft9 {
    public final d21 a;

    public ft9(gt9 gt9Var, Function1 function1) {
        byte b = 7;
        this.a = new d21(gt9Var, new vz(this, b), new de1(this, b), ss9.a, function1);
    }

    public final j39 a() {
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }
}
