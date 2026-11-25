package defpackage;

import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kvl extends dzk {
    @Override // defpackage.dzk, android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        ozk ozkVarA = a(i, i2, i3, charSequence);
        owl owlVar = new owl(this.a, this, ozkVarA);
        ozkVarA.o = owlVar;
        owlVar.setHeaderTitle(ozkVarA.e);
        return owlVar;
    }
}
