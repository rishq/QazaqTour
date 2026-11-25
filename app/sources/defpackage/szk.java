package defpackage;

import android.view.ActionProvider;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class szk extends sc implements ActionProvider.VisibilityListener {
    public ecf a;
    public final ActionProvider b;

    public szk(vzk vzkVar, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // defpackage.sc
    public final boolean a() {
        return this.b.hasSubMenu();
    }

    @Override // defpackage.sc
    public final boolean b() {
        return this.b.isVisible();
    }

    @Override // defpackage.sc
    public final View c(ozk ozkVar) {
        return this.b.onCreateActionView(ozkVar);
    }

    @Override // defpackage.sc
    public final boolean d() {
        return this.b.onPerformDefaultAction();
    }

    @Override // defpackage.sc
    public final void e(sgx sgxVar) {
        this.b.onPrepareSubMenu(sgxVar);
    }

    @Override // defpackage.sc
    public final boolean f() {
        return this.b.overridesItemVisibility();
    }

    @Override // defpackage.sc
    public final void g(ecf ecfVar) {
        this.a = ecfVar;
        this.b.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ecf ecfVar = this.a;
        if (ecfVar != null) {
            dzk dzkVar = ((ozk) ecfVar.c).n;
            dzkVar.h = true;
            dzkVar.r(true);
        }
    }
}
