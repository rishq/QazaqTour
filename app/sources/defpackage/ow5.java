package defpackage;

import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ow5 implements p73 {
    public static final ow5 d = new ow5(a0t.e, new ConnectionIntegrationsFragmentConfig.Contacts(we0.Connect, null));
    public final sv5 b;
    public final ConnectionIntegrationsFragmentConfig c;

    public ow5(sv5 sv5Var, ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig) {
        this.b = sv5Var;
        this.c = connectionIntegrationsFragmentConfig;
    }

    public static ow5 c(ow5 ow5Var, sv5 sv5Var, ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig, int i) {
        if ((i & 1) != 0) {
            sv5Var = ow5Var.b;
        }
        if ((i & 2) != 0) {
            connectionIntegrationsFragmentConfig = ow5Var.c;
        }
        return new ow5(sv5Var, connectionIntegrationsFragmentConfig);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow5)) {
            return false;
        }
        ow5 ow5Var = (ow5) obj;
        return this.b.equals(ow5Var.b) && this.c.equals(ow5Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ConnectPermissionPromptViewState(error=" + this.b + ", config=" + this.c + ")";
    }
}
