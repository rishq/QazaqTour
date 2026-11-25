package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n8y implements sy0, xa0 {
    public final /* synthetic */ byte a;

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        switch (this.a) {
            case 0:
                gb0Var.b("tagalong tooltip viewed", u.w(gb0Var));
                break;
            case 1:
                gb0Var.b("third party map route loaded", u.w(gb0Var));
                break;
            case 2:
                gb0Var.b("third party recording route loaded", u.w(gb0Var));
                break;
            case 3:
                gb0Var.b("unable to upgrade subscription", u.w(gb0Var));
                break;
            case 4:
                gb0Var.b("webview dismissed", u.w(gb0Var));
                break;
            default:
                gb0Var.b("webview presented", u.w(gb0Var));
                break;
        }
    }

    @Override // defpackage.sy0
    public final String c() {
        switch (this.a) {
            case 0:
                aaa aaaVar = aaa.b;
                return u.g(aaaVar, "TagalongTooltipViewed : ", aaaVar);
            case 1:
                aaa aaaVar2 = aaa.b;
                return u.g(aaaVar2, "ThirdPartyMapRouteLoaded : ", aaaVar2);
            case 2:
                aaa aaaVar3 = aaa.b;
                return u.g(aaaVar3, "ThirdPartyRecordingRouteLoaded : ", aaaVar3);
            case 3:
                aaa aaaVar4 = aaa.b;
                return u.g(aaaVar4, "UnableToUpgradeSubscription : ", aaaVar4);
            case 4:
                aaa aaaVar5 = aaa.b;
                return u.g(aaaVar5, "WebviewDismissed : ", aaaVar5);
            default:
                aaa aaaVar6 = aaa.b;
                return u.g(aaaVar6, "WebviewPresented : ", aaaVar6);
        }
    }
}
