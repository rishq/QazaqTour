package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cy2 extends bl20 {
    public final String c;
    public vwh d;

    public cy2(spu spuVar) {
        String strX = (String) spuVar.b.h("SaveableStateHolder_BackStackEntryKey");
        if (strX == null) {
            strX = egj.X();
            spuVar.c(strX, "SaveableStateHolder_BackStackEntryKey");
        }
        this.c = strX;
    }

    @Override // defpackage.bl20
    public final void A6() {
        vwh vwhVar = this.d;
        if (vwhVar == null) {
            Intrinsics.l("saveableStateHolderRef");
            throw null;
        }
        eju ejuVar = (eju) vwhVar.f0();
        if (ejuVar != null) {
            ejuVar.c(this.c);
        }
        vwh vwhVar2 = this.d;
        if (vwhVar2 != null) {
            vwhVar2.G();
        } else {
            Intrinsics.l("saveableStateHolderRef");
            throw null;
        }
    }
}
