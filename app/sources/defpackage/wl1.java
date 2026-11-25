package defpackage;

import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wl1 extends xud {
    public final /* synthetic */ dm1 k;
    public final /* synthetic */ AppCompatSpinner l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl1(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, dm1 dm1Var) {
        super(appCompatSpinner2);
        this.l = appCompatSpinner;
        this.k = dm1Var;
    }

    @Override // defpackage.xud
    public final caw c() {
        return this.k;
    }

    @Override // defpackage.xud
    public final boolean f() {
        AppCompatSpinner appCompatSpinner = this.l;
        if (appCompatSpinner.getInternalPopup().b()) {
            return true;
        }
        appCompatSpinner.g.k(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
