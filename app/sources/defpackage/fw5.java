package defpackage;

import android.content.Context;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fw5 {
    public final a a;
    public final Context b;
    public final g1s c;
    public final g1s d;
    public final g1s e;
    public final g1s f;
    public final g1s g;

    public fw5(rvd rvdVar, w7i w7iVar, g1s g1sVar, a aVar) {
        int i;
        int i2;
        aVar.getClass();
        this.a = aVar;
        Context context = rvdVar.d.getContext();
        this.b = context;
        t4x t4xVarA = i5w.a(2);
        wv5 wv5Var = new wv5(g1sVar, this, (byte) 0);
        c6x c6xVar = g1sVar.b;
        ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig = ((ow5) c6xVar.getValue()).c;
        pen penVar = null;
        if (connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Contacts) {
            i = R.string.connect_contacts_allow_access;
        } else {
            if (!(connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
                k530.a();
                throw null;
            }
            i = R.string.connect_facebook_sync_title;
        }
        this.c = oo3.U(wv5Var, w7iVar, t4xVarA, context.getString(i));
        t4x t4xVarA2 = i5w.a(2);
        wv5 wv5Var2 = new wv5(g1sVar, this, (byte) 1);
        ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig2 = ((ow5) c6xVar.getValue()).c;
        if (connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Contacts) {
            i2 = R.string.connect_contacts_description;
        } else {
            if (!(connectionIntegrationsFragmentConfig2 instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
                k530.a();
                throw null;
            }
            i2 = R.string.connect_facebook_sync_description;
        }
        this.d = oo3.U(wv5Var2, w7iVar, t4xVarA2, context.getString(i2));
        t4x t4xVarA3 = i5w.a(2);
        qz qzVar = new qz(g1sVar, (byte) 11);
        sv5 sv5Var = ((ow5) c6xVar.getValue()).b;
        a0t a0tVar = a0t.e;
        this.e = oo3.U(qzVar, w7iVar, t4xVarA3, Integer.valueOf(doy.c(sv5Var.equals(a0tVar))));
        this.f = oo3.U(new qz(g1sVar, (byte) 12), w7iVar, i5w.a(2), Integer.valueOf(doy.c(true ^ ((ow5) c6xVar.getValue()).b.equals(a0tVar))));
        t4x t4xVarA4 = i5w.a(2);
        wv5 wv5Var3 = new wv5(g1sVar, this, (byte) 2);
        if (((ow5) c6xVar.getValue()).b.equals(e0t.f)) {
            String string = context.getString(R.string.feed_no_service_null_state_title);
            int i3 = SyslogConstants.LOG_CLOCK;
            penVar = new pen(R.drawable.illustration_denali_tent, string, sh5.p(context, R.string.feed_no_service_null_state_message, string), (String) null, 0.0f, 0.0f, i3);
        }
        this.g = oo3.U(wv5Var3, w7iVar, t4xVarA4, penVar);
    }
}
