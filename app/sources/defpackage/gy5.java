package defpackage;

import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gy5 implements p73 {
    public final int b;
    public final ux5 c;
    public final px5 d;
    public final ConnectionIntegrationsFragmentConfig e;

    public gy5(int i, ux5 ux5Var, px5 px5Var, ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig) {
        ux5Var.getClass();
        this.b = i;
        this.c = ux5Var;
        this.d = px5Var;
        this.e = connectionIntegrationsFragmentConfig;
    }

    public static gy5 c(gy5 gy5Var, int i, ux5 ux5Var, px5 px5Var, ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig, int i2) {
        if ((i2 & 1) != 0) {
            i = gy5Var.b;
        }
        if ((i2 & 2) != 0) {
            ux5Var = gy5Var.c;
        }
        if ((i2 & 4) != 0) {
            px5Var = gy5Var.d;
        }
        if ((i2 & 8) != 0) {
            connectionIntegrationsFragmentConfig = gy5Var.e;
        }
        gy5Var.getClass();
        ux5Var.getClass();
        return new gy5(i, ux5Var, px5Var, connectionIntegrationsFragmentConfig);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy5)) {
            return false;
        }
        gy5 gy5Var = (gy5) obj;
        return this.b == gy5Var.b && this.c == gy5Var.c && this.d.equals(gy5Var.d) && this.e.equals(gy5Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (Integer.hashCode(this.b) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ConnectSuggestionsViewState(count=" + this.b + ", step=" + this.c + ", error=" + this.d + ", config=" + this.e + ")";
    }
}
