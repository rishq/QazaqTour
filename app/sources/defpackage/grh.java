package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class grh implements m8i {
    public final /* synthetic */ xtx a;
    public final /* synthetic */ Function0 b;

    public grh(r8i r8iVar, xtx xtxVar, Function0 function0) {
        this.a = xtxVar;
        this.b = function0;
    }

    @Override // defpackage.m8i
    public final void a() {
        xtx xtxVar = this.a;
        if (!((Boolean) ((nqw) xtxVar.a).getValue()).booleanValue() || ((Boolean) ((nqw) xtxVar.b).getValue()).booleanValue()) {
            return;
        }
        this.b.invoke();
    }
}
