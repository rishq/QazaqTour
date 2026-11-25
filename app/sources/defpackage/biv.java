package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class biv extends n7l implements zhv {
    public final /* synthetic */ Function1 p;

    public biv(Function1 function1) {
        this.p = function1;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        this.p.invoke(mivVar);
    }
}
