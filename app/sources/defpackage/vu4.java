package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.collablists.alert.CollabListUiAlertParameters;
import com.qazaqtour.ui.alerts.domain.UiAlert$Parameters;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vu4 implements e810 {
    public final ofy a;
    public final qdf b;

    public vu4(ofy ofyVar, qdf qdfVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = qdfVar;
    }

    @Override // defpackage.e810
    public final boolean a(UiAlert$Parameters uiAlert$Parameters) {
        return false;
    }

    @Override // defpackage.e810
    public final boolean b(UiAlert$Parameters uiAlert$Parameters) {
        hz0 hz0Var = this.b.a;
        if (!(uiAlert$Parameters instanceof CollabListUiAlertParameters)) {
            tfj.i(this.a.a(), "CollabListUiAlertConsumer", "Couldn't handle UI alert parameters for collab list alerts of type " + uiAlert$Parameters, null, 12);
            return false;
        }
        CollabListUiAlertParameters collabListUiAlertParameters = (CollabListUiAlertParameters) uiAlert$Parameters;
        ay ayVar = collabListUiAlertParameters.c;
        mii miiVar = collabListUiAlertParameters.b;
        if (miiVar instanceof kii) {
            long j = ((kii) miiVar).a;
            ayVar.getClass();
            ke0 ke0VarW = nat.W(ayVar);
            me0 me0VarX = nat.X(ayVar);
            if (ke0VarW == null || me0VarX == null) {
                return true;
            }
            hz0Var.b(new pu4((String) null, String.valueOf(j), ke0VarW, me0VarX, (Boolean) null, 49));
            return true;
        }
        if (!(miiVar instanceof lii)) {
            k530.a();
            return false;
        }
        ((lii) miiVar).a.getClass();
        ayVar.getClass();
        ke0 ke0VarW2 = nat.W(ayVar);
        me0 me0VarX2 = nat.X(ayVar);
        if (ke0VarW2 == null || me0VarX2 == null) {
            return true;
        }
        hz0Var.b(new pu4((String) null, "0", ke0VarW2, me0VarX2, (Boolean) null, 49));
        return true;
    }
}
