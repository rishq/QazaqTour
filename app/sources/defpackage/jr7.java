package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jr7 implements sy0, xa0, bzw {
    public final /* synthetic */ byte a;

    public /* synthetic */ jr7(byte b) {
        this.a = b;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        switch (this.a) {
            case 0:
                gb0Var.b("custom route exited", u.w(gb0Var));
                break;
            default:
                gb0Var.b("settings viewed", u.w(gb0Var));
                break;
        }
    }

    @Override // defpackage.sy0
    public final String c() {
        switch (this.a) {
            case 0:
                aaa aaaVar = aaa.b;
                return u.g(aaaVar, "CustomRouteExited : ", aaaVar);
            default:
                aaa aaaVar2 = aaa.b;
                return u.g(aaaVar2, "SettingsViewed : ", aaaVar2);
        }
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        switch (this.a) {
            case 0:
                c6jVar.x("Custom_Route_Exited", new LinkedHashMap());
                break;
            default:
                c6jVar.x("Settings_View", new LinkedHashMap());
                break;
        }
    }
}
