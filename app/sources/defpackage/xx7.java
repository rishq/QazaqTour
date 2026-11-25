package defpackage;

import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xx7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final zx7 c;

    public /* synthetic */ xx7(p28 p28Var, zx7 zx7Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = zx7Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        zx7 zx7Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new gw7(p28Var, zx7Var);
            case 1:
                return new cy7(p28Var, zx7Var);
            case 2:
                return new ty7(p28Var, zx7Var);
            case 3:
                return new uy7(p28Var, zx7Var, (byte) 0);
            case 4:
                return new pz7(p28Var, zx7Var, new vs5(), (FacebookConnectionFragment) obj);
            case 5:
                return new f08(p28Var, zx7Var, (byte) 0);
            case 6:
                return new uy7(p28Var, zx7Var, (byte) 1);
            case 7:
                return new p18(p28Var, zx7Var);
            case 8:
                return new f08(p28Var, zx7Var, (byte) 1);
            default:
                nv5 nv5Var = new nv5();
                vo5 vo5Var = new vo5();
                return new pz7(this.b, this.c, nv5Var, vo5Var, (ConnectionsListFragment) obj);
        }
    }
}
