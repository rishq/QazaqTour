package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import java.io.Serializable;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class du6 extends bl20 {
    public final hm2 c;
    public final ss6 d;
    public final jpi e;
    public final o220 f;
    public final xt6 g;
    public final k8r h;
    public final vyx i;
    public final q0b j;
    public final gif k;
    public final mgl l;
    public final al5 m;
    public final hpr n;
    public final nhn o;

    public du6(hm2 hm2Var, ss6 ss6Var, jpi jpiVar, o220 o220Var, xt6 xt6Var, k8r k8rVar, hu6 hu6Var, vyx vyxVar, q0b q0bVar, gif gifVar) {
        hm2Var.getClass();
        jpiVar.getClass();
        o220Var.getClass();
        xt6Var.getClass();
        k8rVar.getClass();
        vyxVar.getClass();
        this.c = hm2Var;
        this.d = ss6Var;
        this.e = jpiVar;
        this.f = o220Var;
        this.g = xt6Var;
        this.h = k8rVar;
        this.i = vyxVar;
        this.j = q0bVar;
        this.k = gifVar;
        this.l = new mgl(hu6.a);
        this.m = new al5();
        hpr hprVar = new hpr();
        this.n = hprVar;
        this.o = new nhn(hprVar, (byte) 1);
    }

    public final void B6(CollabListActionModalDialogConfig collabListActionModalDialogConfig) {
        this.g.getClass();
        this.n.g(new wx5(collabListActionModalDialogConfig, (byte) 1));
    }

    public final gu6 C6() {
        gu6 gu6Var = (gu6) this.l.d();
        return gu6Var == null ? hu6.a : gu6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable D6(ListId listId, tt6 tt6Var, yk6 yk6Var) {
        bu6 bu6Var;
        PrivacyPreferenceType list;
        if (yk6Var instanceof bu6) {
            bu6Var = (bu6) yk6Var;
            int i = bu6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bu6Var.j = i - Level.ALL_INT;
            } else {
                bu6Var = new bu6(this, yk6Var);
            }
        } else {
            bu6Var = new bu6(this, yk6Var);
        }
        Object objF = bu6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bu6Var.j;
        if (i2 == 0) {
            hzg.W(objF);
            if (tt6Var != null) {
                if (tt6Var instanceof rt6) {
                    list = (x2j.l0(listId.c) != null ? listId : null) != null ? new PrivacyPreferenceType.List(listId.c) : PrivacyPreferenceType.ListsDefault.INSTANCE;
                } else if (tt6Var instanceof st6) {
                    list = PrivacyPreferenceType.FavoritesList.INSTANCE;
                }
                bu6Var.j = 1;
                objF = this.h.f(list, bu6Var);
                if (objF == vo6Var) {
                    return vo6Var;
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objF);
        return ((s7r) objF).a;
    }

    public final void E6() {
        String str = C6().a;
        String str2 = C6().b;
        a aVar = C6().g;
        tt6 tt6Var = C6().c;
        ListId listId = C6().d;
        long j = listId.c;
        ck0 ck0Var = C6().j;
        hm2 hm2Var = this.c;
        if (!hm2Var.k.t()) {
            this.g.getClass();
            u6o u6oVar = new u6o(R.string.message_no_logged_in);
            hpr hprVar = this.n;
            hprVar.g(u6oVar);
            hprVar.g(new lw5((byte) 4));
            return;
        }
        String string = StringsKt.r0(str).toString();
        String string2 = StringsKt.r0(str2).toString();
        boolean z = tt6Var instanceof st6;
        mgl mglVar = this.l;
        if (z) {
            gu6 gu6VarC6 = C6();
            gu6 gu6Var = hu6.a;
            gu6VarC6.getClass();
            mglVar.k(gu6.a(gu6VarC6, null, null, null, null, R.string.empty, null, false, null, 975));
        } else {
            if (string.length() == 0) {
                gu6 gu6VarC7 = C6();
                gu6VarC7.getClass();
                mglVar.k(gu6.a(gu6VarC7, null, null, null, null, R.string.input_required_listname, null, false, null, 1007));
                return;
            }
            gu6 gu6Var2 = (gu6) mglVar.d();
            if (gu6Var2 != null && (gu6Var2.a.length() > 100 || gu6Var2.b.length() > 1000)) {
                return;
            }
            gu6 gu6VarC8 = C6();
            gu6 gu6Var3 = hu6.a;
            gu6VarC8.getClass();
            mglVar.k(gu6.a(gu6VarC8, null, null, null, null, R.string.empty, null, false, null, 975));
        }
        if (tt6Var != null) {
            boolean z2 = tt6Var instanceof rt6;
            byte b = 2;
            jpi jpiVar = this.e;
            if (z2) {
                if (x2j.l0(j) == null) {
                    listId = null;
                }
                if (listId != null) {
                    F6(jpiVar.f0(j).s(new qni(new loi(jpiVar, b), (byte) 23), Integer.MAX_VALUE), str, str2, eu6.a(tt6Var, j), aVar);
                    return;
                }
                jpiVar.getClass();
                byte b2 = 0;
                nhn nhnVar = new nhn(new dfw(new rew(new api(jpiVar, (byte) 5), b2), new p36(new yt6(this, string, string2, b2), (byte) 29)), (byte) 3);
                au6 au6Var = new au6(new lr((Object) this, (Object) ck0Var, (Object) aVar, (byte) 24), b2);
                byte b3 = 1;
                this.m.a(cn1.h0(new din(nhnVar, au6Var, b3).A().l(this.j).l(this.k), new zt6(this, b3), new zt6(this, b)));
                return;
            }
            if (tt6Var instanceof st6) {
                long j2 = listId.b;
                long jP = hm2Var.k.p();
                jpiVar.getClass();
                F6(new vf3(new uoi(j2, jpiVar, jP), b), str, "", eu6.a(tt6Var, 0L), aVar);
                return;
            }
        }
        k530.a();
    }

    public final void F6(qgn qgnVar, String str, String str2, PrivacyPreferenceType privacyPreferenceType, a aVar) {
        ljn ljnVarA = new nhn(qgnVar, (byte) 3).A();
        q0b q0bVar = this.j;
        byte b = 1;
        this.m.a(cn1.h0(new din(new dfw(ljnVarA.g(q0bVar), new au6(new yt6(this, str, str2, b), b)), new au6(new lr((Object) this, (Object) privacyPreferenceType, (Object) aVar, (byte) 25), (byte) 2), b).A().l(q0bVar).g(this.k), new zt6(this, (byte) 0), new ai((Object) this, (Object) str, (Object) str2, (Object) aVar, (byte) 9)));
    }
}
