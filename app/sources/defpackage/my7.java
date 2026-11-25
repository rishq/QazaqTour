package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class my7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final y08 c;

    public /* synthetic */ my7(p28 p28Var, y08 y08Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = y08Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        y08 y08Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new xe7(p28Var, y08Var);
            case 1:
                sx5 sx5Var = new sx5();
                pk5 pk5Var = new pk5((byte) 27);
                return new d08(this.b, this.c, sx5Var, pk5Var, (ListDetailsFragment) obj);
            case 2:
                return new ko40(p28Var, y08Var);
            case 3:
                return new mq50(p28Var, y08Var);
            case 4:
                us5 us5Var = new us5((byte) 20, false);
                pk5 pk5Var2 = new pk5((byte) 27);
                return new d18(this.b, this.c, us5Var, pk5Var2, (NavigatorComposeFragment) obj);
            case 5:
                return new tb60(p28Var, y08Var);
            case 6:
                return new lng(p28Var, y08Var);
            case 7:
                return new xs4(p28Var, y08Var, new pk5((byte) 27));
            default:
                return new k3l(p28Var, y08Var, new c56((byte) 15));
        }
    }
}
