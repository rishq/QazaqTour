package defpackage;

import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hc extends xud {
    public final /* synthetic */ ActionMenuItemView k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.k = actionMenuItemView;
    }

    @Override // defpackage.xud
    public final caw c() {
        jc jcVar;
        ic icVar = this.k.g;
        if (icVar == null || (jcVar = ((kc) icVar).a.v) == null) {
            return null;
        }
        return jcVar.b();
    }

    @Override // defpackage.xud
    public final boolean f() {
        caw cawVarC;
        ActionMenuItemView actionMenuItemView = this.k;
        czk czkVar = actionMenuItemView.e;
        return czkVar != null && czkVar.c(actionMenuItemView.b) && (cawVarC = c()) != null && cawVarC.b();
    }
}
