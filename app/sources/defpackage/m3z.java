package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class m3z extends kf8 {
    public final nv5 b;
    public final String c;
    public final w8g d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3z(nv5 nv5Var, fav favVar) {
        super(favVar);
        favVar.getClass();
        this.b = nv5Var;
        this.c = "Toolboxes";
        this.d = new w8g(R.drawable.toolbox);
    }

    @Override // defpackage.kf8
    public final x8g a() {
        return this.d;
    }

    @Override // defpackage.kf8
    public final String b() {
        return this.c;
    }
}
