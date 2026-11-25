package defpackage;

import android.app.Application;
import android.content.res.Resources;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kzw implements dor {
    public static vge a(ypu ypuVar, yza yzaVar, gy10 gy10Var, ofy ofyVar) {
        ypuVar.getClass();
        yzaVar.getClass();
        gy10Var.getClass();
        ofyVar.getClass();
        return new vge(yzaVar, gy10Var, ofyVar);
    }

    public static zyj b(igu iguVar, TrailDetailsRecordingListFragment trailDetailsRecordingListFragment, hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50Var);
        trailDetailsRecordingListFragment.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 11));
        return zyjVar;
    }

    public static i3r c(String str, gjr gjrVar, s9 s9Var) {
        gjrVar.getClass();
        s9Var.getClass();
        return new i3r(str, gjrVar, s9Var);
    }

    public static d4w d(igu iguVar, ContentListFragment contentListFragment, hz0 hz0Var) {
        hz0Var.getClass();
        q qVarRequireActivity = contentListFragment.requireActivity();
        qVarRequireActivity.getClass();
        return new d4w(qVarRequireActivity, hz0Var, ys0.List);
    }

    public static a4y e(wku wkuVar, jpi jpiVar, hm2 hm2Var) {
        wkuVar.getClass();
        jpiVar.getClass();
        hm2Var.getClass();
        return new a4y(jpiVar, hm2Var);
    }

    public static g4c f(ypu ypuVar, Resources resources, q810 q810Var, m4c m4cVar, vi viVar, io6 io6Var) {
        resources.getClass();
        q810Var.getClass();
        io6Var.getClass();
        return new g4c(resources, q810Var, m4cVar, viVar, io6Var);
    }

    public static bh10 g(dbu dbuVar, Resources resources, q810 q810Var, euw euwVar, xcj xcjVar) {
        resources.getClass();
        q810Var.getClass();
        return new bh10(resources, q810Var, euwVar, xcjVar);
    }

    public static u020 h(xpu xpuVar, v78 v78Var) {
        v78Var.getClass();
        u020 u020VarU = v78Var.d.U();
        u020VarU.getClass();
        return u020VarU;
    }

    public static ov9 i(hm2 hm2Var, yza yzaVar, l720 l720Var, v720 v720Var, ofy ofyVar, s9 s9Var, wv wvVar) {
        hm2Var.getClass();
        yzaVar.getClass();
        l720Var.getClass();
        v720Var.getClass();
        ofyVar.getClass();
        s9Var.getClass();
        l720Var.getClass();
        v720Var.getClass();
        hm2Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        s9Var.getClass();
        ov9 ov9Var = new ov9();
        ov9Var.b = l720Var;
        ov9Var.c = v720Var;
        ov9Var.d = hm2Var;
        ov9Var.f = yzaVar;
        ov9Var.g = ofyVar;
        ov9Var.h = s9Var;
        ov9Var.e = wvVar;
        return ov9Var;
    }

    public static jzw j(xpu xpuVar, Application application, ki kiVar, dzw dzwVar, tfj tfjVar) {
        kiVar.getClass();
        tfjVar.getClass();
        return new jzw(application, kiVar, dzwVar, tfjVar);
    }
}
