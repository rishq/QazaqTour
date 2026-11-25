package defpackage;

import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gz7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final zz7 c;

    public /* synthetic */ gz7(p28 p28Var, zz7 zz7Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = zz7Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        zz7 zz7Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                pk5 pk5Var = new pk5((byte) 27);
                hw5 hw5Var = new hw5();
                return new lz7(this.b, this.c, pk5Var, hw5Var, (ExploreFragment) obj);
            case 1:
                return new pl40(p28Var, zz7Var);
            case 2:
                return new xy7(p28Var, zz7Var);
            case 3:
                return new xs4(p28Var, zz7Var, new pk5((byte) 27));
            default:
                return new sb60(p28Var, zz7Var, new c56((byte) 15));
        }
    }
}
