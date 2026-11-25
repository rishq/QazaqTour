package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nmd extends unh implements Function1 {
    public final /* synthetic */ els h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmd(els elsVar, int i) {
        super(1);
        this.h = elsVar;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean boolValueOf = Boolean.valueOf(((gnd) obj).j1(this.i));
        this.h.b = boolValueOf;
        return boolValueOf;
    }
}
