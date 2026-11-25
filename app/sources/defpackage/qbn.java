package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qbn implements View.OnClickListener {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ rbn c;
    public final /* synthetic */ obn d;

    public /* synthetic */ qbn(obn obnVar, rbn rbnVar) {
        this.d = obnVar;
        this.c = rbnVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        obn obnVar = this.d;
        rbn rbnVar = this.c;
        switch (b) {
            case 0:
                AppCompatCheckBox appCompatCheckBox = obnVar.t;
                appCompatCheckBox.setChecked(!appCompatCheckBox.isChecked());
                rbnVar.g.invoke(Boolean.valueOf(appCompatCheckBox.isChecked()));
                break;
            default:
                rbnVar.g.invoke(Boolean.valueOf(obnVar.t.isChecked()));
                break;
        }
    }

    public /* synthetic */ qbn(rbn rbnVar, obn obnVar) {
        this.c = rbnVar;
        this.d = obnVar;
    }
}
