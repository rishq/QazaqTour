package defpackage;

import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yqh {
    public final j16 a;
    public final zz5 b;

    public yqh(j16 j16Var, zz5 zz5Var) {
        zz5Var.getClass();
        this.a = j16Var;
        this.b = zz5Var;
    }

    public final void a(ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig) {
        boolean z = connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Contacts;
        j16 j16Var = this.a;
        if (!z && !(connectionIntegrationsFragmentConfig instanceof ConnectionIntegrationsFragmentConfig.Facebook)) {
            k530.a();
            return;
        }
        j16Var.a(connectionIntegrationsFragmentConfig);
        ye0 ye0VarT0 = connectionIntegrationsFragmentConfig.T0();
        we0 b = connectionIntegrationsFragmentConfig.getB();
        ye0VarT0.getClass();
        b.getClass();
        zz5 zz5Var = this.b;
        zz5Var.getClass();
        zz5Var.b.b(new w55(ye0VarT0, b));
    }
}
