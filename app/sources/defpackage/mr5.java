package defpackage;

import com.alltrails.alltrails.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mr5 implements icw, p61, cp2, e7c, n0e, h4e {
    public static l77 a(pne pneVar) {
        if ((pneVar instanceof lne) || (pneVar instanceof mne) || (pneVar instanceof nne)) {
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            return new l77(new bpy(R.string.custom_route_details_error_title_content_unavailable), new bpy(R.string.custom_route_details_error_description_something_went_wrong), new bpy(R.string.custom_route_details_server_error_cta_build_your_own_route), pneVar);
        }
        if (!(pneVar instanceof one)) {
            k530.a();
            return null;
        }
        zfx.a.getClass();
        mx8 mx8Var2 = mx8.a;
        return new l77(new bpy(R.string.custom_route_details_error_title_content_unavailable), new bpy(R.string.custom_route_details_error_description_private_or_removed), new bpy(R.string.custom_route_details_error_cta_build_your_own_route), pneVar);
    }

    public static ohp c(ohp ohpVar, h9p h9pVar) {
        ohpVar.getClass();
        return (ohpVar instanceof nhp ? (nhp) ohpVar : null) != null ? nhp.c((nhp) ohpVar, 0L, null, null, false, false, false, h9pVar, null, null, null, 959) : ohpVar;
    }

    @Override // defpackage.e7c
    public void E() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.e7c
    public jbz I(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.cp2
    public void b(q0e q0eVar) {
        q0eVar.getClass();
        q0eVar.g("DELETE FROM table_join_map_to_condition_report");
        q0eVar.g("DELETE FROM table_condition_report");
    }

    @Override // defpackage.icw
    public os5 j(String str, lp3 lp3Var) {
        File file = new File(str);
        t0b t0bVar = yop.d;
        return new sop(file, lp3Var);
    }

    @Override // defpackage.e7c
    public void m(vav vavVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        return obj;
    }
}
